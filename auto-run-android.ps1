# 自动运行Android应用脚本
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "自动运行Android应用" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# 1. 检查Gradle wrapper
Write-Host "[1/5] 检查Gradle wrapper..." -ForegroundColor Yellow
if (Test-Path "gradle\wrapper\gradle-wrapper.jar") {
    Write-Host "  ✓ Gradle wrapper已就绪" -ForegroundColor Green
    $gradleReady = $true
} else {
    Write-Host "  ⏳ Gradle wrapper未就绪，等待Android Studio同步..." -ForegroundColor Yellow
    Write-Host "  正在检查..." -ForegroundColor Yellow
    Start-Sleep -Seconds 3
    if (Test-Path "gradle\wrapper\gradle-wrapper.jar") {
        Write-Host "  ✓ Gradle wrapper已就绪！" -ForegroundColor Green
        $gradleReady = $true
    } else {
        Write-Host "  ✗ Gradle wrapper尚未就绪" -ForegroundColor Red
        Write-Host "  请等待Android Studio完成项目同步" -ForegroundColor Yellow
        $gradleReady = $false
    }
}

# 2. 查找ADB
Write-Host ""
Write-Host "[2/5] 查找ADB工具..." -ForegroundColor Yellow
$adbPaths = @(
    "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe",
    "$env:USERPROFILE\AppData\Local\Android\Sdk\platform-tools\adb.exe",
    "D:\android studio\sdk\platform-tools\adb.exe"
)

$adbPath = $null
foreach ($path in $adbPaths) {
    if (Test-Path $path) {
        $adbPath = $path
        Write-Host "  ✓ 找到ADB: $path" -ForegroundColor Green
        break
    }
}

if (-not $adbPath) {
    Write-Host "  ⚠ ADB未找到，将尝试构建APK" -ForegroundColor Yellow
}

# 3. 检查设备
Write-Host ""
Write-Host "[3/5] 检查Android设备..." -ForegroundColor Yellow
if ($adbPath) {
    $devices = & $adbPath devices 2>&1
    $deviceCount = ($devices | Select-String -Pattern "device$" | Measure-Object).Count
    if ($deviceCount -gt 0) {
        Write-Host "  ✓ 找到 $deviceCount 个设备" -ForegroundColor Green
        $devices | ForEach-Object { Write-Host "    $_" }
        $hasDevice = $true
    } else {
        Write-Host "  ⚠ 未找到已连接的设备" -ForegroundColor Yellow
        Write-Host "  请启动模拟器或连接真机" -ForegroundColor Yellow
        $hasDevice = $false
    }
} else {
    Write-Host "  ⚠ 无法检查设备（ADB未找到）" -ForegroundColor Yellow
    $hasDevice = $false
}

# 4. 构建APK
Write-Host ""
Write-Host "[4/5] 构建Debug APK..." -ForegroundColor Yellow
if ($gradleReady) {
    Write-Host "  正在构建，请稍候..." -ForegroundColor Cyan
    $buildOutput = & cmd /c "gradlew.bat assembleDebug 2>&1"
    
    if ($LASTEXITCODE -eq 0) {
        Write-Host "  ✓ APK构建成功！" -ForegroundColor Green
        $buildSuccess = $true
    } else {
        Write-Host "  ✗ APK构建失败" -ForegroundColor Red
        Write-Host "  错误信息:" -ForegroundColor Yellow
        $buildOutput | Select-Object -Last 10 | ForEach-Object { Write-Host "    $_" }
        $buildSuccess = $false
    }
} else {
    Write-Host "  ⏳ 跳过构建（Gradle未就绪）" -ForegroundColor Yellow
    $buildSuccess = $false
}

# 5. 安装并运行
Write-Host ""
Write-Host "[5/5] 安装并运行应用..." -ForegroundColor Yellow
if ($buildSuccess -and $hasDevice -and $adbPath) {
    Write-Host "  正在安装应用..." -ForegroundColor Cyan
    & cmd /c "gradlew.bat installDebug 2>&1" | Out-Null
    
    if ($LASTEXITCODE -eq 0) {
        Write-Host "  ✓ 应用安装成功！" -ForegroundColor Green
        Write-Host "  正在启动应用..." -ForegroundColor Cyan
        
        & $adbPath shell am start -n com.medical.pharmacy/.ui.login.LoginActivity
        Write-Host "  ✓ 应用已启动！" -ForegroundColor Green
    } else {
        Write-Host "  ✗ 应用安装失败" -ForegroundColor Red
    }
} elseif ($buildSuccess) {
    Write-Host "  ✓ APK已构建完成" -ForegroundColor Green
    Write-Host "  APK位置: app\build\outputs\apk\debug\app-debug.apk" -ForegroundColor Cyan
    Write-Host ""
    Write-Host "  下一步操作:" -ForegroundColor Yellow
    Write-Host "  1. 在Android Studio中启动模拟器" -ForegroundColor White
    Write-Host "  2. 点击运行按钮安装并启动应用" -ForegroundColor White
} else {
    Write-Host "  ⏳ 无法自动运行" -ForegroundColor Yellow
    Write-Host ""
    Write-Host "  建议操作:" -ForegroundColor Yellow
    Write-Host "  1. 等待Android Studio完成Gradle同步" -ForegroundColor White
    Write-Host "  2. 在Android Studio中创建/启动模拟器" -ForegroundColor White
    Write-Host "  3. 点击绿色运行按钮 ▶️" -ForegroundColor White
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "完成" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan


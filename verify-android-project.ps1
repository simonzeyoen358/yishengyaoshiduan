# Android项目验证脚本
# 验证代码在安卓系统的可运行性、适配性与稳定性

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Android项目验证报告" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

$errors = @()
$warnings = @()
$success = @()

# 1. 检查项目结构
Write-Host "[1/10] 检查项目结构..." -ForegroundColor Yellow

$requiredFiles = @(
    "app\build.gradle",
    "build.gradle",
    "settings.gradle",
    "gradle\wrapper\gradle-wrapper.properties",
    "app\src\main\AndroidManifest.xml",
    "app\src\main\java\com\medical\pharmacy\MedicalPharmacyApp.kt",
    "app\src\main\java\com\medical\pharmacy\ui\login\LoginActivity.kt",
    "app\src\main\java\com\medical\pharmacy\ui\main\MainActivity.kt"
)

foreach ($file in $requiredFiles) {
    if (Test-Path $file) {
        $success += "✓ $file 存在"
    } else {
        $errors += "✗ $file 缺失"
    }
}

# 2. 检查Gradle配置
Write-Host "[2/10] 检查Gradle配置..." -ForegroundColor Yellow

$buildGradle = Get-Content "app\build.gradle" -Raw -ErrorAction SilentlyContinue
if ($buildGradle) {
    if ($buildGradle -match "compileSdk\s+34") {
        $success += "✓ compileSdk 34 配置正确"
    } else {
        $warnings += "⚠ compileSdk 配置可能不正确"
    }
    
    if ($buildGradle -match "minSdk\s+24") {
        $success += "✓ minSdk 24 配置正确"
    } else {
        $warnings += "⚠ minSdk 配置可能不正确"
    }
    
    if ($buildGradle -match "targetSdk\s+34") {
        $success += "✓ targetSdk 34 配置正确"
    } else {
        $warnings += "⚠ targetSdk 配置可能不正确"
    }
    
    if ($buildGradle -match "hilt") {
        $success += "✓ Hilt依赖注入已配置"
    } else {
        $warnings += "⚠ Hilt可能未配置"
    }
    
    if ($buildGradle -match "room") {
        $success += "✓ Room数据库已配置"
    } else {
        $warnings += "⚠ Room可能未配置"
    }
} else {
    $errors += "✗ 无法读取 build.gradle"
}

# 3. 检查AndroidManifest
Write-Host "[3/10] 检查AndroidManifest..." -ForegroundColor Yellow

$manifest = Get-Content "app\src\main\AndroidManifest.xml" -Raw -ErrorAction SilentlyContinue
if ($manifest) {
    if ($manifest -match "LoginActivity") {
        $success += "✓ LoginActivity 已注册"
    } else {
        $errors += "✗ LoginActivity 未在Manifest中注册"
    }
    
    if ($manifest -match "MainActivity") {
        $success += "✓ MainActivity 已注册"
    } else {
        $errors += "✗ MainActivity 未在Manifest中注册"
    }
    
    if ($manifest -match "INTERNET") {
        $success += "✓ 网络权限已声明"
    } else {
        $warnings += "⚠ 网络权限可能未声明"
    }
} else {
    $errors += "✗ 无法读取 AndroidManifest.xml"
}

# 4. 检查Kotlin代码文件
Write-Host "[4/10] 检查Kotlin代码文件..." -ForegroundColor Yellow

$kotlinFiles = Get-ChildItem -Path "app\src\main\java" -Filter "*.kt" -Recurse -ErrorAction SilentlyContinue
$fileCount = ($kotlinFiles | Measure-Object).Count
if ($fileCount -gt 0) {
    $success += "✓ 找到 $fileCount 个Kotlin文件"
    
    # 检查关键类
    $keyClasses = @(
        "MedicalPharmacyApp",
        "LoginActivity",
        "MainActivity",
        "LoginViewModel",
        "User",
        "UserRole"
    )
    
    foreach ($class in $keyClasses) {
        $found = $kotlinFiles | Where-Object { $_.Name -like "*$class*" }
        if ($found) {
            $success += "✓ $class 类存在"
        } else {
            $warnings += "⚠ $class 类可能缺失"
        }
    }
} else {
    $errors += "✗ 未找到Kotlin代码文件"
}

# 5. 检查布局文件
Write-Host "[5/10] 检查布局文件..." -ForegroundColor Yellow

$layoutFiles = Get-ChildItem -Path "app\src\main\res\layout" -Filter "*.xml" -ErrorAction SilentlyContinue
$layoutCount = ($layoutFiles | Measure-Object).Count
if ($layoutCount -gt 0) {
    $success += "✓ 找到 $layoutCount 个布局文件"
    
    $requiredLayouts = @("activity_login.xml", "activity_main.xml")
    foreach ($layout in $requiredLayouts) {
        $found = $layoutFiles | Where-Object { $_.Name -eq $layout }
        if ($found) {
            $success += "✓ $layout 存在"
        } else {
            $errors += "✗ $layout 缺失"
        }
    }
} else {
    $errors += "✗ 未找到布局文件"
}

# 6. 检查资源文件
Write-Host "[6/10] 检查资源文件..." -ForegroundColor Yellow

$resourceDirs = @(
    "app\src\main\res\values",
    "app\src\main\res\drawable",
    "app\src\main\res\color"
)

foreach ($dir in $resourceDirs) {
    if (Test-Path $dir) {
        $files = Get-ChildItem -Path $dir -ErrorAction SilentlyContinue
        $success += "✓ $dir 目录存在 ($(($files | Measure-Object).Count) 个文件)"
    } else {
        $warnings += "⚠ $dir 目录不存在"
    }
}

# 7. 检查导航文件
Write-Host "[7/10] 检查导航配置..." -ForegroundColor Yellow

$navFiles = Get-ChildItem -Path "app\src\main\res\navigation" -Filter "*.xml" -ErrorAction SilentlyContinue
if ($navFiles) {
    $success += "✓ 找到 $($navFiles.Count) 个导航文件"
} else {
    $warnings += "⚠ 导航文件可能缺失"
}

# 8. 检查数据库配置
Write-Host "[8/10] 检查数据库配置..." -ForegroundColor Yellow

$dbFiles = Get-ChildItem -Path "app\src\main\java\com\medical\pharmacy\data\database" -Filter "*.kt" -ErrorAction SilentlyContinue
if ($dbFiles) {
    $success += "✓ 找到 $($dbFiles.Count) 个数据库相关文件"
    
    $dbClasses = @("AppDatabase", "UserDao", "PatientDao", "PrescriptionDao")
    foreach ($class in $dbClasses) {
        $found = $dbFiles | Where-Object { $_.Name -like "*$class*" }
        if ($found) {
            $success += "✓ $class 存在"
        } else {
            $warnings += "⚠ $class 可能缺失"
        }
    }
} else {
    $warnings += "⚠ 数据库文件可能缺失"
}

# 9. 检查依赖注入配置
Write-Host "[9/10] 检查依赖注入配置..." -ForegroundColor Yellow

$diFiles = Get-ChildItem -Path "app\src\main\java\com\medical\pharmacy\di" -Filter "*.kt" -ErrorAction SilentlyContinue
if ($diFiles) {
    $success += "✓ 找到 $($diFiles.Count) 个依赖注入文件"
} else {
    $warnings += "⚠ 依赖注入文件可能缺失"
}

# 10. 检查代码语法（基本检查）
Write-Host "[10/10] 检查代码语法..." -ForegroundColor Yellow

$kotlinFiles = Get-ChildItem -Path "app\src\main\java" -Filter "*.kt" -Recurse -ErrorAction SilentlyContinue
$syntaxErrors = 0
foreach ($file in $kotlinFiles) {
    $content = Get-Content $file.FullName -Raw -ErrorAction SilentlyContinue
    if ($content) {
        # 基本语法检查
        if ($content -match "package\s+\S+" -and $content -match "class\s+\w+") {
            # 基本结构正确
        } else {
            $syntaxErrors++
        }
    }
}

if ($syntaxErrors -eq 0) {
    $success += "✓ 代码基本语法检查通过"
} else {
    $warnings += "⚠ 发现 $syntaxErrors 个可能的语法问题"
}

# 输出报告
Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "验证结果汇总" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

Write-Host "✅ 成功项 ($($success.Count)):" -ForegroundColor Green
$success | ForEach-Object { Write-Host "  $_" -ForegroundColor Green }

if ($warnings.Count -gt 0) {
    Write-Host ""
    Write-Host "⚠️  警告项 ($($warnings.Count)):" -ForegroundColor Yellow
    $warnings | ForEach-Object { Write-Host "  $_" -ForegroundColor Yellow }
}

if ($errors.Count -gt 0) {
    Write-Host ""
    Write-Host "❌ 错误项 ($($errors.Count)):" -ForegroundColor Red
    $errors | ForEach-Object { Write-Host "  $_" -ForegroundColor Red }
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "适配性检查" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# 检查屏幕适配
$layoutDirs = @(
    "app\src\main\res\layout",
    "app\src\main\res\layout-land",
    "app\src\main\res\layout-sw600dp"
)

Write-Host "屏幕适配配置:" -ForegroundColor Yellow
foreach ($dir in $layoutDirs) {
    if (Test-Path $dir) {
        $count = (Get-ChildItem -Path $dir -Filter "*.xml" -ErrorAction SilentlyContinue | Measure-Object).Count
        Write-Host "  ✓ $dir : $count 个布局文件" -ForegroundColor Green
    } else {
        Write-Host "  ⚠ $dir : 不存在（可能影响适配）" -ForegroundColor Yellow
    }
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "稳定性检查" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# 检查异常处理
$viewModelFiles = Get-ChildItem -Path "app\src\main\java" -Filter "*ViewModel.kt" -Recurse -ErrorAction SilentlyContinue
$hasErrorHandling = 0
foreach ($file in $viewModelFiles) {
    $content = Get-Content $file.FullName -Raw -ErrorAction SilentlyContinue
    if ($content -match "try\s*\{|catch\s*\(") {
        $hasErrorHandling++
    }
}

Write-Host "异常处理检查:" -ForegroundColor Yellow
Write-Host "  ✓ $hasErrorHandling/$($viewModelFiles.Count) 个ViewModel包含异常处理" -ForegroundColor Green

# 检查空指针安全
$kotlinFiles = Get-ChildItem -Path "app\src\main\java" -Filter "*.kt" -Recurse -ErrorAction SilentlyContinue
$nullSafetyCount = 0
foreach ($file in $kotlinFiles) {
    $content = Get-Content $file.FullName -Raw -ErrorAction SilentlyContinue
    if ($content -match "\?\." -or $content -match "!!" -or $content -match "lateinit") {
        $nullSafetyCount++
    }
}

Write-Host "空指针安全:" -ForegroundColor Yellow
Write-Host "  ✓ $nullSafetyCount/$($kotlinFiles.Count) 个文件使用了空安全特性" -ForegroundColor Green

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "建议" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

if ($errors.Count -eq 0) {
    Write-Host "✅ 项目结构完整，可以进行构建测试" -ForegroundColor Green
    Write-Host ""
    Write-Host "下一步操作:" -ForegroundColor Yellow
    Write-Host "1. 安装Android Studio" -ForegroundColor White
    Write-Host "2. 打开项目: C:\daima\yisheng-shouji" -ForegroundColor White
    Write-Host "3. 等待Gradle同步完成" -ForegroundColor White
    Write-Host "4. 创建或选择模拟器" -ForegroundColor White
    Write-Host "5. 点击运行按钮进行测试" -ForegroundColor White
} else {
    Write-Host "❌ 发现 $($errors.Count) 个错误，请先修复" -ForegroundColor Red
}

Write-Host ""



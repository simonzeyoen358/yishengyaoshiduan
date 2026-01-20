@echo off
chcp 65001 >nul
echo ========================================
echo 直接运行Android应用
echo ========================================
echo.

echo [1/4] 检查Gradle wrapper...
if exist "gradle\wrapper\gradle-wrapper.jar" (
    echo [OK] Gradle wrapper已就绪
    goto :build
) else (
    echo [等待] Gradle wrapper未就绪
    echo 等待30秒让Android Studio完成同步...
    timeout /t 30 /nobreak >nul
    if exist "gradle\wrapper\gradle-wrapper.jar" (
        echo [OK] Gradle wrapper已就绪！
        goto :build
    ) else (
        echo [错误] Gradle wrapper仍未就绪
        echo 请等待Android Studio完成项目同步后再试
        echo.
        echo 或者直接在Android Studio中点击运行按钮
        pause
        exit /b 1
    )
)

:build
echo.
echo [2/4] 构建Debug APK...
echo 这可能需要几分钟，请稍候...
call gradlew.bat assembleDebug
if %ERRORLEVEL% EQU 0 (
    echo [成功] APK构建完成！
    goto :install
) else (
    echo [错误] APK构建失败
    echo 请检查错误信息
    pause
    exit /b 1
)

:install
echo.
echo [3/4] 检查Android设备...
set ADB_PATH=C:\Users\33237\AppData\Local\Android\Sdk\platform-tools\adb.exe
if not exist "%ADB_PATH%" (
    echo [警告] ADB未找到，无法自动安装
    echo APK位置: app\build\outputs\apk\debug\app-debug.apk
    echo 请手动安装或使用Android Studio运行
    pause
    exit /b 0
)

"%ADB_PATH%" devices | findstr /C:"device" >nul
if %ERRORLEVEL% EQU 0 (
    echo [OK] 找到设备
    goto :run
) else (
    echo [警告] 未找到已连接的设备
    echo 请启动模拟器或连接真机
    echo.
    echo APK已构建完成: app\build\outputs\apk\debug\app-debug.apk
    echo 可以在Android Studio中点击运行按钮安装
    pause
    exit /b 0
)

:run
echo.
echo [4/4] 安装并运行应用...
call gradlew.bat installDebug
if %ERRORLEVEL% EQU 0 (
    echo [成功] 应用安装成功！
    echo.
    echo 正在启动应用...
    "%ADB_PATH%" shell am start -n com.medical.pharmacy/.ui.login.LoginActivity
    echo.
    echo ========================================
    echo [成功] Android应用已启动！
    echo ========================================
    echo.
    echo 应用已在设备上运行
    echo 如果未看到界面，请检查设备屏幕
) else (
    echo [错误] 应用安装失败
    echo 请检查设备连接状态
)

echo.
pause


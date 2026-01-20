@echo off
chcp 65001 >nul
echo ========================================
echo 直接运行Android应用
echo ========================================
echo.

echo [1/4] 检查Gradle wrapper...
if exist "gradle\wrapper\gradle-wrapper.jar" (
    echo [OK] Gradle wrapper存在
) else (
    echo [INFO] Gradle wrapper不存在，Android Studio会自动下载
    echo 请等待Android Studio完成项目同步
    pause
    exit /b 0
)

echo.
echo [2/4] 检查Android设备...
set ADB_PATH=
if exist "%LOCALAPPDATA%\Android\Sdk\platform-tools\adb.exe" (
    set ADB_PATH=%LOCALAPPDATA%\Android\Sdk\platform-tools\adb.exe
) else if exist "%USERPROFILE%\AppData\Local\Android\Sdk\platform-tools\adb.exe" (
    set ADB_PATH=%USERPROFILE%\AppData\Local\Android\Sdk\platform-tools\adb.exe
)

if defined ADB_PATH (
    echo [OK] 找到ADB工具
    %ADB_PATH% devices
) else (
    echo [WARNING] 未找到ADB工具
    echo 请确保Android SDK已安装
)

echo.
echo [3/4] 构建Debug APK...
call gradlew.bat assembleDebug
if %ERRORLEVEL% EQU 0 (
    echo [OK] APK构建成功
) else (
    echo [ERROR] APK构建失败
    echo 请检查错误信息，或使用Android Studio构建
    pause
    exit /b 1
)

echo.
echo [4/4] 安装到设备...
if defined ADB_PATH (
    call gradlew.bat installDebug
    if %ERRORLEVEL% EQU 0 (
        echo [OK] 应用已安装
        echo.
        echo 正在启动应用...
        %ADB_PATH% shell am start -n com.medical.pharmacy/.ui.login.LoginActivity
    ) else (
        echo [ERROR] 应用安装失败
        echo 请确保设备已连接或模拟器已启动
    )
) else (
    echo [INFO] 无法自动安装，请手动操作：
    echo 1. 在Android Studio中选择设备
    echo 2. 点击运行按钮
    echo.
    echo APK位置: app\build\outputs\apk\debug\app-debug.apk
)

echo.
pause


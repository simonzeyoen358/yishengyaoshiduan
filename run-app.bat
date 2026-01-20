@echo off
chcp 65001 >nul
echo ========================================
echo Running Android App
echo ========================================
echo.

echo [1/4] Checking Gradle wrapper...
if exist "gradle\wrapper\gradle-wrapper.jar" (
    echo [OK] Gradle wrapper ready
    goto :build
) else (
    echo [WAIT] Gradle wrapper not ready
    echo Waiting 30 seconds for Android Studio sync...
    timeout /t 30 /nobreak >nul
    if exist "gradle\wrapper\gradle-wrapper.jar" (
        echo [OK] Gradle wrapper ready!
        goto :build
    ) else (
        echo [ERROR] Gradle wrapper still not ready
        echo Please wait for Android Studio to finish syncing
        echo.
        echo Or click Run button in Android Studio directly
        pause
        exit /b 1
    )
)

:build
echo.
echo [2/4] Building Debug APK...
echo This may take a few minutes, please wait...
call gradlew.bat assembleDebug
if %ERRORLEVEL% EQU 0 (
    echo [SUCCESS] APK built successfully!
    goto :install
) else (
    echo [ERROR] APK build failed
    echo Please check error messages
    pause
    exit /b 1
)

:install
echo.
echo [3/4] Checking Android devices...
set ADB_PATH=C:\Users\33237\AppData\Local\Android\Sdk\platform-tools\adb.exe
if not exist "%ADB_PATH%" (
    echo [WARNING] ADB not found, cannot auto-install
    echo APK location: app\build\outputs\apk\debug\app-debug.apk
    echo Please install manually or use Android Studio to run
    pause
    exit /b 0
)

"%ADB_PATH%" devices | findstr /C:"device" >nul
if %ERRORLEVEL% EQU 0 (
    echo [OK] Device found
    goto :run
) else (
    echo [WARNING] No connected device found
    echo Please start emulator or connect device
    echo.
    echo APK built: app\build\outputs\apk\debug\app-debug.apk
    echo You can click Run button in Android Studio to install
    pause
    exit /b 0
)

:run
echo.
echo [4/4] Installing and running app...
call gradlew.bat installDebug
if %ERRORLEVEL% EQU 0 (
    echo [SUCCESS] App installed successfully!
    echo.
    echo Starting app...
    "%ADB_PATH%" shell am start -n com.medical.pharmacy/.ui.login.LoginActivity
    echo.
    echo ========================================
    echo [SUCCESS] Android app is running!
    echo ========================================
    echo.
    echo App is running on device
    echo If you don't see the interface, check device screen
) else (
    echo [ERROR] App installation failed
    echo Please check device connection
)

echo.
pause


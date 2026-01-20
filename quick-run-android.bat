@echo off
chcp 65001 >nul
echo ========================================
echo 快速运行Android应用
echo ========================================
echo.

echo 正在检查环境...

REM 检查Android Studio是否运行
tasklist /FI "IMAGENAME eq studio64.exe" 2>NUL | find /I /N "studio64.exe">NUL
if "%ERRORLEVEL%"=="0" (
    echo [OK] Android Studio正在运行
) else (
    echo [INFO] 正在启动Android Studio...
    start "" "D:\android studio\bin\studio64.exe" "%CD%"
    timeout /t 3 >nul
)

echo.
echo ========================================
echo 运行步骤
echo ========================================
echo.
echo 方法1: 在Android Studio中运行 (最简单)
echo   1. 等待Gradle同步完成 (底部状态栏显示完成)
echo   2. 点击工具栏的 "AVD Manager" 图标
echo   3. 如果没有模拟器，点击 "Create Virtual Device"
echo   4. 选择设备: Pixel 7 (推荐)
echo   5. 选择系统镜像: API 34 (Android 14)
echo   6. 点击绿色运行按钮 (Shift+F10)
echo.
echo 方法2: 使用命令行构建
echo   运行: gradlew.bat assembleDebug
echo   然后: gradlew.bat installDebug
echo.
echo ========================================
echo 当前状态
echo ========================================
echo.

REM 检查Gradle wrapper
if exist "gradle\wrapper\gradle-wrapper.jar" (
    echo [OK] Gradle wrapper已就绪
    echo.
    echo 尝试构建Debug APK...
    call gradlew.bat assembleDebug --console=plain
    if %ERRORLEVEL% EQU 0 (
        echo.
        echo [成功] APK构建完成！
        echo APK位置: app\build\outputs\apk\debug\app-debug.apk
        echo.
        echo 现在可以：
        echo 1. 在Android Studio中点击运行按钮
        echo 2. 或使用命令行安装: gradlew.bat installDebug
    ) else (
        echo.
        echo [提示] 构建可能需要更多时间，或需要先完成Gradle同步
        echo 建议在Android Studio中等待同步完成后运行
    )
) else (
    echo [等待] Gradle wrapper正在下载中...
    echo 请等待Android Studio完成项目同步
    echo 同步完成后，Gradle wrapper会自动下载
)

echo.
pause


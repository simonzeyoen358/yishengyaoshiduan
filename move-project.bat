@echo off
chcp 65001 >nul
echo ========================================
echo 📁 项目移动脚本
echo ========================================
echo.

echo 📋 当前项目路径：C:\daima\新建文件夹
echo 🎯 目标路径：C:\projects\medical-system
echo.

echo ⚠️  注意：此操作将移动整个项目文件夹
echo.

set /p confirm="确认要移动项目吗？(y/n): "
if /i "%confirm%" neq "y" (
    echo ❌ 操作已取消
    pause
    exit /b 0
)

echo.
echo 📁 创建目标目录...
if not exist "C:\projects" mkdir "C:\projects"

echo 🔄 移动项目文件...
xcopy "C:\daima\新建文件夹" "C:\projects\medical-system" /E /I /H /Y >nul 2>&1

if %ERRORLEVEL% equ 0 (
    echo ✅ 项目移动成功！
    echo.
    echo 📋 新项目路径：C:\projects\medical-system
    echo.
    echo 🎯 接下来的步骤：
    echo 1. 关闭Android Studio
    echo 2. 重新打开Android Studio
    echo 3. 选择 "Open an existing Android Studio project"
    echo 4. 选择路径：C:\projects\medical-system
    echo 5. 等待Gradle同步完成
    echo.
    echo 🗑️  是否删除原项目文件夹？
    set /p delete="删除原文件夹 C:\daima\新建文件夹？(y/n): "
    if /i "%delete%" equ "y" (
        rmdir /s /q "C:\daima\新建文件夹"
        echo ✅ 原文件夹已删除
    )
) else (
    echo ❌ 项目移动失败
    echo 请手动将项目文件夹复制到 C:\projects\medical-system
)

echo.
echo 🎯 现在可以使用新路径打开项目了！
echo.

pause

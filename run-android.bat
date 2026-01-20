@echo off
chcp 65001 >nul
echo ========================================
echo 🚀 医疗管理系统 - Android项目启动脚本
echo ========================================
echo.

echo 📋 检查环境...
echo.

REM 检查Android Studio是否安装
if exist "C:\Program Files\Android\Android Studio\bin\studio64.exe" (
    echo ✅ Android Studio 已安装
    set ANDROID_STUDIO_PATH="C:\Program Files\Android\Android Studio\bin\studio64.exe"
) else if exist "C:\Program Files (x86)\Android\Android Studio\bin\studio64.exe" (
    echo ✅ Android Studio 已安装
    set ANDROID_STUDIO_PATH="C:\Program Files (x86)\Android\Android Studio\bin\studio64.exe"
) else (
    echo ❌ Android Studio 未找到
    echo.
    echo 📥 请下载并安装Android Studio:
    echo https://developer.android.com/studio
    echo.
    pause
    exit /b 1
)

REM 检查项目目录
if not exist "app" (
    echo ❌ 项目结构不完整
    echo.
    echo 📁 请确保在正确的项目目录中运行此脚本
    echo 当前目录: %CD%
    echo.
    pause
    exit /b 1
)

echo ✅ 项目结构检查通过
echo.

echo 🎯 启动Android Studio...
echo.

REM 启动Android Studio并打开项目
%ANDROID_STUDIO_PATH% "%CD%"

echo.
echo 📱 Android Studio 已启动
echo.
echo 📋 接下来的步骤:
echo 1. 等待项目同步完成
echo 2. 创建或选择模拟器
echo 3. 点击绿色运行按钮
echo.
echo 📖 详细指南请查看: ANDROID_STUDIO_SETUP.md
echo.

pause

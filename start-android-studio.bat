@echo off
echo ========================================
echo 医疗管理系统 - Android Studio启动指南
echo ========================================
echo.

echo [1/5] 检查项目状态...
if exist "app\build.gradle" (
    echo ✓ 项目文件完整
) else (
    echo ❌ 项目文件不完整
    pause
    exit /b 1
)

echo.
echo [2/5] 检查Gradle配置...
if exist "gradle\wrapper\gradle-wrapper.properties" (
    echo ✓ Gradle配置存在
) else (
    echo ❌ Gradle配置缺失
    pause
    exit /b 1
)

echo.
echo [3/5] 项目信息...
echo 项目路径: C:\daima\新建文件夹
echo Gradle版本: 8.5
echo 目标SDK: 34
echo 最低SDK: 24
echo.

echo [4/5] 启动步骤...
echo.
echo 请按以下步骤操作：
echo.
echo 1. 打开Android Studio
echo    - 双击桌面图标
echo    - 或从开始菜单启动
echo.
echo 2. 打开项目
echo    - 点击"Open an existing Android Studio project"
echo    - 选择: C:\daima\新建文件夹
echo    - 点击"OK"
echo.
echo 3. 等待同步
echo    - 如果出现错误，点击"Sync Now"
echo    - 或点击"Upgrade to Gradle 8.5 and re-sync"
echo.
echo 4. 配置设备
echo    - 创建模拟器 (推荐)
echo    - 或连接真机
echo.
echo 5. 运行应用
echo    - 点击绿色运行按钮
echo    - 或按Shift+F10
echo.

echo [5/5] 常见问题...
echo.
echo 如果遇到问题：
echo - Gradle同步失败 → 点击"Sync Now"
echo - 模拟器启动慢 → 使用真机测试
echo - 应用崩溃 → 查看Logcat日志
echo - 构建错误 → Build > Clean Project
echo.

echo ========================================
echo 准备就绪！现在可以打开Android Studio了
echo ========================================
echo.
echo 提示：
echo - 首次打开可能需要下载依赖
echo - 请保持网络连接
echo - 耐心等待同步完成
echo.
pause

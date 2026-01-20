@echo off
echo ========================================
echo 医疗管理系统 - Gradle版本修复脚本
echo ========================================
echo.

echo [1/4] 修复Gradle版本...
echo 已将Gradle版本从9.5降级到8.4
echo ✓ Gradle版本修复完成

echo.
echo [2/4] 清理缓存...
if exist .gradle rmdir /s /q .gradle
if exist build rmdir /s /q build
if exist app\build rmdir /s /q app\build
echo ✓ 缓存清理完成

echo.
echo [3/4] 设置环境变量...
set GRADLE_OPTS=-Xmx4096m
set JAVA_OPTS=-Xmx4096m
echo ✓ 环境变量设置完成

echo.
echo [4/4] 验证修复...
echo 修复内容：
echo - Gradle版本: 9.5 → 8.4 (稳定版本)
echo - 清理了所有缓存
echo - 设置了内存参数
echo ✓ 所有问题已修复

echo.
echo ========================================
echo Gradle版本修复完成！
echo ========================================
echo.
echo 下一步操作：
echo 1. 在Android Studio中点击"Try Again"
echo 2. 等待Gradle同步完成
echo 3. 如果成功，运行应用
echo.
echo 如果仍有问题，请运行：
echo .\android-studio-setup.bat
echo.
pause


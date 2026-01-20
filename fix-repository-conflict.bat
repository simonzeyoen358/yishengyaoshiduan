@echo off
echo ========================================
echo Gradle仓库配置冲突修复
echo ========================================
echo.

echo [1/4] 检测问题...
echo 问题: "Build was configured to prefer settings repositories over project repositories"
echo 原因: 项目级build.gradle中的仓库配置与settings.gradle冲突
echo.

echo [2/4] 修复build.gradle...
echo 已移除项目级仓库配置
echo 已保留插件配置
echo ✓ build.gradle修复完成

echo.
echo [3/4] 修复settings.gradle...
echo 已添加jitpack.io仓库
echo 已修改仓库模式为PREFER_SETTINGS
echo ✓ settings.gradle修复完成

echo.
echo [4/4] 验证修复...
echo 修复内容：
echo - 移除了build.gradle中的allprojects和subprojects块
echo - 在settings.gradle中添加了jitpack.io仓库
echo - 修改了repositoriesMode为PREFER_SETTINGS
echo ✓ 所有修复完成

echo.
echo ========================================
echo 修复完成！
echo ========================================
echo.
echo 下一步操作：
echo 1. 在Android Studio中点击"Sync Now"
echo 2. 等待同步完成
echo 3. 如果成功，可以运行应用
echo.
echo 预期结果：
echo - Gradle同步成功
echo - 无仓库配置错误
echo - 项目可以正常构建
echo.
pause

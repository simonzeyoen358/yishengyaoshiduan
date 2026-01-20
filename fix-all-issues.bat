@echo off
chcp 65001 >nul
echo ========================================
echo 🔧 快速修复脚本
echo ========================================
echo.

echo 🚀 开始快速修复...
echo.

REM 快速更新Gradle版本
echo 📄 更新Gradle到9.0...
(
echo distributionBase=GRADLE_USER_HOME
echo distributionPath=wrapper/dists
echo distributionUrl=https\://services.gradle.org/distributions/gradle-9.0-bin.zip
echo networkTimeout=10000
echo validateDistributionUrl=true
echo zipStoreBase=GRADLE_USER_HOME
echo zipStorePath=wrapper/dists
) > "gradle\wrapper\gradle-wrapper.properties"

echo ✅ Gradle已更新
echo.

REM 快速清理缓存
echo 🔄 清理缓存...
rmdir /s /q ".gradle" "build" "app\build" ".idea" >nul 2>&1
echo ✅ 缓存已清理
echo.

echo 🎯 修复完成！
echo.
echo 📋 下一步：
echo 1. 关闭Android Studio
echo 2. 重新打开项目
echo 3. 等待Gradle同步
echo.
echo ⚡ 如需移动项目到英文路径，请运行 move-project.bat
echo.

echo 按任意键退出...
pause >nul

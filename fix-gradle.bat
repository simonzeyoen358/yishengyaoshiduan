@echo off
chcp 65001 >nul
echo ========================================
echo 🔧 Gradle问题修复脚本
echo ========================================
echo.

echo 📋 检查并修复Gradle配置...
echo.

REM 检查gradle wrapper目录
if not exist "gradle\wrapper" (
    echo 📁 创建gradle wrapper目录...
    mkdir "gradle\wrapper"
)

REM 检查gradle-wrapper.properties
if not exist "gradle\wrapper\gradle-wrapper.properties" (
    echo 📄 创建gradle-wrapper.properties...
    echo distributionBase=GRADLE_USER_HOME > "gradle\wrapper\gradle-wrapper.properties"
    echo distributionPath=wrapper/dists >> "gradle\wrapper\gradle-wrapper.properties"
    echo distributionUrl=https\://services.gradle.org/distributions/gradle-8.4-bin.zip >> "gradle\wrapper\gradle-wrapper.properties"
    echo networkTimeout=10000 >> "gradle\wrapper\gradle-wrapper.properties"
    echo validateDistributionUrl=true >> "gradle\wrapper\gradle-wrapper.properties"
    echo zipStoreBase=GRADLE_USER_HOME >> "gradle\wrapper\gradle-wrapper.properties"
    echo zipStorePath=wrapper/dists >> "gradle\wrapper\gradle-wrapper.properties"
)

REM 检查gradlew.bat
if not exist "gradlew.bat" (
    echo 📄 创建gradlew.bat...
    copy "gradle\wrapper\gradle-wrapper.properties" "gradlew.bat" >nul 2>&1
)

echo ✅ Gradle配置修复完成
echo.

echo 🔄 清理项目缓存...
if exist ".gradle" (
    rmdir /s /q ".gradle" >nul 2>&1
    echo ✅ 已清理.gradle缓存
)

if exist "build" (
    rmdir /s /q "build" >nul 2>&1
    echo ✅ 已清理build缓存
)

if exist "app\build" (
    rmdir /s /q "app\build" >nul 2>&1
    echo ✅ 已清理app\build缓存
)

echo.
echo 📋 修复完成！请按以下步骤操作：
echo.
echo 1. 在Android Studio中点击 "File → Invalidate Caches and Restart"
echo 2. 等待Android Studio重启
echo 3. 等待Gradle同步完成
echo 4. 如果仍有问题，点击 "Sync Now"
echo.

echo 🎯 现在可以重新运行项目了！
echo.

pause

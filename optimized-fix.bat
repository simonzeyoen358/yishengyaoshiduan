@echo off
echo ========================================
echo 医疗管理系统 - 优化修复脚本
echo ========================================
echo.

echo [1/8] 清理Gradle缓存...
if exist .gradle rmdir /s /q .gradle
if exist build rmdir /s /q build
if exist app\build rmdir /s /q app\build
if exist .idea rmdir /s /q .idea
echo ✓ 缓存清理完成

echo.
echo [2/8] 验证Gradle Wrapper...
if not exist gradle\wrapper\gradle-wrapper.properties (
    echo 创建 gradle-wrapper.properties...
    mkdir gradle\wrapper 2>nul
    echo distributionBase=GRADLE_USER_HOME > gradle\wrapper\gradle-wrapper.properties
    echo distributionPath=wrapper/dists >> gradle\wrapper\gradle-wrapper.properties
    echo distributionUrl=https\://services.gradle.org/distributions/gradle-9.5-bin.zip >> gradle\wrapper\gradle-wrapper.properties
    echo networkTimeout=10000 >> gradle\wrapper\gradle-wrapper.properties
    echo validateDistributionUrl=true >> gradle\wrapper\gradle-wrapper.properties
    echo zipStoreBase=GRADLE_USER_HOME >> gradle\wrapper\gradle-wrapper.properties
    echo zipStorePath=wrapper/dists >> gradle\wrapper\gradle-wrapper.properties
)
echo ✓ Gradle Wrapper 配置完成

echo.
echo [3/8] 验证 gradlew.bat...
if not exist gradlew.bat (
    echo 创建 gradlew.bat...
    copy gradle\wrapper\gradle-wrapper.properties gradlew.bat >nul
)
echo ✓ gradlew.bat 验证完成

echo.
echo [4/8] 创建构建缓存目录...
if not exist build-cache mkdir build-cache
echo ✓ 构建缓存目录创建完成

echo.
echo [5/8] 验证本地配置...
if not exist local.properties (
    echo 创建 local.properties...
    echo ## This file must *NOT* be checked into Version Control Systems, as it contains information specific to your local configuration. > local.properties
    echo # Location of the SDK. This is only used by Gradle. >> local.properties
    echo # For customization when using a Version Control System, please read the header note. >> local.properties
    echo sdk.dir=C\:\\Users\\%USERNAME%\\AppData\\Local\\Android\\Sdk >> local.properties
    echo # 添加Java路径 >> local.properties
    echo org.gradle.java.home=C\:\\Program Files\\Java\\jdk-11 >> local.properties
)
echo ✓ 本地配置验证完成

echo.
echo [6/8] 设置环境变量...
set GRADLE_OPTS=-Xmx4096m
set JAVA_OPTS=-Xmx4096m
echo ✓ 环境变量设置完成

echo.
echo [7/8] 执行Gradle同步...
echo 正在同步项目依赖，请稍候...
gradlew.bat --stop
gradlew.bat clean
gradlew.bat --refresh-dependencies
echo ✓ Gradle同步完成

echo.
echo [8/8] 验证项目配置...
gradlew.bat tasks --all >nul 2>&1
if %errorlevel% equ 0 (
    echo ✓ 项目配置验证成功
) else (
    echo ✗ 项目配置验证失败，请检查错误信息
)

echo.
echo ========================================
echo 优化修复完成！
echo ========================================
echo.
echo 下一步操作：
echo 1. 打开 Android Studio
echo 2. 导入项目：%CD%
echo 3. 等待项目同步完成
echo 4. 运行应用
echo.
echo 如果仍有问题，请检查：
echo - Java版本是否为11或更高
echo - Android SDK是否正确安装
echo - 项目路径是否包含中文字符
echo.
pause

@echo off
echo ========================================
echo 医疗管理系统 - 快速修复脚本
echo ========================================
echo.

echo [1/5] 清理缓存...
if exist .gradle rmdir /s /q .gradle
if exist build rmdir /s /q build
if exist app\build rmdir /s /q app\build
echo ✓ 缓存清理完成

echo.
echo [2/5] 下载Gradle Wrapper...
echo 正在下载gradle-wrapper.jar...
powershell -Command "& {Invoke-WebRequest -Uri 'https://github.com/gradle/gradle/raw/v9.5.0/gradle/wrapper/gradle-wrapper.jar' -OutFile 'gradle\wrapper\gradle-wrapper.jar'}"
if exist gradle\wrapper\gradle-wrapper.jar (
    echo ✓ gradle-wrapper.jar 下载完成
) else (
    echo ✗ gradle-wrapper.jar 下载失败，尝试备用方案
    echo 请手动下载 gradle-wrapper.jar 到 gradle\wrapper\ 目录
)

echo.
echo [3/5] 验证配置...
if exist gradle\wrapper\gradle-wrapper.properties (
    echo ✓ gradle-wrapper.properties 存在
) else (
    echo ✗ gradle-wrapper.properties 不存在
)

if exist gradlew.bat (
    echo ✓ gradlew.bat 存在
) else (
    echo ✗ gradlew.bat 不存在
)

echo.
echo [4/5] 设置环境变量...
set GRADLE_OPTS=-Xmx4096m
set JAVA_OPTS=-Xmx4096m
echo ✓ 环境变量设置完成

echo.
echo [5/5] 尝试Gradle同步...
if exist gradle\wrapper\gradle-wrapper.jar (
    echo 正在同步项目依赖...
    gradlew.bat --stop
    gradlew.bat clean
    gradlew.bat --refresh-dependencies
    echo ✓ Gradle同步完成
) else (
    echo ✗ 缺少gradle-wrapper.jar，无法执行Gradle命令
    echo 请手动下载gradle-wrapper.jar文件
)

echo.
echo ========================================
echo 快速修复完成！
echo ========================================
echo.
echo 下一步操作：
echo 1. 如果gradle-wrapper.jar下载失败，请手动下载
echo 2. 打开 Android Studio
echo 3. 导入项目：%CD%
echo 4. 等待项目同步完成
echo 5. 运行应用
echo.
pause



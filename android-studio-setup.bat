@echo off
echo ========================================
echo 医疗管理系统 - Android Studio 设置指南
echo ========================================
echo.

echo 由于网络问题无法自动下载gradle-wrapper.jar，请按以下步骤操作：
echo.

echo [步骤1] 打开Android Studio
echo 1. 启动Android Studio
echo 2. 选择 "Open an existing Android Studio project"
echo 3. 选择项目路径：%CD%
echo.

echo [步骤2] 等待项目初始化
echo 1. Android Studio会自动下载所需的Gradle文件
echo 2. 等待Gradle同步完成
echo 3. 如果提示更新Gradle版本，请选择"Update"
echo.

echo [步骤3] 配置SDK
echo 1. 如果提示缺少SDK，请点击"Download"
echo 2. 选择API Level 34 (Android 14)
echo 3. 等待下载完成
echo.

echo [步骤4] 运行项目
echo 1. 连接Android设备或启动模拟器
echo 2. 点击"Run"按钮
echo 3. 选择目标设备
echo 4. 等待应用安装和启动
echo.

echo [注意事项]
echo - 确保网络连接稳定
echo - 首次构建可能需要较长时间
echo - 如果遇到权限问题，请以管理员身份运行Android Studio
echo.

echo [测试账号]
echo 药师账号：pharmacist / 123456
echo 医生账号：doctor / 123456
echo.

echo 按任意键打开Android Studio...
pause

echo 正在启动Android Studio...
start "" "C:\Program Files\Android\Android Studio\bin\studio64.exe" "%CD%"

echo.
echo Android Studio已启动，请按照上述步骤操作。
echo 如果遇到问题，请查看项目根目录的README.md文件。
echo.
pause



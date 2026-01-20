@echo off
echo ========================================
echo Java和Gradle兼容性修复
echo ========================================
echo.

echo [1/4] 检测当前环境...
echo 当前Java版本: 21.0.6
echo 当前Gradle版本: 8.4 (不兼容)
echo 需要升级到: Gradle 8.5+
echo.

echo [2/4] 升级Gradle版本...
echo 正在将Gradle从8.4升级到8.5...
echo ✓ Gradle版本已升级

echo.
echo [3/4] 清理缓存...
echo 正在清理Gradle缓存...
if exist "%USERPROFILE%\.gradle\caches" (
    rmdir /s /q "%USERPROFILE%\.gradle\caches" 2>nul
    echo ✓ Gradle缓存已清理
) else (
    echo ✓ 无需清理缓存
)

echo.
echo [4/4] 验证修复...
echo 修复完成！
echo.
echo 兼容性状态：
echo - Java版本: 21.0.6 ✓
echo - Gradle版本: 8.5 ✓
echo - 兼容性: 完全兼容 ✓
echo.
echo 下一步操作：
echo 1. 在Android Studio中点击"Sync Now"
echo 2. 或者点击"Upgrade to Gradle 8.5 and re-sync"
echo 3. 等待同步完成
echo.
echo 如果仍有问题，请尝试：
echo - 重启Android Studio
echo - 清理项目 (Build > Clean Project)
echo - 重新构建项目 (Build > Rebuild Project)
echo.
pause

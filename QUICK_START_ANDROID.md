# 🚀 Android项目快速启动指南

## ⚡ 一键启动（推荐）

### Windows用户
```bash
# 双击运行
run-android.bat
```

### 手动启动
```bash
# 方法1：使用Android Studio
1. 打开Android Studio
2. 选择 "Open an existing Android Studio project"
3. 选择项目文件夹：C:\daima\新建文件夹
4. 点击 "OK"
```

## 📱 运行步骤

### 1. 项目导入
- ✅ Android Studio自动检测项目
- ✅ 等待Gradle同步完成（2-5分钟）
- ✅ 检查底部状态栏显示"Gradle sync finished"

### 2. 创建模拟器
```
1. 点击工具栏 "AVD Manager" 图标
2. 点击 "Create Virtual Device"
3. 选择设备：Pixel 7
4. 选择系统：API 34 (Android 14)
5. 点击 "Finish"
```

### 3. 运行应用
```
1. 点击绿色 "Run" 按钮 (▶️)
2. 选择刚创建的模拟器
3. 点击 "OK"
4. 等待应用安装和启动
```

## 🔍 快速检查

### 运行前检查
- [ ] Android Studio已安装
- [ ] 项目文件完整（包含app文件夹）
- [ ] Gradle同步成功
- [ ] 模拟器已创建

### 运行后检查
- [ ] 应用成功安装
- [ ] 登录界面显示正常
- [ ] 中文文字无乱码
- [ ] 角色选择功能正常

## 🛠️ 常见问题

### 问题1：Gradle同步失败
```
解决：点击 "File → Invalidate Caches and Restart"
```

### 问题2：模拟器启动慢
```
解决：首次启动较慢，请耐心等待
```

### 问题3：应用崩溃
```
解决：查看Logcat错误信息，检查代码完整性
```

## 📋 项目文件清单

确保以下文件存在：
```
├── app/
│   ├── src/main/
│   │   ├── java/com/medical/pharmacy/
│   │   ├── res/layout/
│   │   │   ├── activity_login.xml
│   │   │   ├── activity_main.xml
│   │   │   └── fragment_pharmacist_home.xml
│   │   ├── res/values/
│   │   │   └── colors.xml
│   │   └── AndroidManifest.xml
│   └── build.gradle
├── build.gradle
├── settings.gradle
└── run-android.bat
```

## 🎯 预期结果

运行成功后，您将看到：
1. **登录界面**：紫色渐变背景，现代化设计
2. **角色选择**：药师/医生切换按钮
3. **主界面**：底部导航，统计卡片
4. **功能模块**：工作单、处方、患者、聊天

## 📞 技术支持

- 📖 详细指南：`ANDROID_STUDIO_SETUP.md`
- 🌐 官方文档：https://developer.android.com/studio
- 🔧 问题排查：查看Android Studio错误信息

---

**快速启动**：双击 `run-android.bat`  
**详细指南**：查看 `ANDROID_STUDIO_SETUP.md`

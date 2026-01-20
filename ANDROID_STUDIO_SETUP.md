# 📱 Android Studio 项目运行指南

## 🔧 环境准备

### 1. 安装Android Studio
- 下载地址：https://developer.android.com/studio
- 选择最新稳定版本（推荐2023.1.1或更新版本）
- 安装时选择"Standard"安装模式

### 2. 系统要求
- **Windows**: Windows 10/11 (64位)
- **内存**: 至少8GB RAM（推荐16GB）
- **存储**: 至少10GB可用空间
- **Java**: JDK 11或更高版本

### 3. 安装Android SDK
- 打开Android Studio
- 进入 `File → Settings → Appearance & Behavior → System Settings → Android SDK`
- 安装以下SDK版本：
  - API Level 34 (Android 14)
  - API Level 33 (Android 13)
  - API Level 30 (Android 11)

## 🚀 项目导入步骤

### 步骤1：打开Android Studio
```
1. 启动Android Studio
2. 选择 "Open an existing Android Studio project"
3. 浏览到项目文件夹：C:\daima\新建文件夹
4. 点击 "OK"
```

### 步骤2：等待项目同步
```
- Android Studio会自动开始Gradle同步
- 等待进度条完成（可能需要几分钟）
- 如果出现错误，点击 "Sync Now"
```

### 步骤3：检查项目结构
```
项目结构应该包含：
├── app/
│   ├── src/main/
│   │   ├── java/com/medical/pharmacy/
│   │   ├── res/
│   │   └── AndroidManifest.xml
│   └── build.gradle
├── build.gradle
└── settings.gradle
```

## 🔧 配置设置

### 1. 检查Gradle配置
确保 `app/build.gradle` 包含必要的依赖：

```gradle
dependencies {
    implementation 'androidx.core:core-ktx:1.12.0'
    implementation 'androidx.appcompat:appcompat:1.6.1'
    implementation 'com.google.android.material:material:1.11.0'
    implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
    implementation 'androidx.navigation:navigation-fragment-ktx:2.7.6'
    implementation 'androidx.navigation:navigation-ui-ktx:2.7.6'
    implementation 'androidx.room:room-runtime:2.6.1'
    implementation 'androidx.room:room-ktx:2.6.1'
    implementation 'com.google.dagger:hilt-android:2.48'
    kapt 'androidx.room:room-compiler:2.6.1'
    kapt 'com.google.dagger:hilt-compiler:2.48'
}
```

### 2. 检查AndroidManifest.xml
确保包含必要的权限和Activity声明：

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    package="com.medical.pharmacy">

    <uses-permission android:name="android.permission.INTERNET" />
    <uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />

    <application
        android:name=".MedicalPharmacyApp"
        android:allowBackup="true"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:theme="@style/Theme.MaterialComponents.DayNight">

        <activity
            android:name=".ui.login.LoginActivity"
            android:exported="true">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>

        <activity
            android:name=".ui.main.MainActivity"
            android:exported="false" />

    </application>
</manifest>
```

## 📱 运行项目

### 方法1：使用模拟器

#### 1. 创建AVD（Android Virtual Device）
```
1. 点击工具栏的 "AVD Manager" 图标
2. 点击 "Create Virtual Device"
3. 选择设备：Pixel 7 (推荐)
4. 选择系统镜像：API 34 (Android 14)
5. 点击 "Finish"
```

#### 2. 启动模拟器
```
1. 在AVD Manager中选择刚创建的设备
2. 点击 "Launch" 按钮
3. 等待模拟器启动（首次启动较慢）
```

#### 3. 运行应用
```
1. 确保模拟器已启动
2. 点击工具栏的绿色 "Run" 按钮
3. 选择刚创建的模拟器
4. 点击 "OK"
```

### 方法2：使用真机

#### 1. 启用开发者选项
```
1. 进入手机设置
2. 找到 "关于手机"
3. 连续点击 "版本号" 7次
4. 返回设置，找到 "开发者选项"
5. 启用 "USB调试"
```

#### 2. 连接手机
```
1. 用USB线连接手机和电脑
2. 在手机上选择 "文件传输" 模式
3. 允许USB调试权限
4. Android Studio会检测到设备
```

#### 3. 运行应用
```
1. 点击工具栏的绿色 "Run" 按钮
2. 选择连接的手机
3. 点击 "OK"
```

## 🔍 常见问题解决

### 问题1：Gradle同步失败
```
解决方案：
1. 检查网络连接
2. 点击 "File → Invalidate Caches and Restart"
3. 重新同步项目
4. 检查build.gradle文件语法
```

### 问题2：编译错误
```
解决方案：
1. 检查代码语法错误
2. 确保所有依赖都已正确添加
3. 检查资源文件是否存在
4. 查看Build窗口的错误信息
```

### 问题3：模拟器启动失败
```
解决方案：
1. 检查BIOS中是否启用了虚拟化技术
2. 重新创建AVD
3. 增加模拟器内存分配
4. 使用较低API级别的系统镜像
```

### 问题4：真机连接失败
```
解决方案：
1. 检查USB线是否正常
2. 重新安装手机驱动
3. 重启手机和电脑
4. 尝试不同的USB端口
```

## 📋 运行检查清单

### 运行前检查
- [ ] Android Studio已正确安装
- [ ] Android SDK已安装
- [ ] 项目已成功导入
- [ ] Gradle同步完成
- [ ] 模拟器或真机已准备就绪

### 运行后检查
- [ ] 应用成功安装
- [ ] 登录界面正常显示
- [ ] 角色选择功能正常
- [ ] 主界面导航正常
- [ ] 所有UI元素正确显示

## 🎯 调试技巧

### 1. 使用Logcat
```
1. 点击底部的 "Logcat" 标签
2. 选择设备和应用
3. 查看运行日志
4. 过滤错误信息
```

### 2. 使用调试器
```
1. 在代码中设置断点
2. 点击 "Debug" 按钮运行
3. 逐步执行代码
4. 查看变量值
```

### 3. 布局检查器
```
1. 运行应用
2. 点击 "Layout Inspector" 按钮
3. 查看UI层次结构
4. 检查布局属性
```

## 📞 技术支持

如果遇到问题：
1. 查看Android Studio的错误信息
2. 检查项目文件是否完整
3. 参考官方文档：https://developer.android.com/studio
4. 在Stack Overflow上搜索解决方案

---

**最后更新**: 2024年1月15日  
**版本**: v1.0  
**状态**: 完整指南

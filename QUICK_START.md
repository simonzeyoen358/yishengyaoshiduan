# 🚀 快速开始指南

## 📱 Web预览版本

### 🚀 独立预览版（推荐）
**无需安装任何软件，直接打开即可预览！**

1. 双击打开 `web-preview/standalone.html` 文件
2. 在浏览器中直接查看效果
3. 支持所有功能演示

### 🌐 服务器版预览
#### Windows用户
1. 双击运行 `start-preview.bat` 文件
2. 等待浏览器自动打开
3. 访问地址: http://localhost:8000

#### Linux/Mac用户
1. 在终端中运行: `./start-preview.sh`
2. 等待浏览器自动打开
3. 访问地址: http://localhost:8000

#### 手动启动
```bash
# 进入web-preview目录
cd web-preview

# 启动HTTP服务器
python -m http.server 8000
# 或
python3 -m http.server 8000

# 在浏览器中访问
http://localhost:8000
```

## 🔐 测试账号
- **用户名**: admin
- **密码**: 123456
- **角色**: 药师 或 医生

## 📋 功能演示

### 1. 登录界面
- 选择角色（药师/医生）
- 输入用户名和密码
- 点击登录按钮

### 2. 仪表板
- 查看统计数据
- 快速操作按钮
- 最近活动列表

### 3. 工作单管理
- 查看工作单列表
- 筛选和搜索功能
- 新建工作单

### 4. 处方管理
- 处方列表展示
- 状态跟踪
- 审核流程

### 5. 患者管理
- 患者信息管理
- 搜索功能
- 详情查看

### 6. 聊天沟通
- 实时消息功能
- 消息历史
- 未读提醒

## 🛠️ Android应用开发

### 环境要求
- Android Studio Arctic Fox+
- Android SDK 24+
- JDK 8+

### 构建步骤
1. 打开Android Studio
2. 导入项目
3. 等待Gradle同步
4. 运行应用

## 📁 项目结构
```
├── app/                    # Android应用
├── web-preview/           # Web预览版本
├── start-preview.py       # Python启动脚本
├── start-preview.bat      # Windows启动脚本
├── start-preview.sh       # Linux/Mac启动脚本
├── README.md              # 详细文档
└── QUICK_START.md         # 快速开始指南
```

## 🆘 常见问题

### Q: 端口8000被占用怎么办？
A: 修改启动脚本中的端口号，或关闭占用该端口的程序

### Q: Python未安装怎么办？
A: 从 https://www.python.org/downloads/ 下载安装

### Q: 浏览器没有自动打开？
A: 手动在浏览器中输入 http://localhost:8000

### Q: Android Studio无法导入项目？
A: 确保Android Studio版本支持，并检查Gradle配置

## 📞 技术支持
如有问题，请查看README.md或联系开发者。

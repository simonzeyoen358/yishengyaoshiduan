# 医疗管理系统

这是一个基于Android的医疗管理系统，支持药师和医生两种角色的登录，提供完整的工作流程管理功能。

## 功能特性

### 药师端功能
- 接收工作单并进行初步审核
- 开具用药建议单
- 与患者进行图文沟通
- 用药随访与提醒
- 修改处方草稿

### 医生端功能
- 审核药师草稿处方
- 修改/确认处方并完成电子签名
- 直接接手高风险病例

## 技术架构

- **架构模式**: MVVM (Model-View-ViewModel)
- **数据库**: Room Persistence Library
- **依赖注入**: Hilt
- **UI框架**: Material Design
- **导航**: Android Jetpack Navigation Component
- **异步处理**: Kotlin Coroutines + Flow

## 项目结构

```
app/
├── src/main/
│   ├── java/com/medical/pharmacy/
│   │   ├── data/
│   │   │   ├── database/          # 数据库相关
│   │   │   ├── model/             # 数据模型
│   │   │   └── repository/        # 数据仓库
│   │   ├── di/                    # 依赖注入
│   │   ├── ui/                    # 用户界面
│   │   │   ├── login/             # 登录界面
│   │   │   ├── main/              # 主界面
│   │   │   ├── pharmacist/        # 药师功能
│   │   │   ├── doctor/            # 医生功能
│   │   │   ├── prescription/      # 处方管理
│   │   │   ├── workorder/         # 工作单管理
│   │   │   ├── patient/           # 患者管理
│   │   │   └── chat/              # 聊天功能
│   │   ├── service/               # 服务
│   │   └── receiver/              # 广播接收器
│   └── res/                       # 资源文件
└── build.gradle                   # 应用配置

web-admin/
├── src/                           # Web前端源码
│   ├── api/                       # API接口层
│   ├── components/                # 组件
│   ├── views/                     # 页面组件
│   ├── layout/                    # 布局组件
│   ├── router/                    # 路由管理
│   ├── store/                     # 状态管理
│   ├── styles/                    # 样式文件
│   ├── utils/                     # 工具函数
│   └── mocks/                     # Mock数据
├── dist/                          # 构建输出目录
└── index.html                     # Web入口文件
```

## 快速开始

### Android应用

1. **环境要求**
   - Android Studio Arctic Fox 或更高版本
   - Android SDK 24+
   - JDK 8+

2. **构建步骤**
   ```bash
   # 克隆项目
   git clone [项目地址]
   
   # 打开Android Studio
   # 导入项目
   # 等待Gradle同步完成
   
   # 运行应用
   # 选择模拟器或真机
   # 点击运行按钮
   ```

3. **测试账号**
   - 用户名: admin
   - 密码: 123456
   - 角色: 药师/医生

### Web前端应用

1. **本地预览**
   ```bash
   # 进入web-admin目录
   cd web-admin
   
   # 安装依赖
   npm install
   
   # 启动开发服务器
   npm run dev
   
   # 在浏览器中访问
   http://localhost:5173
   ```

2. **生产构建**
   ```bash
   # 进入web-admin目录
   cd web-admin
   
   # 构建生产版本
   npm run build
   
   # 预览生产版本
   npx http-server dist
   ```

3. **部署**
   - 将`web-admin/dist`目录上传到任何静态网站托管服务
   - 如GitHub Pages、Netlify、Vercel等

## 主要功能演示

### 1. 登录界面
- 支持药师和医生两种角色选择
- 用户名密码验证
- 角色权限控制

### 2. 仪表板
- 实时统计数据展示
- 待处理工作单数量
- 待审核处方数量
- 高风险病例提醒
- 快速操作入口

### 3. 工作单管理
- 工作单列表查看
- 状态筛选和搜索
- 新建工作单
- 工作单详情查看
- 状态更新

### 4. 处方管理
- 处方列表展示
- 处方状态跟踪
- 处方审核流程
- 电子签名功能
- 处方打印

### 5. 患者管理
- 患者信息管理
- 患者搜索功能
- 患者详情查看
- 病历记录管理

### 6. 聊天沟通
- 实时消息功能
- 图文消息支持
- 消息历史记录
- 未读消息提醒

## 开发指南

### 添加新功能

1. **创建数据模型**
   ```kotlin
   @Entity(tableName = "your_table")
   data class YourModel(
       @PrimaryKey val id: String,
       // 其他字段
   )
   ```

2. **创建DAO接口**
   ```kotlin
   @Dao
   interface YourDao {
       @Query("SELECT * FROM your_table")
       fun getAll(): Flow<List<YourModel>>
   }
   ```

3. **创建Repository**
   ```kotlin
   import javax.inject.Inject
   import kotlinx.coroutines.flow.Flow
   
   class YourRepository @Inject constructor(
       private val yourDao: YourDao
   ) {
       fun getAll(): Flow<List<YourModel>> = yourDao.getAll()
       
       fun insert(item: YourModel) {
           yourDao.insert(item)
       }
   }
   ```

4. **创建ViewModel**
   ```kotlin
   import androidx.lifecycle.ViewModel
   import androidx.lifecycle.asLiveData
   import javax.inject.Inject
   
   class YourViewModel @Inject constructor(
       private val repository: YourRepository
   ) : ViewModel() {
       val data = repository.getAll().asLiveData()
       
       fun refreshData() {
           // 使用repository刷新数据
           repository.getAll() // 实际使用repository
       }
   }
   ```

5. **创建UI界面**
   ```kotlin
   import android.os.Bundle
   import android.view.View
   import androidx.fragment.app.Fragment
   import androidx.fragment.app.viewModels
   
   class YourFragment : Fragment() {
       private val viewModel: YourViewModel by viewModels()
       
       override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
           super.onViewCreated(view, savedInstanceState)
           // 观察数据变化
           viewModel.data.observe(viewLifecycleOwner) { dataList: List<YourModel> ->
               // 更新UI
               updateUI(dataList)
           }
       }
       
       private fun updateUI(dataList: List<YourModel>) {
           // 在这里更新UI组件
           // 例如：更新RecyclerView、TextView等
           dataList.forEach { item: YourModel ->
               // 处理每个数据项
               println("处理项目: ${item.id}")
           }
       }
   }
   ```

### 数据库迁移

当需要修改数据库结构时：

1. 更新版本号
2. 创建迁移策略
3. 测试迁移过程

```kotlin
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [YourModel::class], // 修正：使用具体的实体类
    version = 2, // 更新版本号
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    companion object {
        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(database: SupportSQLiteDatabase) {
                // 迁移逻辑
                // 例如：添加新列
                // database.execSQL("ALTER TABLE your_table ADD COLUMN new_column TEXT")
            }
        }
    }
}
```

## 部署说明

### Android应用打包

1. **生成签名密钥**
   ```bash
   keytool -genkey -v -keystore my-release-key.jks -keyalg RSA -keysize 2048 -validity 10000 -alias my-alias
   ```

2. **配置签名信息**
   在`app/build.gradle`中配置签名配置

3. **生成APK**
   ```bash
   ./gradlew assembleRelease
   ```

### Web版本部署

1. **静态托管**
   - 上传`web-preview`目录到GitHub Pages
   - 或使用Netlify、Vercel等服务

2. **服务器部署**
   - 配置Nginx或Apache
   - 设置HTTPS证书
   - 配置域名解析

## 贡献指南

1. Fork项目
2. 创建功能分支
3. 提交更改
4. 创建Pull Request

## 许可证

本项目采用MIT许可证，详见LICENSE文件。

## 联系方式

如有问题或建议，请通过以下方式联系：

- 邮箱: [your-email@example.com]
- 项目地址: [GitHub项目链接]

## 更新日志

### v1.0.0 (2024-01-15)
- 初始版本发布
- 支持药师和医生登录
- 基础功能实现
- Web预览版本


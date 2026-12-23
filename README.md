# Android Mini App

一个可直接运行的安卓小程序脚手架，基于 **Kotlin + Jetpack Compose + Material 3**。

## 环境要求

- Android Studio（Ladybug 及以上）
- JDK 17
- Android SDK Platform 35
- 最低运行版本 Android 8.0（API 26）

## 如何运行

1. 打开 Android Studio → `File > Open`，选择本仓库根目录。
2. 首次打开时 Android Studio 会自动下载 Gradle 与依赖并生成 `gradle/wrapper`，等待 Sync 完成。
   若在命令行构建，先执行一次 `gradle wrapper --gradle-version 8.9` 生成 wrapper。
3. 连接手机（开启 USB 调试）或启动模拟器，点击 Run ▶️。

命令行构建：

```bash
./gradlew assembleDebug
```

产物：`app/build/outputs/apk/debug/app-debug.apk`

## 目录结构

```
app/src/main/java/com/sjlyes/miniapp/
├── MainActivity.kt              入口 Activity
├── navigation/MiniAppNavHost.kt 路由与底部导航
└── ui/
    ├── home/HomeScreen.kt       首页（卡片 + 计数器状态示例）
    ├── detail/DetailScreen.kt   二级页面（带返回）
    ├── profile/ProfileScreen.kt 「我的」页
    └── theme/                   Material 3 配色与字体
```

## 内置示例

- **页面导航**：Navigation Compose，首页 ↔ 详情页 ↔ 我的
- **状态管理**：`rememberSaveable` 计数器，旋转屏幕不丢状态
- **主题适配**：Material 3 + Android 12 动态取色，自动跟随深色模式
- **无二进制资源**：应用图标用矢量自适应图标（adaptive icon），克隆下来无需额外图片

## 改造为你的应用

1. 改包名：`app/build.gradle.kts` 里的 `namespace` 与 `applicationId`，同时重命名 `com/sjlyes/miniapp` 目录。
2. 改应用名：`app/src/main/res/values/strings.xml` 中的 `app_name`。
3. 加页面：在 `navigation/MiniAppNavHost.kt` 里新增 `composable("xxx") { ... }`，需要底部 Tab 时往 `tabs` 里加一项。
4. 加网络请求：引入 Retrofit / Ktor 后建议在 `MainActivity` 之外新建 `data` 层，用 ViewModel 承载请求状态。

## License

MIT

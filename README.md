# 待办提醒 Mini App

一个真正能用的安卓待办提醒应用，基于 **Kotlin + Jetpack Compose + Material 3 + Room**。

创建／勾选／删除待办，到点弹出系统通知提醒；关机重启后提醒自动重新排上。

## 已经实现的功能

- **待办 CRUD**：新建、编辑、删除、勾选完成，Room 本地数据库持久化
- **定时提醒**：AlarmManager 精确闹钟 + 系统通知，锁屏／待机也会响；重启后由 BootReceiver 恢复所有未到期的提醒
- **筛选**：全部 / 未完成 / 已完成
- **时间友好展示**：今天 14:30、明天 09:00、3月5日 08:00
- **主题**：Material 3 + Android 12 动态取色，跟随深色模式
- **权限处理**：Android 13+ 首次进入请求通知权限；精确闹钟权限缺失时自动降级为普通闹钟

## 环境要求

- Android Studio（Ladybug 及以上）
- JDK 17
- Android SDK Platform 35
- 最低运行版本 Android 8.0（API 26）

## 如何运行

1. Android Studio → `File > Open` 选择本仓库根目录，等待 Sync 完成。
2. 首次 Sync 会下载 Room / KSP / Compose 依赖，需要网络。
3. 连接手机（开启 USB 调试）或启动模拟器，点 Run ▶️。
4. 首次启动允许通知权限，然后新建一条待办、把提醒时间设在一两分钟后，息屏验证提醒。

命令行构建（需先生成 wrapper）：

```bash
gradle wrapper --gradle-version 8.9
./gradlew assembleDebug
```

产物：`app/build/outputs/apk/debug/app-debug.apk`

## 目录结构

```
app/src/main/java/com/sjlyes/miniapp/
├── MainActivity.kt              入口 Activity
├── MiniApp.kt                   Application：建库 + 建通知渠道
├── navigation/MiniAppNavHost.kt 路由与底部导航（待办 / 我的）
├── data/
│   ├── Task.kt                 Room 实体
│   ├── TaskDao.kt              增删改查与提醒查询
│   ├── AppDatabase.kt          数据库单例
│   └── TaskRepository.kt       保存时同步调度／取消提醒
├── reminder/
│   ├── ReminderScheduler.kt    AlarmManager 封装（含精确闹钟降级）
│   ├── ReminderReceiver.kt     到点发通知
│   ├── NotificationHelper.kt   通知渠道与通知构建
│   └── BootReceiver.kt         开机后重排未到期提醒
├── ui/
│   ├── tasks/TaskListScreen.kt 列表 + 筛选 + FAB
│   ├── tasks/TaskEditorDialog.kt 新建/编辑弹窗（日期 + 时间选择器）
│   ├── tasks/TaskViewModel.kt  状态与业务入口
│   ├── profile/ProfileScreen.kt 权限状态与关于
│   └── theme/                  Material 3 配色与字体
└── util/TimeFormat.kt          友好时间文案
```

## 关键实现笔记

- **提醒的触发时机**：只在 `reminderAt > 当前时间` 且任务未完成时排闹钟；勾选完成、删除、改时间都会先 cancel 旧闹钟。
- **精确闹钟**：Android 12+ 需要 `SCHEDULE_EXACT_ALARM`，没授权时用 `set()` 代替 `setExactAndAllowWhileIdle()`，部分机型可能延迟几分钟。
- **通知权限**：Android 13+ 的用户拒绝后提醒会静默失败，可在系统设置里重新开启。

## 下一步可以加

- 重复提醒（每天 / 每周）
- 锁屏通知上的「完成」快捷按钮
- 桌面小组件
- 云端同步

## License

MIT

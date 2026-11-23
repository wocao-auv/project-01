# NotePad 记事本

基于 Android 官方 NotePad 示例扩展的 Material Design 3 记事本应用。完成了课程要求的**笔记时间戳**与**笔记搜索**两项基本功能，并实现了**分类筛选、排序与置顶、偏好设置、导出与备份恢复**四项扩展功能。

## 功能完成情况

| 类型 | 功能 | 实现情况 |
| --- | --- | --- |
| 基本功能 | 笔记列表显示时间戳 | 显示最近修改时间，智能转换为“今天 / 昨天 / 月日 / 跨年”格式 |
| 基本功能 | 笔记内容搜索 | 同时匹配标题和正文，支持 250 ms 防抖与后台查询 |
| 扩展功能 1 | 笔记分类 | 预设及自定义分类，列表顶部 Chip 筛选，可与搜索条件叠加 |
| 扩展功能 2 | 排序与置顶 | 按修改时间、创建时间或标题排序；置顶笔记始终居前 |
| 扩展功能 3 | 偏好设置 | 浅色、深色、护眼、跟随系统四种主题；13–24 sp 字号；默认排序设置 |
| 扩展功能 4 | 导出与备份恢复 | 单条或全部导出 TXT；JSON 全量备份与恢复；重复笔记自动跳过 |

## 页面截图与功能说明

### 1. 笔记列表与时间戳

列表卡片展示标题、内容摘要、分类标签和最近修改时间。Work Plan 被置顶后显示图钉并排最前，其余笔记按所选规则排序。

| 笔记列表、分类与置顶 | 按正文关键字“milk”搜索 |
| --- | --- |
| <img src="docs/screenshots/01-list.png" width="280" alt="笔记列表"> | <img src="docs/screenshots/02-search.png" width="280" alt="搜索笔记"> |

### 2. 编辑、分类与排序

编辑页支持标题和正文输入、分类选择、置顶切换以及创建/修改时间显示，离开页面时自动保存。排序对话框提供三种排序方式。

| 编辑与分类 | 排序方式 |
| --- | --- |
| <img src="docs/screenshots/03-editor.png" width="280" alt="编辑笔记"> | <img src="docs/screenshots/04-sort.png" width="280" alt="排序对话框"> |

### 3. 个性化设置

设置页可切换主题、调整正文字号并选择默认排序。护眼主题使用米黄背景和深褐文字；深色主题完整覆盖列表、编辑器与设置页。

| 护眼主题与字号设置 | 深色主题列表 |
| --- | --- |
| <img src="docs/screenshots/05-settings-sepia.png" width="280" alt="护眼主题设置"> | <img src="docs/screenshots/06-dark-list.png" width="280" alt="深色主题"> |

### 4. 导出、备份与恢复

通过系统文件选择器导出或恢复文件，无需申请存储权限。备份文件包含标题、正文、创建时间、修改时间、分类和置顶状态；恢复时按“标题 + 创建时间”去重。

| 备份与导出菜单 | 系统备份文件选择器 |
| --- | --- |
| <img src="docs/screenshots/07-backup-menu.png" width="280" alt="备份菜单"> | <img src="docs/screenshots/08-backup-saf.png" width="280" alt="备份文件选择器"> |

## 技术实现

### 架构与数据流

```text
NotesListActivity / NoteEditorActivity / SettingsActivity
                         │
                         ▼
                 NotesRepository
                         │
                         ▼
                  NotePadProvider
                         │
                         ▼
                SQLiteOpenHelper / notes
```

- **ContentProvider + SQLite**：统一处理笔记增删改查，数据库升级为 v2 时增加 `category` 和 `pinned` 字段。
- **RecyclerView + Material 3**：卡片列表、Chip 分类筛选、FAB、对话框及主题配色。
- **SharedPreferences**：保存主题、字号和默认排序等用户偏好。
- **SAF（Storage Access Framework）**：通过 `CreateDocument` / `OpenDocument` 返回的 Uri 读写文件，适配 Android 分区存储。

### 时间戳

`TimeUtils.smart()` 将数据库中的毫秒时间戳转换为相对时间：当天显示“今天 HH:mm”，昨天显示“昨天 HH:mm”，同年显示月日，跨年显示完整年份。`NotesAdapter` 优先绑定 `modified`，为空时回退到 `created`。

### 搜索与筛选

搜索条件使用参数化 SQL，避免字符串拼接带来的注入问题，并同时匹配标题与正文：

```java
selection.append("(title LIKE ? OR note LIKE ?)");
String like = "%" + keyword + "%";
args.add(like);
args.add(like);
```

输入监听采用 250 ms 防抖；查询在后台线程执行，并通过 `loadToken` 丢弃快速连续输入产生的过期结果。分类筛选与搜索使用 `AND` 组合。

### 排序与置顶

所有排序规则都先按 `pinned DESC` 排列，因此置顶笔记不会被其他排序条件打乱：

| 排序方式 | SQL ORDER BY |
| --- | --- |
| 修改时间 | `pinned DESC, modified DESC` |
| 创建时间 | `pinned DESC, created DESC` |
| 标题 | `pinned DESC, title COLLATE NOCASE ASC` |

置顶操作只更新 `pinned` 字段，不修改笔记的最近修改时间。

### 导出与备份

TXT 文件写入 UTF-8 BOM，避免 Windows 记事本打开中文时乱码；文件名会移除非法字符。JSON 备份包含格式版本、导出时间和笔记数组，恢复时跳过已存在的重复记录。

## 工程结构

```text
app/src/main/java/com/example/android/notepad/
├── NotesListActivity.java   # 列表、搜索、分类筛选、排序、备份入口
├── NoteEditorActivity.java  # 新建/编辑、自动保存、分类、置顶、单条导出
├── SettingsActivity.java    # 主题、字号与默认排序设置
├── NotesAdapter.java        # RecyclerView 列表与时间戳展示
├── NotesRepository.java     # 数据访问、组合查询、分类与置顶操作
├── NotePadProvider.java     # ContentProvider 与 SQLite 数据库
├── NotePad.java             # URI、列名等数据库契约
├── Note.java                # 笔记模型
├── BackupUtils.java         # TXT 导出、JSON 备份与恢复
├── Prefs.java               # SharedPreferences 偏好读写
├── TimeUtils.java           # 智能时间格式
├── BaseActivity.java        # 主题和系统栏适配
└── NotePadApp.java          # 应用启动时的主题初始化
```

## 构建与运行

### 环境

- JDK 21（源码兼容级别 Java 17）
- Gradle 9.6.0、Android Gradle Plugin 9.5.0
- `minSdk 26`，`targetSdk 37`
- 验证设备：Android 15（API 35）模拟器

### 构建

```powershell
.\gradlew.bat assembleDebug
```

Debug APK 输出到：

```text
app/build/outputs/apk/debug/app-debug.apk
```

安装到已连接的设备或模拟器：

```powershell
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

## 使用说明

1. 点击右下角 **+** 新建笔记，输入标题和正文后保存；编辑已有笔记时离开页面也会自动保存。
2. 在顶部搜索框输入关键字，可按标题或正文筛选；点击分类 Chip 可进一步缩小范围。
3. 长按笔记可置顶/取消置顶、导出 TXT 或删除；编辑页也可直接切换分类和置顶状态。
4. 顶栏排序按钮用于切换排序规则；设置页可修改主题、字号和默认排序。
5. 顶栏更多菜单提供全部备份、从备份恢复以及全部导出为文本。

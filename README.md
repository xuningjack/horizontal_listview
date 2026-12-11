# horizontal_listview

水平滑动列表示例。原项目是 2014 年的 Java + 自定义 `AdapterView`（Eclipse/ADT）工程，现已用 **Kotlin + Jetpack Compose** 重写，使用 Gradle (Kotlin DSL) 构建。

## 运行界面

| 初始状态 | 点击选中 | 长按 |
|---|---|---|
| ![initial](images/screenshot_initial.png) | ![click](images/screenshot_click.png) | ![longclick](images/screenshot_longclick.png) |

| 滑到末尾 | 滑回最左侧（触发 scroll-to-start 回调） |
|---|---|
| ![scrolled](images/screenshot_scrolled.png) | ![start](images/screenshot_back_to_start.png) |

> 以上截图来自 Pixel 10a 模拟器（Android 17 / API 37）的真实运行结果。旧版效果图保留在 `images/0.jpg`。

## 功能与回调对应

| 旧版 `HorizontalListView` 回调 | 新版 `HorizontalList` 参数 | 触发时机 |
|---|---|---|
| `OnItemSelectedListener` | `onItemSelected` | 点击一个未选中的 item |
| `OnItemClickListener` | `onItemClick` | 点击 item |
| `OnItemLongClickListener` | `onItemLongClick` | 长按 item |
| `OnScrollLeftListener` | `onScrolledToStart` | 从非起点滑回最左侧 |

## 架构

单模块、单 Activity、单向数据流（UDF）。

```mermaid
flowchart LR
    Repo["ItemRepository\n(假数据 hello 0..9)"] --> VM["HorizontalListViewModel\nStateFlow&lt;HorizontalListUiState&gt;"]
    VM -- "collectAsStateWithLifecycle" --> Act["MainActivity\n(setContent + Scaffold)"]
    Act --> List["HorizontalList\n(LazyRow)"]
    List -- "onItemClick / onItemSelected\nonItemLongClick / onScrolledToStart" --> VM
    Theme["HorizontalListViewTheme\n(Material3, Android 12+ 动态取色)"] --> Act
```

| 层 | 文件 | 职责 |
|---|---|---|
| 数据 | `data/ItemRepository.kt` | `Item` 数据类与数据源 |
| 状态 | `HorizontalListViewModel.kt` | 持有 `HorizontalListUiState`（items、selectedId、lastEvent），处理事件 |
| UI | `ui/HorizontalList.kt` | 可复用的水平列表组件，无业务状态，全部通过参数与回调驱动 |
| UI | `ui/theme/Theme.kt` | Material3 主题，Android 12+ 动态取色，低版本回退静态配色 |
| 入口 | `MainActivity.kt` | `enableEdgeToEdge()`、装配 ViewModel 与 Composable |

### 新旧对照

| 旧版（Java） | 新版（Kotlin） |
|---|---|
| `HorizontalListView`（400 行，GestureDetector + Scroller 手写） | `LazyRow`（滑动、fling、回收由 Compose 负责） |
| `HorizontalAdapter` + `ViewHolder` | `items(key = …)` 的 Composable |
| `activity_main.xml` / `item_rec_user.xml` | Composable 代码，无布局 XML |
| `android-support-v4.jar` | AndroidX |
| Eclipse/ADT | Gradle Kotlin DSL + Version Catalog |

## 兼容性

| 项 | 值 | 说明 |
|---|---|---|
| `minSdk` | 24（Android 7.0） | Compose 实际可用下限附近；覆盖当前仍在使用的绝大多数主流设备 |
| `targetSdk` / `compileSdk` | 36（Android 16） | 满足 Google Play 对新应用的 target 要求；旧版 target 19 在 Android 14+ 上会被拒绝安装 |
| Manifest | `android:exported="true"` 显式声明 | Android 12+ 的强制要求 |
| 状态栏/导航栏 | `enableEdgeToEdge()` | Android 15+ 强制 edge-to-edge |
| 动态取色 | `Build.VERSION.SDK_INT >= S` 才启用 | 低版本不会崩溃 |

> 各 Android 版本的市场占有率会持续变化，请以 [Android Studio 版本分布](https://developer.android.com/studio/known-issues) / Google 官方分发仪表盘的最新数据为准（本次未联网核实具体数字）。如需覆盖 Android 5/6，可将 `minSdk` 降为 21，Compose 仍支持。

## 构建与运行

环境：JDK 17+（本次使用 JDK 21）、Android SDK（platform 36）。

```bash
# 在 local.properties 中指定 SDK（该文件已被 .gitignore 忽略）
echo "sdk.dir=/path/to/Android/sdk" > local.properties

./gradlew assembleDebug          # 构建 debug APK -> app/build/outputs/apk/debug/
./gradlew testDebugUnitTest      # 单元测试
./gradlew connectedDebugAndroidTest   # Compose UI 测试（需连接设备/模拟器）
./gradlew assembleRelease        # release（开启 R8 混淆与资源压缩，产物未签名）

adb install -r app/build/outputs/apk/debug/app-debug.apk
adb shell am start -n com.example.android_horizontal_listview/.MainActivity
```

## 技术栈

Kotlin 2.2 · AGP 9.0 · Gradle 9.1 · Compose BOM 2025.06 · Material3 · Lifecycle 2.9 · Activity Compose 1.10

## 目录结构

```
horizontal_listview/
├── build.gradle.kts / settings.gradle.kts / gradle.properties
├── gradle/libs.versions.toml            # 版本目录
├── app/
│   ├── build.gradle.kts
│   └── src/
│       ├── main/java/com/example/android_horizontal_listview/
│       │   ├── MainActivity.kt
│       │   ├── HorizontalListViewModel.kt
│       │   ├── data/ItemRepository.kt
│       │   └── ui/{HorizontalList.kt, theme/Theme.kt}
│       ├── test/            # ViewModel 单元测试
│       └── androidTest/     # Compose UI 测试
└── images/                  # README 截图
```
</Content>

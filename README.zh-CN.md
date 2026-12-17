[English](README.md) · [Deutsch](README.de.md) · [Español](README.es.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Português](README.pt.md) · [Русский](README.ru.md) · [हिन्दी](README.hi.md) · [**简体中文**](README.zh-CN.md)

# LoopTimer — 会等你的计时器

**设好休息时间，按自己的节奏走。**

LoopTimer 是一款免费的 Android 间隔计时器。休息多久由你提前设定，走多久由你当下决定。点一下终点旗，应用就会保存散步时长，开始下一轮休息倒计时。

**[下载最新 APK](https://github.com/SergeK76/LoopTimer/releases/latest)** · Android 8.0+ · 约 13 MB · 无网络权限、无广告、无跟踪

## 我为什么开发 LoopTimer

我身边一位亲近的人做了髋关节置换手术，正拄着拐杖重新学走路。每天需要定时起身，走一小段，再坐下来休息。休息时间是固定的，能走多久则取决于当时的身体状况。

我想找一款能提醒我们起身、又能等到散步结束再重新计时的应用。一直没找到合适的，于是我自己做了一个。

## 一轮计时如何进行

| 阶段 | 固定间隔计时器 | LoopTimer 散步模式 |
| --- | --- | --- |
| 休息时长 | 提前设定 | 提前设定 |
| 开始散步 | 按计划自动开始 | 反复提醒，直到你点“开始散步” |
| 散步时长 | 提前设定 | 秒表记录实际行走时间 |
| 下一轮休息 | 时间一到自动开始 | 点“结束散步”后开始 |

## 普通模式

例如，设定 30 分钟。倒计时结束后，计时器会反复提醒，直到你在应用或通知中点 **OK**。这时新一轮 30 分钟的倒计时开始。你可以一直重复这个过程。

## 散步模式

1. 在 **设置 → 散步** 中开启散步模式，设好休息时长，启动计时器。
2. 听到提醒后点 **开始散步**。提醒停止，秒表开始计时。屏幕和通知中都会显示这是今天的第几次散步。
3. 点终点旗 **结束散步**。LoopTimer 会保存本次散步记录，立即开始下一轮休息倒计时。

今天走两分钟，明天走五分钟，都不用改设置。

## 散步时听有声书

选择存放有声书、播客或音乐的文件夹。散步时音频会按顺序播放，结束散步时自动停止。下次散步时，播放器会从上次停下的位置回退 30 秒，帮你回忆前面的内容。

可以通过迷你播放器、锁屏界面或蓝牙耳机控制播放。来电或耳机断开连接时，音频会暂停，秒表继续计时。

## 散步记录

点图表图标，查看每次散步的开始时间和时长。还可以按天、周、月或年比较散步次数和累计时长。

## 适用场景

* 术后或受伤恢复期间，按医生建议交替安排步行和休息。
* 每天定时起身散步，增加活动机会。
* 按次数完成一组动作的训练和拉伸。
* 工作或学习时，定时离开屏幕休息。

## 更多功能

* **暂停：**可在应用内或通知中暂停并继续计时。
* **设置间隔：**通过滚轮选择小时（`00–23`）、分钟（`00–59`）和秒（`00–59`），也可使用预设值。长按预设可修改其时长。最近启动的四个间隔会显示在预设下方，方便快速重复使用。
* **选择提醒声音：**可试听系统闹钟、通知和铃声，也可选择设备中的音频文件。单独的开关可关闭声音，同时保留已选铃声。
* **振动和闪光灯：**可为提醒启用振动或相机闪光灯，也可测试振动。
* **屏幕控制：**提醒开始时唤醒屏幕，或在计时期间保持屏幕常亮。
* **切换显示和主题：**选择 3D 轨道或经典数字，以及浅色或深色主题。支持竖屏和横屏。每种主题有六套配色可选。
* **支持 9 种语言：**英语、俄语、西班牙语、葡萄牙语、德语、法语、简体中文、印地语和意大利语。
* **后台计时：**每一轮结束都按 Android 系统闹钟安排，因此熄屏和省电模式下提醒也能准时响起。前台服务保持计时运行；如果 Android 关闭了应用，计时会自动恢复。

## 隐私

所有数据都保存在你的设备上。应用无需联网或注册，无广告、订阅、应用内购买或使用情况分析。

## 安装

1. **[下载最新 APK](https://github.com/SergeK76/LoopTimer/releases/latest)**
2. 打开下载的 APK。如果 Android 提示，请允许从该来源安装应用。
3. 为了让计时器在后台更可靠地运行，请允许通知，并将 LoopTimer 的电池使用设置为**不受限制**。

## 支持项目

欢迎在 GitHub 上为项目加星、分享给朋友，或[提出改进建议或报告问题](https://github.com/SergeK76/LoopTimer/issues)。我很想知道你平时怎么用 LoopTimer。

## 许可证

[GPL-3.0](LICENSE)

<details>
<summary>开发者信息 — APK 构建、GitHub Actions 和项目结构</summary>

## 在本地构建 APK

需要 JDK 17、Android SDK Platform 34 和 Build Tools 34.0.0。可通过 Android Studio 安装 Android SDK。首次运行时，Gradle Wrapper 会下载 Gradle 8.7。如果 Gradle 找不到 Android SDK，请在项目根目录的 `local.properties` 中设置 SDK 路径（`sdk.dir=/path/to/Android/Sdk`）。此本地文件已加入 Git 忽略列表。

在项目根目录运行：

* macOS / Linux：`./gradlew assembleDebug`
* Windows：`gradlew.bat assembleDebug`

APK 将生成在 `app/build/outputs/apk/debug/app-debug.apk`。
上述本地构建用于开发。要构建与 GitHub Actions 签名一致的更新，请使用 `prepareReleaseApk`，并在 `~/.android/looptimer/` 中配置项目签名密钥。
签名后的 APK 位于 `app/build/outputs/distribution/`.

## 从 GitHub Actions 下载 APK

更新 `main` 分支时，GitHub 会自动构建。已发布的 APK 可在 [Releases](https://github.com/SergeK76/LoopTimer/releases) 下载。手动构建步骤如下：

1. 打开仓库的 **Actions** 标签页，选择 **Build Android APK**。
2. 点击 **Run workflow**，选择 `main` 分支并启动构建。
3. 构建成功后，下载 `LoopTimer_<version>` artifact，其中包含 `LoopTimer_<version>.apk`。
4. 在 Android 设备上解压并安装 APK。系统可能会要求允许从该来源安装应用。
5. 为了让计时器在后台更可靠地运行，请允许通知，并将 LoopTimer 的电池使用设置为**不受限制**。

## 项目结构

* `app/src/main/java/io/github/sergek76/looptimer/` — 应用界面、计时服务、设置和语言文本。
* `app/src/main/res/` — Android 资源和应用图标。
* `gradle/wrapper/`、`gradlew` 和 `gradlew.bat` — Gradle Wrapper。
* `.github/workflows/build_apk.yml` — 构建并发布 APK 的 workflow。

</details>

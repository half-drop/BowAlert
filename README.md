# Bow Alert

![Bow Alert Logo](src/main/resources/assets/bowalert/icon.png)

Bow Alert 是一个 Fabric 客户端预警模组。附近实体手持弓、弩或投掷类物品并大致朝向你时，它会在准星上方 30px 显示威胁图标。

## 用法

安装 Fabric Loader、Fabric API 与本模组后进入游戏即可，无需命令或额外配置。

- 检测半径为 50 格；中间有方块遮挡也会预警。
- 判定使用实体眼部视线和玩家动态扩展后的碰撞箱。距离越远，允许的偏差越大，最大不会把固定五格区域一概当作玩家。
- 弓按敌人的实际拉弓阶段显示原版弓材质；拉满时显示红色感叹号。
- 弩会显示上膛或未上膛状态；已上膛时显示红色感叹号。
- 多个目标同时朝向你时，显示威胁最高的一个，并以 `×N` 标示总数。满弓、已上膛弩与可立即投掷物优先；同级时更近者优先。

## 在 OBS 录像中隐藏预警（26.4）

安装 [OBS Overlay 2.3.0-beta.2 的 26.4 Fabric 版](https://github.com/half-drop/obs-overlay/releases/tag/26.4%2F2.3.0-beta.2)及其依赖。在 **OBS Overlay 配置 → 叠加组件 → BowAlert 预警** 启用开关；图标、感叹号和目标计数会作为同一个私密 HUD 组件绘制。开关默认关闭；没有安装 OBS Overlay 时，BowAlert 仍正常显示。

请用 **OBS 游戏捕获（Game Capture）** 检查保存的测试录像，确认玩家画面可见、录像中不可见。窗口捕获和显示器捕获不提供这项保证；OBS Overlay 渲染后端无法初始化时，预警会正常绘制而不是保持隐私。旧版 BowAlert 构建不包含这项联动。

## 支持版本

当前源码版本为 **1.0.3**，每个 Minecraft 版本使用独立的 JAR。请安装与游戏版本一致的文件。

| Minecraft | Java | Fabric API |
| --- | --- | --- |
| 26.4 | 25 | 0.169.3+26.4 |
| 26.3 | 25 | 0.161.0+26.3 |
| 26.2 | 25 | 0.154.2+26.2 |
| 1.21.11 | 21 | 0.141.4+1.21.11 |

Minecraft 26.4 需要 Fabric Loader **0.20.1 或更高版本**，其他目标需要 **0.19.5 或更高版本**。JAR 内声明对应的 Minecraft 与 Java 要求，避免加载到不兼容的游戏版本。

## 构建

默认构建 Minecraft 26.4。Gradle 和 Loom 使用 JDK 25 构建所有目标：

```powershell
.\gradlew.bat build
```

也可显式选择目标。1.21.11 产出的 JAR 仍以 Java 21 为运行目标：

```powershell
.\gradlew.bat build '-PmcTarget=1.21.11'
.\gradlew.bat build '-PmcTarget=26.2'
.\gradlew.bat build '-PmcTarget=26.3'
.\gradlew.bat build '-PmcTarget=26.4'
```

Linux / macOS 将 `.\gradlew.bat` 换为 `./gradlew`。输出位于 `build/libs/`，游戏安装使用不带 `-sources` 后缀的 JAR。

每次推送分支或创建 Pull Request，GitHub Actions 都会构建全部四个目标。创建 `v*` 格式的 Git 标签后，还会将四个版本作为 GitHub Release 附件发布，同时同步上传到 [Modrinth](https://modrinth.com/mod/bowalert)（仓库需配置 `MODRINTH_TOKEN` Secret）。

## 1.0.3 更新

- Minecraft 26.4 可通过 OBS Overlay 的组件开关隐藏 BowAlert 预警。OBS Overlay 仍为可选。

## 1.0.2 更新

- 增加 Minecraft 26.4 支持，保留先前版本的独立构建。
- 更新至 Loom 1.19.7、Gradle 9.8.0。

## 1.0.1 更新

- 增加 Minecraft 26.3 支持，26.2 / 26.3 共用 HUD 实现。
- 保留 Minecraft 1.21.11 和 26.2 的独立构建。
- 将构建工具固定到 Loom 1.17.21、Gradle 9.6.0，并按目标生成版本兼容声明。
- 修正 Modrinth 上传时文件字段名称与版本元数据不一致的问题。

# HomeSphereSystem — 智能家居管理系统

English summary: HomeSphereSystem is a Java-based smart-home management application with both a Swing GUI and a terminal/command UI. It supports loading/saving household data in a custom `.dat` format, device & member management, automation scenes, and energy reports. A runnable JAR / EXE is included in the `product/` folder.

## 项目概览

这是一个基于 Java 的智能家居管理系统（HomeSphereSystem），由学生作业演化而来。主要功能：

- 支持从本地 `.dat` 文本文件读取、解析并载入家庭（Household）、房间（Room）、用户（User）、设备（Device）、厂商（Manufacturer）、自动化场景（AutomationScene）等对象。
- 提供 Swing 图形界面（多面板）用于成员管理、设备管理、场景管理与能耗报表。
- 支持命令行/终端风格的 UI（位于 `UI/Terminal`）用于轻量操作与测试。
- 使用装饰器风格的 I/O 封装（`IO/InputToDat.java` / `IO/OutputToDat.java`）来读写 `.dat` 文件。

该仓库同时包含可执行文件：`product/HomeSphereSystem.jar` 和 `product/HomeSphereSystem.exe`（供直接体验）。

## 主要特性

- GUI（Swing）：登录、主界面（四面板：成员、设备、场景、能耗）、对话框式添加/删除/编辑操作。
- 数据持久化：将对象保存为自定义 `.dat` 文本行格式并按类名解析回对象实例。
- 自动场景触发：可手动触发场景（Scene）或通过场景动作（DeviceAction）驱动设备。
- 能耗统计：按时间区间统计并展示能耗（依赖设备实现了 EnergyReporting 接口）。
- 基本单元测试/演示程序：位于 `src/test/`，若想快速验证 I/O 与加载逻辑，可运行这些测试类的 main 方法。

## 要求

- JDK 17+（项目报告中使用 JDK 1.21；在本地开发建议使用相同或兼容版本）
- 推荐使用 IntelliJ IDEA（原作者使用 IntelliJ IDEA 2024.x）

## 快速开始（Windows cmd）

1. 使用打包好的可执行文件（最简单）

   - 运行 Jar（需要安装 Java）：

     ```cmd
     cd product
     java -jar HomeSphereSystem.jar
     ```

   - 或直接运行 exe：双击 `product\HomeSphereSystem.exe`（若有权限并且在 Windows 环境）

2. 从源码编译并运行（适合修改/开发）

   - 在项目根目录（包含 `src`）下，用命令行编译并运行：

     ```cmd
     rem 编译（将 class 文件输出到 out 文件夹）
     javac -d out -sourcepath src src\Main.java

     rem 运行
     java -cp out Main
     ```

   - 或在 IDE（IntelliJ/Eclipse）中直接导入项目并运行 `src/Main.java` 的 main 方法（它会展示登录窗口）。

3. 测试 I/O 与加载逻辑（演示）

   - 有若干测试程序位于 `src/test/`，例如 `ioTest`、`devicePanelTest` 等，这些类包含 `main` 方法，可在 IDE 中直接运行来验证功能或在命令行编译后运行。

## 数据文件与格式

- 默认数据文件：`src/data/household.dat`（仓库中已包含示例数据）
- I/O 核心：
  - `IO/OutputToDat.java`：将 `.dat` 文件按行读入为 `List<String>`。
  - `IO/InputToDat.java`：把对象转换为 `.dat` 风格的一行字符串并追加写入文件。
  - `service/FileService.java`：基于上述工具解析 `.dat` 中每一行，使用 Java 反射与正则表达式创建对应 `model.*` 下的对象，并按预定义顺序将它们注入到内存模型中（例如 Household 要先于 User/Room/Device 被加载）。

- 注意与限制（在 README 的“已知问题”部分也有说明）：
  - `.dat` 解析依赖自定义行格式（例如：`Manufacturer{manufacturerId=1, name='xx', protocols=ZigBee}`），解析器通过正则与反射创建实例并设置字段。
  - 对象间的关联（如 Device -> Room、DeviceAction -> Device、Household.admin）在解析过程中由 `FileService` 特别处理：它假设数据按某种顺序加载（Household 先），并在加载完特定类型后回填关联引用。

## 项目结构（概览）

- `src/`：源码主目录
  - `model/`：领域模型（Household, Room, Device 及子类, User, AutomationScene, Manufacturer, RunningLog 等）
  - `service/`：业务逻辑与服务（`FileService`, `DeviceManagerService`, `MemberManageService`, `LogService`, `EnergyReportingManagerService` 等）
  - `IO/`：自定义读写 `.dat` 的封装类（`InputToDat`, `OutputToDat`）
  - `UI/`：界面相关
    - `Graphic/`：Swing 图形界面（frame, panel, dialog 等）
    - `Terminal/`：命令行/控制台交互实现
  - `exception/`：自定义异常类
  - `test/`：若干演示/测试用例（均是带 `main` 的演示类）
  - `util/`：工具类（反射查找字段、拆分顶层逗号等）

- `product/`：作者提供的打包产物（`HomeSphereSystem.jar`, `HomeSphereSystem.exe`）

- `src/data/household.dat`：示例数据文件

## 常见操作说明

- 加载自定义 `.dat` 文件：在 GUI 主界面点击“加载文件”，选择 `.dat` 文件，程序会使用 `FileService` 的 `loadAllObjects()` 将内容加载到内存模型并刷新各面板。
- 添加设备：GUI 提供动态表单；根据设备类型显示不同属性（例如 LightBulb 有亮度与色温，AirConditioner 有目标温度等）。
- 导入/导出：当前实现把对象追加写入 `.dat`（`InputToDat.saveObjToDatFile`），读取使用 `OutputToDat.readDatFile()`。

## 已知问题与限制

- `.dat` 解析器对 `AutomationScene` 中的列表格式和 `DeviceAction` 的复杂字段解析有已知的限制（作者在报告中记录了部分边缘场景）。因此：
  - 自动场景中如果某些字段格式不符合预期，解析器可能跳过某些关联回填或抛出异常。
  - 解析实现含有若干「先加载 Household 再回填引用」的设计决策，若文件中对象顺序极端混乱，可能导致查找失败。
- 当前版本对对象变更后的写回（更新 `.dat` 中已有行）支持有限，主要以追加为主；若希望实现“编辑后更新文件”的功能，需要实现根据对象 ID 定位并替换相应行的逻辑。

这些限制都在 `report.md` 中有更详细的设计说明与原因分析。

## 单元 / 集成测试

仓库中有若干演示/测试类在 `src/test/`，例如：
- `ioTest`：测试 `.dat` 的读取/解析与加载流程（可直接运行其 main 方法以观察加载输出）。
- 其他 `*Test.java` 文件：用于展示 GUI 面板或功能演示。

运行方式：在 IDE 中右键 Run 对应 `main` 方法类，或在命令行先编译后运行：

```cmd
javac -d out -sourcepath src src\test\ioTest.java
java -cp out test.ioTest
```

（注：有些测试类依赖于项目其他类，直接编译单个测试文件时可能需要同时编译多文件或在 IDE 中运行会更方便。）

## 贡献与改进建议

欢迎在本仓库基础上进行下列改进：

- 改进 `.dat` 的格式说明与解析容错性，使用更稳健的序列化（例如 JSON / YAML / protobuf）以减少解析复杂度。
- 实现对已有 `.dat` 的**更新/删除**操作（而不是仅追加），并在更改时按需写回整个文件或使用临时文件替换策略。
- 为 GUI 增加更丰富的单元测试（例如使用 AssertJ-Swing）以及 CI 流水线来自动化构建与测试。
- 将部分硬编码的文件路径改为可配置（命令行参数或配置文件）。

如果你想贡献：
1. Fork 本仓库
2. 新建分支，提交你的改动
3. 发起 Pull Request，描述你的改动与测试步骤

## 屏幕截图

作者在 `report.md` 中包含了许多演示截图（登录、主界面、面板操作等）。你可以将这些截图或更精炼的演示图放入仓库的 `docs/` 或 `screenshots/` 目录，并在本 README 中引用。

## 版权与许可

当前仓库没有在源代码中包含明确的 OSS 许可证声明（请在发布前选择合适的许可证）。建议使用 MIT 许可：

```
MIT License (recommended)
```

如果你希望，我可以直接为仓库添加一个 `LICENSE` 文件并把 README 中的许可字段更新为明确的许可证。

---

如果你愿意，我可以接下来：

- 把 README 的中英文版本分离为 `README.md`（中文主文档）和 `README_EN.md`（英文版）；
- 在仓库根添加 `LICENSE`（例如 MIT）；
- 将演示截图统一收集到 `docs/screenshots/` 并在 README 中引用它们。

请选择要我继续做的下一步（例如：添加 LICENSE、生成 README_EN.md 或把截图整理到 docs/）。

# 软件工程实训任务一报告：代码规范与标注

## 一、样例工程结构分析

### 1.1 工程概述

World of Zuul 是一个用 Java 实现的文本冒险游戏。程序启动后在控制台输出欢迎信息和当前房间描述，随后进入“读取命令—执行命令”的主循环；玩家通过 `go` 命令在若干房间组成的迷宫移动，通过 `quit` 退出。

原始样例工程缺少 Maven 构建文件，且源码目录不符合 Maven 约定。本次实践中先将源码迁移到 `src/main/java`，补充 `pom.xml`（UTF-8 编码、JDK 17、JUnit 5、Surefire、JaCoCo），使工程可以通过 Maven 完成编译、测试和打包。

### 1.2 原有代码结构与职责

| 类 | 职责 |
| --- | --- |
| `Game` | 游戏主类。创建房间、维护当前房间、运行主命令循环，并负责具体命令的分派与执行 |
| `Room` | 表示一个房间，保存描述和出口表（方向 → 相邻房间） |
| `Parser` | 从标准输入读取一行，拆分为命令词和参数，生成 `Command` 对象 |
| `CommandWords` | 维护合法命令词数组，判断输入是否为合法命令 |
| `Command` | 保存命令词和第二个单词，本身不包含执行逻辑 |
| `Main` | 程序入口，创建 `Game` 并调用 `play()` |

原有结构的问题：

1. `Game.processCommand()` 用一串 `if-else` 分派命令，新增命令必须修改该方法，违反开闭原则，方法会不断膨胀；
2. `Command` 只是一个数据容器，命令的执行逻辑散落在 `Game` 中，职责分配不合理；
3. `Room` 只能表示出口，无法存放物品；玩家没有独立对象，无法表示背包与负重；
4. 命令词硬编码在字符串数组中，与实际执行逻辑分离，容易不一致；
5. `Room.getExitString()` 使用字符串 `+=` 拼接，存在性能与规范问题。

### 1.3 改进后的类图

```mermaid
classDiagram
    class Main
    class Game {
        -Parser parser
        -Player player
        -Deque~Room~ previousRooms
        +play()
        +getCurrentRoom() Room
        +setCurrentRoom(Room room)
        +goBack() boolean
        +getPlayer() Player
    }
    class Player {
        -String name
        -Room currentRoom
        -Map~String,Item~ items
        -double maxWeight
        +canCarry(Item item) boolean
        +takeItem(Item item)
        +dropItem(String name) Item
        +dropAll() List~Item~
        +getTotalWeight() double
    }
    class Room {
        -String description
        -Map~String,Room~ exits
        -Map~String,Item~ items
        +setExit(String direction, Room neighbor)
        +getExit(String direction) Room
        +addItem(Item item)
        +getItem(String name) Item
        +removeItem(String name) Item
        +getTotalWeight() double
    }
    class Item {
        -String name
        -String description
        -double weight
        +describe() String
    }
    class MagicCookie {
        -double bonusWeight
    }
    class TransportRoom
    class Command {
        <<abstract>>
        #String secondWord
        +execute(Game game) boolean
    }
    class GoCommand
    class HelpCommand
    class LookCommand
    class TakeCommand
    class DropCommand
    class ItemsCommand
    class BackCommand
    class EatCommand
    class QuitCommand
    class CommandWords {
        -Map~String,Command~ commands
        +get(String word) Command
        +showAll()
    }
    class Parser {
        -CommandWords commands
        -Scanner reader
        +getCommand() Command
    }

    Main --> Game
    Game *-- Parser
    Game *-- Player
    Game --> Room
    Player --> Room
    Player o-- Item
    Room o-- Item
    Item <|-- MagicCookie
    Room <|-- TransportRoom
    Parser --> CommandWords
    CommandWords o-- Command
    Command <|-- GoCommand
    Command <|-- HelpCommand
    Command <|-- LookCommand
    Command <|-- TakeCommand
    Command <|-- DropCommand
    Command <|-- ItemsCommand
    Command <|-- BackCommand
    Command <|-- EatCommand
    Command <|-- QuitCommand
    GoCommand ..> Game
    TakeCommand ..> Game
    DropCommand ..> Game
    BackCommand ..> Game
    EatCommand ..> Game
    Game ..> TransportRoom
```

## 二、设计改进：用命令模式替代 if-else 分派

### 2.1 问题描述

原实现中，`Game.processCommand()` 根据命令词逐个 `if-else` 判断并调用对应方法。每增加一条命令，都要在方法中插入新的分支，同时可能新增一个私有方法，`Game` 逐渐变成“上帝类”。

### 2.2 解决思路

采用命令模式（Command Pattern）：

1. 把 `Command` 定义为抽象类，声明抽象方法 `boolean execute(Game game)`，命令的第二个单词由基类保存；
2. 每条命令对应一个子类（`GoCommand`、`HelpCommand`、`LookCommand`、`TakeCommand`、`DropCommand`、`ItemsCommand`、`BackCommand`、`QuitCommand`），由子类自己完成执行逻辑；
3. `CommandWords` 维护“命令词 → 命令对象”的映射，构造时一次性注册；
4. `Parser` 只负责把输入解析为命令对象，未知命令返回 `null`；
5. `Game.play()` 的主循环简化为“取命令 → 执行命令”，不再包含任何具体命令的判断。

### 2.3 改进效果

- 新增命令只需新增一个 `Command` 子类并在 `CommandWords` 注册一行，`Game` 无需修改，满足开闭原则；
- 命令的执行逻辑内聚在各自类中，`Game` 只负责游戏状态与主循环，职责更清晰；
- `CommandWords` 成为唯一的命令注册表，帮助信息与实际支持的命令自动保持一致；
- 每个命令类都可以独立进行单元测试。

## 三、功能扩充

本次共完成 5 项功能扩充，命令的注册方式统一通过 `CommandWords` 完成。

### 3.1 房间物品与 look 命令

- 新增 `Item` 类，包含名称、描述、重量；
- `Room` 内部增加物品表 `Map<String, Item>`，支持放置、查找、移除物品以及统计总重量；
- 新增 `look` 命令，输出当前房间的描述、出口和房间内全部物品。

示例：

```text
> look
You are outside the main entrance of the university.
Exits: east south west
Items here:
  map (1.0kg) - a campus map
```

### 3.2 Player 类与 take / drop / items 命令

- 新增 `Player` 类，保存姓名、当前房间、背包物品和负重上限（默认 5.0kg）；
- `Player.canCarry(Item)` 在拾取前判断总重量是否超限；
- 新增 `take` 命令：从房间拾取指定物品；物品不存在或超重时给出提示且不改变状态；
- 新增 `drop` 命令：把指定物品放回当前房间，`drop all` 丢弃全部物品；
- 新增 `items` 命令：分别列出房间物品与总重量、背包物品与总重量。

超重示例：

```text
> take laptop
You cannot carry the laptop: it would exceed your weight limit of 5.0kg.
```

### 3.3 back 命令

- `Game` 内部维护 `Deque<Room> previousRooms` 作为访问历史；
- 每次通过 `setCurrentRoom()` 移动时将原房间压栈；
- 新增 `back` 命令调用 `Game.goBack()` 出栈并返回上一房间；重复执行可逐层回退，直到起点；
- 位于起点时输出提示，不改变状态。

### 3.4 魔法饼干与 eat 命令

- 新增 `MagicCookie` 类，继承 `Item`，额外保存吃掉后提升的负重上限 `bonusWeight`；
- 在办公室放置一块魔法饼干（0.5kg，提升 2.0kg 负重上限）；
- 新增 `eat` 命令：可以吃掉背包中的饼干，也可以直接吃掉当前房间中的饼干；普通物品不可食用，会给出提示；
- `Player` 增加 `increaseMaxWeight(double)`，吃掉饼干后负重上限由 5.0kg 提升到 7.0kg。

示例：

```text
> take cookie
You took the cookie (0.5kg).
> eat cookie
You eat the cookie. Your weight limit is now 7.0kg.
```

### 3.5 随机传送房间

- 新增 `TransportRoom` 类，继承 `Room`，仅作为房间类型标记，不包含传送逻辑；
- 在酒吧北侧新增一间传送室；
- `Game` 维护全部房间列表 `List<Room>` 和随机数生成器 `Random`，当玩家进入 `TransportRoom` 时，`setCurrentRoom()` 会从非传送房间中随机选择一个作为目的地；
- `Game` 增加带 `Random` 参数的构造方法，便于单元测试传入固定种子，使传送结果可复现。

示例：

```text
> go north
A mysterious force swirls around you and teleports you away!
You are in a computing lab.
Exits: east north
```

传送后仍可使用 `back` 命令回到进入传送室之前所在的房间。

## 四、代码规范与注释

- 所有类、公共方法、字段均按 Javadoc 规范注释，包含用途说明、`@param`、`@return`、`@version`；
- 命名遵循 Java 约定：类名 PascalCase、方法和变量 camelCase、常量全大写；
- 统一使用 4 空格缩进、大括号换行风格；
- `Room.getExitString()` 改用 `StringBuilder` 拼接，避免循环内字符串相加；
- `pom.xml` 设置 `project.build.sourceEncoding=UTF-8`，保证中文注释在各平台编译一致。

## 五、单元测试

使用 JUnit 5 编写 7 个测试类，共 31 个测试用例，覆盖：

| 测试类 | 覆盖内容 |
| --- | --- |
| `RoomTest` | 出口设置与查找、不存在出口、物品增删、重量统计、空房间提示 |
| `PlayerTest` | 负重上限判断、拾取/丢弃后的重量变化、`drop all`、房间状态 |
| `ParserTest` | `go`/`look`/`take`/`drop`/`items`/`back` 解析、未知与空输入返回 `null` |
| `CommandTest` | 移动成功与失败、拾取、超重拒绝、丢弃、`drop all`、`back` 回退、`quit` 参数判断 |
| `CookieTest` | 从背包/房间吃掉饼干后负重上限提升、普通物品不可食用、物品不存在 |
| `TeleportTest` | 进入传送房间后随机跳转、传送后 `back` 返回原房间 |
| `GameTest` | 脚本化输入驱动整局游戏，验证端到端输出 |

测试结果：

```text
Tests run: 31, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

JaCoCo 统计：行覆盖率约 90%，核心类 `Game`、`Room`、`Player`、`Item` 均达到 89% 以上。

运行方式：

```bash
mvn test
```

覆盖率报告生成在 `target/site/jacoco/index.html`。

## 六、构建与运行

```bash
mvn clean package          # 编译、测试并打包
java -jar target/world-of-zuul-1.0-SNAPSHOT.jar
mvn exec:java              # 直接运行 Main
```

游戏支持的命令：`go`、`help`、`look`、`take`、`drop`、`items`、`eat`、`back`、`quit`。

## 七、后续可扩展方向

1. 引入 Checkstyle 并在 GitHub Actions 中执行格式检查；
2. 增加更多房间与谜题，扩充地图规模；
3. 为游戏增加图形界面或存档功能。

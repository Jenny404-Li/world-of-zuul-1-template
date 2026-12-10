package cn.edu.whut.sept.zuul;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Random;

/**
 * 该类是“World-of-Zuul”应用程序的主类。
 * 《World of Zuul》是一款简单的文本冒险游戏。用户可以在一些房间组成的迷宫中探险。
 * 你们可以通过扩展该游戏的功能使它更有趣!.
 *
 * 如果想开始执行这个游戏，用户需要创建Game类的一个实例并调用“play”方法。
 *
 * Game类的实例将创建并初始化所有其他类:它创建所有房间，并将它们连接成迷宫；它创建解析器
 * 接收用户输入，并将用户输入转换成命令后开始运行游戏。
 *
 * @author  Michael Kölling and David J. Barnes
 * @version 1.2
 */
public class Game
{
    /** 用户输入解析器。 */
    private Parser parser;
    /** 当前玩家。 */
    private Player player;
    /** 玩家到过的房间历史，用于支持back命令逐层回退。 */
    private final Deque<Room> previousRooms;
    /** 地图中的全部房间，供随机传送使用。 */
    private final List<Room> rooms;
    /** 随机数生成器，用于随机传送。 */
    private final Random random;

    /**
     * 创建游戏并初始化内部数据和解析器.
     */
    public Game()
    {
        this(new Random());
    }

    /**
     * 创建游戏并指定随机数生成器。
     *
     * <p>该构造方法便于在单元测试中传入固定种子的Random对象，
     * 使随机传送的结果可复现。</p>
     *
     * @param random 随机数生成器
     */
    public Game(Random random)
    {
        this.random = random;
        this.rooms = new ArrayList<>();
        this.previousRooms = new ArrayDeque<>();
        createRooms();
        parser = new Parser();
    }

    /**
     * 创建所有房间对象并连接其出口用以构建迷宫，同时在房间中放置初始物品.
     */
    private void createRooms()
    {
        Room outside, theater, pub, lab, office;
        TransportRoom transporter;

        // create the rooms
        outside = new Room("outside the main entrance of the university");
        theater = new Room("in a lecture theater");
        pub = new Room("in the campus pub");
        lab = new Room("in a computing lab");
        office = new Room("in the computing admin office");
        transporter = new TransportRoom("in a teleport chamber, the air crackling with magic");

        // initialise room exits
        outside.setExit("east", theater);
        outside.setExit("south", lab);
        outside.setExit("west", pub);

        theater.setExit("west", outside);

        pub.setExit("east", outside);
        pub.setExit("north", transporter);

        lab.setExit("north", outside);
        lab.setExit("east", office);

        office.setExit("west", lab);

        // place items in rooms
        outside.addItem(new Item("map", "a campus map", 1.0));
        theater.addItem(new Item("programme", "a lecture programme", 1.0));
        pub.addItem(new Item("mug", "a beer mug", 2.0));
        lab.addItem(new Item("laptop", "a portable computer", 3.0));
        office.addItem(new Item("key", "an office key", 1.0));
        office.addItem(new MagicCookie("cookie", "a magic cookie", 0.5, 2.0));

        rooms.add(outside);
        rooms.add(theater);
        rooms.add(pub);
        rooms.add(lab);
        rooms.add(office);
        rooms.add(transporter);

        player = new Player("player", outside, 5.0);
    }

    /**
     *  游戏主控循环，直到用户输入退出命令后结束整个程序.
     *
     *  <p>循环中只负责读取命令并交由命令对象执行，不再包含具体命令的分派逻辑，
     *  新增命令时不需要修改本方法。</p>
     */
    public void play()
    {
        printWelcome();

        // Enter the main command loop.  Here we repeatedly read commands and
        // execute them until the game is over.

        boolean finished = false;
        while (! finished) {
            Command command = parser.getCommand();
            if(command == null) {
                System.out.println("I don't know what you mean...");
            }
            else {
                finished = command.execute(this);
            }
        }
        System.out.println("Thank you for playing.  Good bye.");
    }

    /**
     * 向用户输出欢迎信息.
     */
    private void printWelcome()
    {
        System.out.println();
        System.out.println("Welcome to the World of Zuul!");
        System.out.println("World of Zuul is a new, incredibly boring adventure game.");
        System.out.println("Type 'help' if you need help.");
        System.out.println();
        System.out.println(getCurrentRoom().getLongDescription());
    }

    /**
     * 打印当前游戏支持的所有命令词.
     */
    public void showCommands()
    {
        parser.showCommands();
    }

    /**
     * 获取当前玩家对象.
     *
     * @return 当前玩家
     */
    public Player getPlayer()
    {
        return player;
    }

    /**
     * 获取玩家当前所在的房间.
     *
     * @return 当前房间对象
     */
    public Room getCurrentRoom()
    {
        return player.getCurrentRoom();
    }

    /**
     * 把玩家移动到指定房间，并记录移动前的房间以便回退.
     *
     * <p>如果目标房间是传送房间，玩家会被随机传送到地图中的另一个非传送房间。</p>
     *
     * @param room 玩家将要进入的房间
     */
    public void setCurrentRoom(Room room)
    {
        previousRooms.push(player.getCurrentRoom());
        player.setCurrentRoom(room);

        if(room instanceof TransportRoom) {
            System.out.println("A mysterious force swirls around you and teleports you away!");
            player.setCurrentRoom(randomDestination(room));
        }
    }

    /**
     * 从地图中随机选择一个可作为传送目标的房间。
     *
     * @param from 传送房间本身，不应作为目标
     * @return 随机选中的目标房间
     */
    private Room randomDestination(Room from)
    {
        List<Room> candidates = new ArrayList<>();
        for(Room room : rooms) {
            if(room != from && !(room instanceof TransportRoom)) {
                candidates.add(room);
            }
        }
        return candidates.get(random.nextInt(candidates.size()));
    }

    /**
     * 把玩家带回上一个到过的房间.
     *
     * @return 回退成功返回true；若已经位于起点（没有历史房间）则返回false
     */
    public boolean goBack()
    {
        if(previousRooms.isEmpty()) {
            return false;
        }
        player.setCurrentRoom(previousRooms.pop());
        return true;
    }
}

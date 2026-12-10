package cn.edu.whut.sept.zuul;

/**
 * "items"命令：列出当前房间内的所有物品及其总重量，
 * 以及玩家随身携带的所有物品及其总重量。
 *
 * @version 1.0
 */
public class ItemsCommand extends Command
{
    /**
     * 输出房间物品与玩家背包信息。
     *
     * @param game 当前游戏对象
     * @return 始终返回false，查看指令不会结束游戏
     */
    @Override
    public boolean execute(Game game)
    {
        Room currentRoom = game.getCurrentRoom();
        Player player = game.getPlayer();

        System.out.println(currentRoom.getItemString());
        System.out.println("Total weight in this room: " + currentRoom.getTotalWeight() + "kg");
        System.out.println();
        System.out.println(player.getItemString());
        System.out.println("Total weight carried: " + player.getTotalWeight()
                + "kg / " + player.getMaxWeight() + "kg");
        return false;
    }
}

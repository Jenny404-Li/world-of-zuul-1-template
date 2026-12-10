package cn.edu.whut.sept.zuul;

/**
 * "look"命令：查看当前房间的完整信息，包括房间描述、出口和房间内的所有物品。
 *
 * @version 1.0
 */
public class LookCommand extends Command
{
    /**
     * 输出当前房间的详细信息。
     *
     * @param game 当前游戏对象
     * @return 始终返回false，查看指令不会结束游戏
     */
    @Override
    public boolean execute(Game game)
    {
        Room currentRoom = game.getCurrentRoom();
        System.out.println(currentRoom.getLongDescription());
        System.out.println(currentRoom.getItemString());
        return false;
    }
}

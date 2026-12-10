package cn.edu.whut.sept.zuul;

/**
 * "go"命令：把玩家移动到当前房间指定方向的相邻房间。
 *
 * <p>命令格式为"go 方向"，例如"go east"。如果缺少方向参数，
 * 或者该方向没有出口，则向用户输出提示信息。</p>
 *
 * @version 1.0
 */
public class GoCommand extends Command
{
    /**
     * 执行移动操作。
     *
     * @param game 当前游戏对象
     * @return 始终返回false，移动指令不会结束游戏
     */
    @Override
    public boolean execute(Game game)
    {
        if(!hasSecondWord()) {
            System.out.println("Go where?");
            return false;
        }

        String direction = getSecondWord();
        Room nextRoom = game.getCurrentRoom().getExit(direction);

        if(nextRoom == null) {
            System.out.println("There is no door!");
        }
        else {
            game.setCurrentRoom(nextRoom);
            System.out.println(game.getCurrentRoom().getLongDescription());
        }

        return false;
    }
}

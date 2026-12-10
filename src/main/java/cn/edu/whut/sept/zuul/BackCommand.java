package cn.edu.whut.sept.zuul;

/**
 * "back"命令：把玩家带回上一个到过的房间。
 *
 * <p>游戏内部维护了一个房间访问栈，玩家每次移动到新房间时都会把原来的房间
 * 压栈，因此重复使用"back"命令可以逐层回退，直到回到游戏起点。</p>
 *
 * @version 1.0
 */
public class BackCommand extends Command
{
    /**
     * 执行回退操作。
     *
     * @param game 当前游戏对象
     * @return 始终返回false，回退指令不会结束游戏
     */
    @Override
    public boolean execute(Game game)
    {
        if(game.goBack()) {
            System.out.println(game.getCurrentRoom().getLongDescription());
        }
        else {
            System.out.println("You are already at the start of your journey.");
        }
        return false;
    }
}

package cn.edu.whut.sept.zuul;

/**
 * "quit"命令：结束游戏。
 *
 * <p>如果用户在"quit"之后还输入了其他单词，则认为用户误输入，
 * 输出提示并继续游戏。</p>
 *
 * @version 1.0
 */
public class QuitCommand extends Command
{
    /**
     * 执行退出判断。
     *
     * @param game 当前游戏对象
     * @return 用户确认退出时返回true，否则返回false
     */
    @Override
    public boolean execute(Game game)
    {
        if(hasSecondWord()) {
            System.out.println("Quit what?");
            return false;
        }
        return true;
    }
}

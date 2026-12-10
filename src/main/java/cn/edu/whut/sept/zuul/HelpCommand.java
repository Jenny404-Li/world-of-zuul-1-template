package cn.edu.whut.sept.zuul;

/**
 * "help"命令：向用户输出游戏帮助信息以及当前支持的所有命令词。
 *
 * @version 1.0
 */
public class HelpCommand extends Command
{
    /**
     * 输出帮助信息。
     *
     * @param game 当前游戏对象，用于获取已注册的命令列表
     * @return 始终返回false，帮助指令不会结束游戏
     */
    @Override
    public boolean execute(Game game)
    {
        System.out.println("You are lost. You are alone. You wander");
        System.out.println("around at the university.");
        System.out.println();
        System.out.println("Your command words are:");
        game.showCommands();
        return false;
    }
}

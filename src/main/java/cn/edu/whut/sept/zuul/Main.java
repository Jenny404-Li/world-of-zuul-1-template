package cn.edu.whut.sept.zuul;

/**
 * 程序的入口类。
 *
 * <p>创建游戏对象并启动主循环。</p>
 *
 * @version 1.0
 */
public class Main
{
    /**
     * 程序入口方法。
     *
     * @param args 命令行参数，本程序不使用
     */
    public static void main(String[] args)
    {
        Game game = new Game();
        game.play();
    }
}

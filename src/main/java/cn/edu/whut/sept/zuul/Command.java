package cn.edu.whut.sept.zuul;

/**
 * 游戏命令的抽象基类。
 *
 * <p>每一条用户命令都被封装成一个独立的Command子类对象，由该对象自己负责
 * 命令的执行逻辑。这样在增加新命令时，只需要新增一个子类并在CommandWords
 * 中注册，而不需要修改Game类的命令分派代码。</p>
 *
 * <p>命令对象保存指令的第二个单词（例如"go east"中的"east"），
 * 具体含义由各子类自行解释。</p>
 *
 * @version 1.0
 */
public abstract class Command
{
    /** 命令的第二个单词，没有时为null。 */
    private String secondWord;

    /**
     * 创建一个不含第二个单词的命令对象。
     */
    public Command()
    {
        secondWord = null;
    }

    /**
     * 获取命令的第二个单词。
     *
     * @return 第二个单词；若用户只输入了一个单词则返回null
     */
    public String getSecondWord()
    {
        return secondWord;
    }

    /**
     * 判断命令是否带有第二个单词。
     *
     * @return 带有第二个单词时返回true，否则返回false
     */
    public boolean hasSecondWord()
    {
        return secondWord != null;
    }

    /**
     * 设置命令的第二个单词。
     *
     * @param secondWord 用户输入中除命令词以外的第二个单词
     */
    public void setSecondWord(String secondWord)
    {
        this.secondWord = secondWord;
    }

    /**
     * 执行本条命令。
     *
     * @param game 当前游戏对象，命令通过它访问和修改游戏状态
     * @return 若该命令要求结束整个游戏则返回true，否则返回false
     */
    public abstract boolean execute(Game game);
}

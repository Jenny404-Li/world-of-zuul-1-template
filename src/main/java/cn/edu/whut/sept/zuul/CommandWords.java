package cn.edu.whut.sept.zuul;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 命令词表：保存游戏中所有合法的命令词及其对应的命令对象。
 *
 * <p>命令对象在构造时一次性注册，游戏运行时通过命令词查表获取，
 * 因此新增命令只需要在这里增加一行注册代码。</p>
 *
 * @version 1.1
 */
public class CommandWords
{
    /** 命令词到命令对象的映射。 */
    private final Map<String, Command> commands = new LinkedHashMap<>();

    /**
     * 创建命令词表并注册游戏支持的全部命令。
     */
    public CommandWords()
    {
        commands.put("go", new GoCommand());
        commands.put("help", new HelpCommand());
        commands.put("look", new LookCommand());
        commands.put("take", new TakeCommand());
        commands.put("drop", new DropCommand());
        commands.put("items", new ItemsCommand());
        commands.put("eat", new EatCommand());
        commands.put("back", new BackCommand());
        commands.put("quit", new QuitCommand());
    }

    /**
     * 根据命令词查找对应的命令对象。
     *
     * @param word 用户输入的第一个单词
     * @return 对应的命令对象；若该单词不是合法命令词则返回null
     */
    public Command get(String word)
    {
        return commands.get(word);
    }

    /**
     * 在终端打印所有合法命令词。
     */
    public void showAll()
    {
        for(String word : commands.keySet()) {
            System.out.print(word + "  ");
        }
        System.out.println();
    }
}

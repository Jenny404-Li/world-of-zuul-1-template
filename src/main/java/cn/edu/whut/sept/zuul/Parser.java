package cn.edu.whut.sept.zuul;

import java.util.Scanner;

/**
 * 解析器：从终端读取一行用户输入，并将其转换为Command命令对象。
 *
 * <p>输入行被拆分为最多两个单词：第一个单词作为命令词查表，
 * 第二个单词作为命令参数保存在命令对象中。</p>
 *
 * @version 1.0
 */
public class Parser
{
    /** 保存所有合法命令词及其命令对象。 */
    private final CommandWords commands;
    /** 用户输入来源。 */
    private final Scanner reader;

    /**
     * 创建解析器，从标准输入读取用户命令。
     */
    public Parser()
    {
        this(new Scanner(System.in));
    }

    /**
     * 创建解析器，从指定的输入源读取用户命令。
     *
     * @param reader 用户输入来源，便于在单元测试中注入模拟输入
     */
    public Parser(Scanner reader)
    {
        commands = new CommandWords();
        this.reader = reader;
    }

    /**
     * 读取并解析用户输入的一行命令。
     *
     * @return 解析出的命令对象；若输入的首个单词不是合法命令词则返回null
     */
    public Command getCommand()
    {
        String inputLine;
        String word1 = null;
        String word2 = null;

        System.out.print("> ");

        inputLine = reader.nextLine();

        Scanner tokenizer = new Scanner(inputLine);
        if(tokenizer.hasNext()) {
            word1 = tokenizer.next();
            if(tokenizer.hasNext()) {
                word2 = tokenizer.next();
            }
        }
        tokenizer.close();

        Command command = commands.get(word1);
        if(command != null) {
            command.setSecondWord(word2);
        }
        return command;
    }

    /**
     * 在终端打印所有合法命令词。
     */
    public void showCommands()
    {
        commands.showAll();
    }
}

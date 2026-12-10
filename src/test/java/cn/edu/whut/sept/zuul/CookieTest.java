package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Random;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * eat命令与魔法饼干单元测试。
 */
class CookieTest
{
    private Game game;

    @BeforeEach
    void setUp()
    {
        game = new Game(new Random(1));
    }

    /**
     * 解析并执行一条命令。
     *
     * @param input 用户输入
     */
    private void execute(String input)
    {
        Command command = new Parser(new Scanner(input)).getCommand();
        assertNotNull(command, "命令未被正确解析：" + input);
        command.execute(game);
    }

    /**
     * 把玩家移动到放置魔法饼干的办公室。
     */
    private void goToOffice()
    {
        execute("go south");
        execute("go east");
    }

    @Test
    void eatingCookieFromInventoryIncreasesWeightLimit()
    {
        goToOffice();
        execute("take cookie");
        execute("eat cookie");

        assertEquals(7.0, game.getPlayer().getMaxWeight(), 0.0001);
        assertNull(game.getPlayer().getItem("cookie"));
    }

    @Test
    void cookieCanBeEatenDirectlyFromRoom()
    {
        goToOffice();
        execute("eat cookie");

        assertEquals(7.0, game.getPlayer().getMaxWeight(), 0.0001);
        assertNull(game.getCurrentRoom().getItem("cookie"));
    }

    @Test
    void normalItemCannotBeEaten()
    {
        execute("take map");
        execute("eat map");

        assertNotNull(game.getPlayer().getItem("map"));
        assertEquals(5.0, game.getPlayer().getMaxWeight(), 0.0001);
    }

    @Test
    void eatingMissingItemKeepsWeightLimit()
    {
        execute("eat cookie");

        assertEquals(5.0, game.getPlayer().getMaxWeight(), 0.0001);
    }
}

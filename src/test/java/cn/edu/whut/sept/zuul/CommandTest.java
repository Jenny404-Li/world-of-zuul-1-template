package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 命令类单元测试，通过Game对象验证各命令对游戏状态的影响。
 */
class CommandTest
{
    private Game game;

    @BeforeEach
    void setUp()
    {
        game = new Game();
    }

    /**
     * 解析并执行一条命令。
     *
     * @param input 用户输入
     * @return 命令的execute返回值
     */
    private boolean execute(String input)
    {
        Command command = new Parser(new Scanner(input)).getCommand();
        assertNotNull(command, "命令未被正确解析：" + input);
        return command.execute(game);
    }

    @Test
    void goCommandMovesPlayerToNeighborRoom()
    {
        execute("go east");

        assertEquals("in a lecture theater", game.getCurrentRoom().getShortDescription());
    }

    @Test
    void goCommandWithoutDirectionKeepsPlayer()
    {
        String before = game.getCurrentRoom().getShortDescription();

        execute("go");

        assertEquals(before, game.getCurrentRoom().getShortDescription());
    }

    @Test
    void goCommandWithInvalidDirectionKeepsPlayer()
    {
        String before = game.getCurrentRoom().getShortDescription();

        execute("go north");

        assertEquals(before, game.getCurrentRoom().getShortDescription());
    }

    @Test
    void takeCommandMovesItemFromRoomToPlayer()
    {
        execute("take map");

        assertNotNull(game.getPlayer().getItem("map"));
        assertNull(game.getCurrentRoom().getItem("map"));
    }

    @Test
    void takeCommandRejectsItemOverWeightLimit()
    {
        execute("take map");            // 1.0 / 5.0
        execute("go east");
        execute("take programme");      // 2.0 / 5.0
        execute("go west");
        execute("go south");
        execute("take laptop");         // 5.0 / 5.0
        execute("go east");
        execute("take key");            // 超重，应当失败

        assertNull(game.getPlayer().getItem("key"));
        assertNotNull(game.getCurrentRoom().getItem("key"));
    }

    @Test
    void takeCommandWithoutItemNameDoesNothing()
    {
        execute("take");

        assertNull(game.getPlayer().getItem("map"));
        assertNotNull(game.getCurrentRoom().getItem("map"));
    }

    @Test
    void dropCommandReturnsItemToRoom()
    {
        execute("take map");
        execute("drop map");

        assertNull(game.getPlayer().getItem("map"));
        assertNotNull(game.getCurrentRoom().getItem("map"));
    }

    @Test
    void dropAllReturnsEveryItem()
    {
        execute("take map");
        execute("go east");
        execute("take programme");
        execute("drop all");

        assertEquals(0.0, game.getPlayer().getTotalWeight(), 0.0001);
        assertNotNull(game.getCurrentRoom().getItem("map"));
        assertNotNull(game.getCurrentRoom().getItem("programme"));
    }

    @Test
    void backCommandReturnsToPreviousRoom()
    {
        execute("go east");     // 进入报告厅
        execute("go west");     // 回到起点
        execute("back");        // 回退到报告厅

        assertEquals("in a lecture theater", game.getCurrentRoom().getShortDescription());
    }

    @Test
    void backCommandAtStartDoesNothing()
    {
        assertFalse(game.goBack());

        assertEquals("outside the main entrance of the university",
                game.getCurrentRoom().getShortDescription());
    }

    @Test
    void quitCommandOnlyFinishesWithoutSecondWord()
    {
        assertFalse(execute("quit now"));
        assertTrue(execute("quit"));
    }
}

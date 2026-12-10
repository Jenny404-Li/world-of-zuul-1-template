package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import java.util.Random;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * 随机传送房间单元测试。
 */
class TeleportTest
{
    private final Game game = new Game(new Random(42));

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

    @Test
    void enteringTransportRoomTeleportsPlayerElsewhere()
    {
        execute("go west");
        assertEquals("in the campus pub", game.getCurrentRoom().getShortDescription());

        execute("go north");

        assertFalse(game.getCurrentRoom() instanceof TransportRoom);
        assertNotEquals("in a teleport chamber, the air crackling with magic",
                game.getCurrentRoom().getShortDescription());
    }

    @Test
    void backAfterTeleportReturnsToRoomBeforeTransport()
    {
        execute("go west");
        execute("go north");

        execute("back");

        assertEquals("in the campus pub", game.getCurrentRoom().getShortDescription());
    }
}

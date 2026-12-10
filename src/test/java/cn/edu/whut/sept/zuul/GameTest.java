package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Game类集成测试，用脚本化的输入驱动一整局游戏。
 */
class GameTest
{
    @Test
    void gameRunsScriptedSession()
    {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        String script = "look\ntake map\ngo east\nitems\nback\nquit\n";
        try {
            System.setIn(new ByteArrayInputStream(script.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            new Game().play();
        }
        finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }

        String printed = output.toString(StandardCharsets.UTF_8);
        assertTrue(printed.contains("Welcome to the World of Zuul!"));
        assertTrue(printed.contains("You took the map"));
        assertTrue(printed.contains("in a lecture theater"));
        assertTrue(printed.contains("Total weight carried: 1.0kg / 5.0kg"));
        assertTrue(printed.contains("Thank you for playing.  Good bye."));
    }
}

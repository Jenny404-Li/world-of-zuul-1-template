package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Parser类单元测试，检查用户输入到命令对象的解析结果。
 */
class ParserTest
{
    private Command parse(String input)
    {
        Parser parser = new Parser(new Scanner(input));
        return parser.getCommand();
    }

    @Test
    void parsesGoCommandWithDirection()
    {
        Command command = parse("go east");

        assertTrue(command instanceof GoCommand);
        assertEquals("east", command.getSecondWord());
    }

    @Test
    void parsesSingleWordCommand()
    {
        Command command = parse("look");

        assertTrue(command instanceof LookCommand);
        assertFalse(command.hasSecondWord());
    }

    @Test
    void parsesItemCommands()
    {
        assertTrue(parse("take map") instanceof TakeCommand);
        assertTrue(parse("drop map") instanceof DropCommand);
        assertTrue(parse("items") instanceof ItemsCommand);
        assertTrue(parse("back") instanceof BackCommand);
    }

    @Test
    void unknownOrEmptyInputReturnsNull()
    {
        assertNull(parse("dance"));
        assertNull(parse("\n"));
        assertNull(parse("   \n"));
    }
}

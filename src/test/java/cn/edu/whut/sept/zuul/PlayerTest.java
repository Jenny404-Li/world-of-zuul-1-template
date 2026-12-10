package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Player类单元测试，重点验证背包与负重上限逻辑。
 */
class PlayerTest
{
    private Player player;

    @BeforeEach
    void setUp()
    {
        player = new Player("Tom", new Room("outside"), 5.0);
    }

    @Test
    void canCarryItemWithinLimit()
    {
        assertTrue(player.canCarry(new Item("book", "a book", 5.0)));
    }

    @Test
    void cannotCarryItemExceedingLimit()
    {
        player.takeItem(new Item("book", "a book", 4.0));

        assertFalse(player.canCarry(new Item("laptop", "a laptop", 2.0)));
    }

    @Test
    void takeAndDropItemUpdatesWeight()
    {
        Item book = new Item("book", "a book", 2.5);

        player.takeItem(book);
        assertEquals(2.5, player.getTotalWeight(), 0.0001);

        assertSame(book, player.dropItem("book"));
        assertEquals(0.0, player.getTotalWeight(), 0.0001);
        assertNull(player.getItem("book"));
    }

    @Test
    void dropAllEmptiesInventory()
    {
        player.takeItem(new Item("map", "a map", 1.0));
        player.takeItem(new Item("mug", "a mug", 2.0));

        assertEquals(2, player.dropAll().size());
        assertEquals(0.0, player.getTotalWeight(), 0.0001);
        assertTrue(player.getItemString().contains("not carrying"));
    }

    @Test
    void playerKeepsCurrentRoom()
    {
        Room lab = new Room("in a computing lab");
        player.setCurrentRoom(lab);

        assertSame(lab, player.getCurrentRoom());
        assertEquals("Tom", player.getName());
    }
}

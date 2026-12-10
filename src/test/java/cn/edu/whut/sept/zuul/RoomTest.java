package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Room类单元测试。
 */
class RoomTest
{
    @Test
    void exitCanBeSetAndFetched()
    {
        Room outside = new Room("outside");
        Room theater = new Room("in a lecture theater");

        outside.setExit("east", theater);

        assertSame(theater, outside.getExit("east"));
        assertNull(outside.getExit("west"));
    }

    @Test
    void longDescriptionContainsRoomAndExits()
    {
        Room room = new Room("in a computing lab");
        room.setExit("north", new Room("outside"));

        String description = room.getLongDescription();

        assertTrue(description.contains("in a computing lab"));
        assertTrue(description.contains("Exits:"));
        assertTrue(description.contains("north"));
    }

    @Test
    void itemsCanBeAddedAndRemoved()
    {
        Room room = new Room("room");
        Item map = new Item("map", "a campus map", 1.5);

        room.addItem(map);

        assertSame(map, room.getItem("map"));
        assertEquals(1.5, room.getTotalWeight(), 0.0001);
        assertTrue(room.getItemString().contains("map"));

        assertSame(map, room.removeItem("map"));
        assertNull(room.getItem("map"));
        assertEquals(0.0, room.getTotalWeight(), 0.0001);
    }

    @Test
    void emptyRoomReportsNoItems()
    {
        Room room = new Room("room");

        assertEquals("There are no items here.", room.getItemString());
        assertNull(room.removeItem("nothing"));
    }
}

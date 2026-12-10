package cn.edu.whut.sept.zuul;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 房间类：表示游戏地图中的一个位置。
 *
 * <p>每个房间拥有一个文字描述、一个出口表和一组物品。出口表保存方向名称到
 * 相邻房间对象的映射，房间之间通过出口互相连接构成迷宫；物品表保存房间中
 * 可供玩家拾取的物件。</p>
 *
 * @version 1.0
 */
public class Room
{
    /** 房间的文字描述。 */
    private String description;
    /** 房间的出口表：方向名称 -> 相邻房间。 */
    private Map<String, Room> exits;
    /** 房间内的物品表：物品名称 -> 物品。 */
    private Map<String, Item> items;

    /**
     * 创建一个房间。
     *
     * @param description 房间的文字描述，例如"in a lecture theater"
     */
    public Room(String description)
    {
        this.description = description;
        exits = new HashMap<>();
        items = new LinkedHashMap<>();
    }

    /**
     * 为房间增加一个出口。
     *
     * @param direction 出口方向，例如"east"
     * @param neighbor  该方向上的相邻房间
     */
    public void setExit(String direction, Room neighbor)
    {
        exits.put(direction, neighbor);
    }

    /**
     * 获取房间的简短描述。
     *
     * @return 房间描述文字
     */
    public String getShortDescription()
    {
        return description;
    }

    /**
     * 获取房间的完整描述，包含房间描述和所有出口方向。
     *
     * @return 完整描述文本
     */
    public String getLongDescription()
    {
        return "You are " + description + ".\n" + getExitString();
    }

    /**
     * 拼接并返回当前房间所有出口的提示文本。
     *
     * @return 形如"Exits: east south west"的字符串
     */
    private String getExitString()
    {
        StringBuilder returnString = new StringBuilder("Exits:");
        for(String exit : exits.keySet()) {
            returnString.append(" ").append(exit);
        }
        return returnString.toString();
    }

    /**
     * 获取指定方向上的相邻房间。
     *
     * @param direction 出口方向
     * @return 相邻房间；若该方向没有出口则返回null
     */
    public Room getExit(String direction)
    {
        return exits.get(direction);
    }

    /**
     * 向房间中放置一件物品。
     *
     * @param item 要放置的物品
     */
    public void addItem(Item item)
    {
        items.put(item.getName(), item);
    }

    /**
     * 按名称获取房间中的物品。
     *
     * @param name 物品名称
     * @return 对应物品；若房间中没有该物品则返回null
     */
    public Item getItem(String name)
    {
        return items.get(name);
    }

    /**
     * 从房间中移除指定物品。
     *
     * @param name 物品名称
     * @return 被移除的物品；若房间中没有该物品则返回null
     */
    public Item removeItem(String name)
    {
        return items.remove(name);
    }

    /**
     * 获取房间中所有物品的总重量。
     *
     * @return 总重量
     */
    public double getTotalWeight()
    {
        double total = 0;
        for(Item item : items.values()) {
            total += item.getWeight();
        }
        return total;
    }

    /**
     * 生成用于向用户展示的房间物品信息。
     *
     * @return 房间内所有物品的描述文本
     */
    public String getItemString()
    {
        if(items.isEmpty()) {
            return "There are no items here.";
        }

        StringBuilder returnString = new StringBuilder("Items here:");
        for(Item item : items.values()) {
            returnString.append("\n  ").append(item.describe());
        }
        return returnString.toString();
    }
}

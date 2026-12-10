package cn.edu.whut.sept.zuul;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 玩家类：保存玩家的基本信息、当前位置和随身携带的物品。
 *
 * <p>玩家可以携带任意数量的物品，但所有物品的总重量不能超过负重上限。
 * 拾取新物品前应先通过{@link #canCarry(Item)}判断是否会超重。</p>
 *
 * @version 1.0
 */
public class Player
{
    /** 玩家姓名。 */
    private final String name;
    /** 玩家当前所在房间。 */
    private Room currentRoom;
    /** 玩家随身携带的物品，按物品名称索引。 */
    private final Map<String, Item> items;
    /** 玩家可携带物品的总重量上限。 */
    private double maxWeight;

    /**
     * 创建一个玩家。
     *
     * @param name        玩家姓名
     * @param currentRoom 玩家初始所在房间
     * @param maxWeight   负重上限，单位为千克
     */
    public Player(String name, Room currentRoom, double maxWeight)
    {
        this.name = name;
        this.currentRoom = currentRoom;
        this.maxWeight = maxWeight;
        this.items = new LinkedHashMap<>();
    }

    /**
     * 获取玩家姓名。
     *
     * @return 玩家姓名
     */
    public String getName()
    {
        return name;
    }

    /**
     * 获取玩家当前所在房间。
     *
     * @return 当前房间
     */
    public Room getCurrentRoom()
    {
        return currentRoom;
    }

    /**
     * 设置玩家当前所在房间。
     *
     * @param room 玩家要进入的房间
     */
    public void setCurrentRoom(Room room)
    {
        this.currentRoom = room;
    }

    /**
     * 获取玩家负重上限。
     *
     * @return 负重上限
     */
    public double getMaxWeight()
    {
        return maxWeight;
    }

    /**
     * 提升玩家的负重上限，用于魔法饼干等特殊物品的效果。
     *
     * @param delta 负重上限增量
     */
    public void increaseMaxWeight(double delta)
    {
        maxWeight += delta;
    }

    /**
     * 判断玩家是否还能携带指定物品。
     *
     * @param item 待拾取的物品
     * @return 携带后总重量不超过上限时返回true，否则返回false
     */
    public boolean canCarry(Item item)
    {
        return getTotalWeight() + item.getWeight() <= maxWeight;
    }

    /**
     * 把物品放入玩家背包。
     *
     * @param item 要携带的物品
     */
    public void takeItem(Item item)
    {
        items.put(item.getName(), item);
    }

    /**
     * 从背包中取出指定物品。
     *
     * @param name 物品名称
     * @return 被取出的物品；若背包中没有该物品则返回null
     */
    public Item dropItem(String name)
    {
        return items.remove(name);
    }

    /**
     * 取出背包中的全部物品。
     *
     * @return 背包中原有的全部物品
     */
    public List<Item> dropAll()
    {
        List<Item> allItems = new ArrayList<>(items.values());
        items.clear();
        return allItems;
    }

    /**
     * 按名称获取背包中的物品。
     *
     * @param name 物品名称
     * @return 对应物品；若背包中没有则返回null
     */
    public Item getItem(String name)
    {
        return items.get(name);
    }

    /**
     * 获取玩家背包中所有物品的总重量。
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
     * 生成用于向用户展示的背包物品信息。
     *
     * @return 背包中所有物品的描述文本
     */
    public String getItemString()
    {
        if(items.isEmpty()) {
            return "You are not carrying anything.";
        }

        StringBuilder returnString = new StringBuilder("You are carrying:");
        for(Item item : items.values()) {
            returnString.append("\n  ").append(item.describe());
        }
        return returnString.toString();
    }
}

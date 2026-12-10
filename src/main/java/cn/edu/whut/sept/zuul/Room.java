package cn.edu.whut.sept.zuul;

import java.util.HashMap;
import java.util.Map;

/**
 * 房间类：表示游戏地图中的一个位置。
 *
 * <p>每个房间拥有一个文字描述和一个出口表，出口表保存方向名称到
 * 相邻房间对象的映射。房间之间通过出口互相连接，从而构成迷宫。</p>
 *
 * @version 1.0
 */
public class Room
{
    /** 房间的文字描述。 */
    private String description;
    /** 房间的出口表：方向名称 -> 相邻房间。 */
    private Map<String, Room> exits;

    /**
     * 创建一个房间。
     *
     * @param description 房间的文字描述，例如"in a lecture theater"
     */
    public Room(String description)
    {
        this.description = description;
        exits = new HashMap<>();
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
}

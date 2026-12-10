package cn.edu.whut.sept.zuul;

/**
 * 传送房间：玩家进入该房间后会被随机传送到地图中的另一个房间。
 *
 * <p>该类本身不包含传送逻辑，只作为房间类型标记；传送行为由
 * {@link Game#setCurrentRoom(Room)} 在玩家进入时触发。</p>
 *
 * @version 1.0
 */
public class TransportRoom extends Room
{
    /**
     * 创建一个传送房间。
     *
     * @param description 房间描述
     */
    public TransportRoom(String description)
    {
        super(description);
    }
}

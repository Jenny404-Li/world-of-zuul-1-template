package cn.edu.whut.sept.zuul;

/**
 * 物品类：表示游戏中可以被拾取、携带和丢弃的物件。
 *
 * <p>每个物品拥有名称、描述和重量三个属性。名称用于命令中的参数匹配
 * （例如"take map"），重量用于计算玩家背包的总重量。</p>
 *
 * @version 1.0
 */
public class Item
{
    /** 物品名称，作为命令参数使用的唯一标识。 */
    private final String name;
    /** 物品的文字描述。 */
    private final String description;
    /** 物品的重量，单位为千克。 */
    private final double weight;

    /**
     * 创建一个物品。
     *
     * @param name        物品名称
     * @param description 物品描述
     * @param weight      物品重量，必须为非负数
     */
    public Item(String name, String description, double weight)
    {
        this.name = name;
        this.description = description;
        this.weight = weight;
    }

    /**
     * 获取物品名称。
     *
     * @return 物品名称
     */
    public String getName()
    {
        return name;
    }

    /**
     * 获取物品描述。
     *
     * @return 物品描述
     */
    public String getDescription()
    {
        return description;
    }

    /**
     * 获取物品重量。
     *
     * @return 物品重量
     */
    public double getWeight()
    {
        return weight;
    }

    /**
     * 生成用于向用户展示的物品信息。
     *
     * @return 形如"map (1.0kg) - a campus map"的字符串
     */
    public String describe()
    {
        return name + " (" + weight + "kg) - " + description;
    }
}

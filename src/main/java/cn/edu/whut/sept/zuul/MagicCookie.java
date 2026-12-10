package cn.edu.whut.sept.zuul;

/**
 * 魔法饼干：吃掉后可以提升玩家负重上限的特殊物品。
 *
 * @version 1.0
 */
public class MagicCookie extends Item
{
    /** 吃掉后增加的负重上限。 */
    private final double bonusWeight;

    /**
     * 创建一个魔法饼干。
     *
     * @param name        物品名称
     * @param description 物品描述
     * @param weight      物品重量
     * @param bonusWeight 吃掉后提升的负重上限
     */
    public MagicCookie(String name, String description, double weight, double bonusWeight)
    {
        super(name, description, weight);
        this.bonusWeight = bonusWeight;
    }

    /**
     * 获取吃掉该饼干后提升的负重上限。
     *
     * @return 负重上限增量
     */
    public double getBonusWeight()
    {
        return bonusWeight;
    }
}

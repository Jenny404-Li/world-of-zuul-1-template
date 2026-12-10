package cn.edu.whut.sept.zuul;

/**
 * "eat"命令：吃掉玩家身上或当前房间中的魔法饼干，提升负重上限。
 *
 * <p>只有{@link MagicCookie}类型的物品可以被吃掉，普通物品会给出提示。
 * 饼干可以来自玩家背包，也可以直接从当前房间吃掉。</p>
 *
 * @version 1.0
 */
public class EatCommand extends Command
{
    /**
     * 执行进食操作。
     *
     * @param game 当前游戏对象
     * @return 始终返回false，进食指令不会结束游戏
     */
    @Override
    public boolean execute(Game game)
    {
        if(!hasSecondWord()) {
            System.out.println("Eat what?");
            return false;
        }

        String itemName = getSecondWord();
        Player player = game.getPlayer();
        Room currentRoom = game.getCurrentRoom();

        Item item = player.getItem(itemName);
        boolean fromInventory = (item != null);
        if(item == null) {
            item = currentRoom.getItem(itemName);
        }

        if(item == null) {
            System.out.println("There is no " + itemName + " here.");
            return false;
        }

        if(!(item instanceof MagicCookie)) {
            System.out.println("You cannot eat the " + itemName + ".");
            return false;
        }

        if(fromInventory) {
            player.dropItem(itemName);
        }
        else {
            currentRoom.removeItem(itemName);
        }

        MagicCookie cookie = (MagicCookie) item;
        player.increaseMaxWeight(cookie.getBonusWeight());
        System.out.println("You eat the " + itemName
                + ". Your weight limit is now " + player.getMaxWeight() + "kg.");
        return false;
    }
}

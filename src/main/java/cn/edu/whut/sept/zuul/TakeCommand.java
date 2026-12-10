package cn.edu.whut.sept.zuul;

/**
 * "take"命令：拾取当前房间中的指定物品放入玩家背包。
 *
 * <p>命令格式为"take 物品名"。如果房间中没有该物品，或者拾取后
 * 背包总重量会超过玩家负重上限，则输出提示信息并且不改变游戏状态。</p>
 *
 * @version 1.0
 */
public class TakeCommand extends Command
{
    /**
     * 执行拾取操作。
     *
     * @param game 当前游戏对象
     * @return 始终返回false，拾取指令不会结束游戏
     */
    @Override
    public boolean execute(Game game)
    {
        if(!hasSecondWord()) {
            System.out.println("Take what?");
            return false;
        }

        String itemName = getSecondWord();
        Room currentRoom = game.getCurrentRoom();
        Item item = currentRoom.getItem(itemName);

        if(item == null) {
            System.out.println("There is no " + itemName + " here.");
            return false;
        }

        Player player = game.getPlayer();
        if(!player.canCarry(item)) {
            System.out.println("You cannot carry the " + itemName
                    + ": it would exceed your weight limit of " + player.getMaxWeight() + "kg.");
            return false;
        }

        currentRoom.removeItem(itemName);
        player.takeItem(item);
        System.out.println("You took the " + itemName + " (" + item.getWeight() + "kg).");
        return false;
    }
}

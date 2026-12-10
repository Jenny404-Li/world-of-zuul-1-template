package cn.edu.whut.sept.zuul;

import java.util.List;

/**
 * "drop"命令：把玩家背包中的物品放到当前房间中。
 *
 * <p>命令格式为"drop 物品名"，其中物品名为"all"时会丢弃背包中的全部物品。</p>
 *
 * @version 1.0
 */
public class DropCommand extends Command
{
    /**
     * 执行丢弃操作。
     *
     * @param game 当前游戏对象
     * @return 始终返回false，丢弃指令不会结束游戏
     */
    @Override
    public boolean execute(Game game)
    {
        if(!hasSecondWord()) {
            System.out.println("Drop what?");
            return false;
        }

        Player player = game.getPlayer();
        Room currentRoom = game.getCurrentRoom();
        String itemName = getSecondWord();

        if("all".equals(itemName)) {
            List<Item> droppedItems = player.dropAll();
            for(Item item : droppedItems) {
                currentRoom.addItem(item);
            }
            System.out.println("You dropped everything you were carrying.");
            return false;
        }

        Item item = player.dropItem(itemName);
        if(item == null) {
            System.out.println("You are not carrying the " + itemName + ".");
            return false;
        }

        currentRoom.addItem(item);
        System.out.println("You dropped the " + itemName + " (" + item.getWeight() + "kg).");
        return false;
    }
}

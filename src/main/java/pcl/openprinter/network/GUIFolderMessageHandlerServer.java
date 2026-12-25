package pcl.openprinter.network;

import net.minecraft.entity.player.EntityPlayerMP;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import pcl.openprinter.items.FolderContainer;
import pcl.openprinter.items.FolderInventory;

public class GUIFolderMessageHandlerServer implements IMessageHandler<MessageGUIFolder, IMessage> {

    @Override
    public IMessage onMessage(MessageGUIFolder message, MessageContext ctx) {
        EntityPlayerMP player = ctx.getServerHandler().playerEntity;
        if (player.openContainer instanceof FolderContainer
                && message.folderName.length() <= FolderInventory.MAX_NAME_LENGTH) {
            ((FolderContainer) player.openContainer).inventory.setInventoryName(message.folderName);
        }
        return null;
    }
}

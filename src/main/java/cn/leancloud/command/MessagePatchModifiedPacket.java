package cn.leancloud.command;

import cn.leancloud.Messages;
import cn.leancloud.im.v2.LCIMClient;

/* loaded from: classes.dex */
public class MessagePatchModifiedPacket extends PeerBasedCommandPacket {
    private long lastPatchTime;

    public MessagePatchModifiedPacket() {
        setCmd("patch");
    }

    public static MessagePatchModifiedPacket getPatchMessagePacket(String str, long j) {
        MessagePatchModifiedPacket messagePatchModifiedPacket = new MessagePatchModifiedPacket();
        if (LCIMClient.getClientsCount() > 1) {
            messagePatchModifiedPacket.setPeerId(str);
        }
        messagePatchModifiedPacket.lastPatchTime = j;
        return messagePatchModifiedPacket;
    }

    @Override // cn.leancloud.command.PeerBasedCommandPacket, cn.leancloud.command.CommandPacket
    public Messages.GenericCommand.Builder getGenericCommandBuilder() {
        Messages.GenericCommand.Builder genericCommandBuilder = super.getGenericCommandBuilder();
        genericCommandBuilder.setOp(Messages.OpType.modified);
        genericCommandBuilder.setPatchMessage(getPatchCommand());
        return genericCommandBuilder;
    }

    public Messages.PatchCommand getPatchCommand() {
        Messages.PatchCommand.Builder builderNewBuilder = Messages.PatchCommand.newBuilder();
        builderNewBuilder.setLastPatchTime(this.lastPatchTime);
        return builderNewBuilder.build();
    }
}

package cn.leancloud.command;

import cn.leancloud.Messages;

/* loaded from: classes.dex */
public class PeerBasedCommandPacket extends CommandPacket {
    private String peerId;

    @Override // cn.leancloud.command.CommandPacket
    public Messages.GenericCommand.Builder getGenericCommandBuilder() {
        Messages.GenericCommand.Builder genericCommandBuilder = super.getGenericCommandBuilder();
        if (getPeerId() != null) {
            genericCommandBuilder.setPeerId(getPeerId());
        }
        return genericCommandBuilder;
    }

    public String getPeerId() {
        return this.peerId;
    }

    public void setPeerId(String str) {
        this.peerId = str;
    }
}

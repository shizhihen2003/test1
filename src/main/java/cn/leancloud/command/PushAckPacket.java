package cn.leancloud.command;

import cn.leancloud.Messages;
import java.util.List;

/* loaded from: classes.dex */
public class PushAckPacket extends CommandPacket {
    List<String> ids;

    public PushAckPacket() {
        setCmd("ack");
    }

    public Messages.AckCommand getAckCommand() {
        Messages.AckCommand.Builder builderNewBuilder = Messages.AckCommand.newBuilder();
        builderNewBuilder.addAllIds(this.ids);
        return builderNewBuilder.build();
    }

    @Override // cn.leancloud.command.CommandPacket
    public Messages.GenericCommand.Builder getGenericCommandBuilder() {
        Messages.GenericCommand.Builder genericCommandBuilder = super.getGenericCommandBuilder();
        genericCommandBuilder.setAckMessage(getAckCommand());
        return genericCommandBuilder;
    }

    public void setMessageIds(List<String> list) {
        this.ids = list;
    }
}

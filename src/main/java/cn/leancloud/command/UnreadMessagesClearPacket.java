package cn.leancloud.command;

import cn.leancloud.Messages;
import cn.leancloud.im.v2.LCIMClient;
import cn.leancloud.utils.StringUtil;

/* loaded from: classes.dex */
public class UnreadMessagesClearPacket extends PeerBasedCommandPacket {
    String conversationId;
    String messageId;
    long messageTS;

    public UnreadMessagesClearPacket() {
        setCmd("read");
    }

    public static UnreadMessagesClearPacket getUnreadClearPacket(String str, String str2, String str3, long j, int i) {
        UnreadMessagesClearPacket unreadMessagesClearPacket = new UnreadMessagesClearPacket();
        if (LCIMClient.getClientsCount() > 1) {
            unreadMessagesClearPacket.setPeerId(str);
        }
        unreadMessagesClearPacket.setConversationId(str2);
        unreadMessagesClearPacket.setRequestId(i);
        unreadMessagesClearPacket.setMessageId(str3);
        unreadMessagesClearPacket.setMessageTS(j);
        return unreadMessagesClearPacket;
    }

    public String getConversationId() {
        return this.conversationId;
    }

    @Override // cn.leancloud.command.PeerBasedCommandPacket, cn.leancloud.command.CommandPacket
    public Messages.GenericCommand.Builder getGenericCommandBuilder() {
        Messages.GenericCommand.Builder genericCommandBuilder = super.getGenericCommandBuilder();
        genericCommandBuilder.setReadMessage(getReadCommand());
        return genericCommandBuilder;
    }

    public Messages.ReadCommand getReadCommand() {
        Messages.ReadCommand.Builder builderNewBuilder = Messages.ReadCommand.newBuilder();
        Messages.ReadTuple.Builder builderAddConvsBuilder = builderNewBuilder.addConvsBuilder();
        if (!StringUtil.isEmpty(this.messageId)) {
            builderAddConvsBuilder.setMid(this.messageId);
        }
        long j = this.messageTS;
        if (j > 0) {
            builderAddConvsBuilder.setTimestamp(j);
        }
        builderAddConvsBuilder.setCid(this.conversationId);
        return builderNewBuilder.build();
    }

    public void setConversationId(String str) {
        this.conversationId = str;
    }

    public void setMessageId(String str) {
        this.messageId = str;
    }

    public void setMessageTS(long j) {
        this.messageTS = j;
    }
}

package cn.leancloud.command;

import cn.leancloud.Messages;
import cn.leancloud.utils.StringUtil;

/* loaded from: classes.dex */
public class ConversationAckPacket extends PeerBasedCommandPacket {
    String conversationId;
    Long largestTimeStamp;
    String messageId;

    public ConversationAckPacket() {
        super.setCmd("ack");
    }

    public static ConversationAckPacket getConversationAckPacket(String str, String str2, String str3) {
        ConversationAckPacket conversationAckPacket = new ConversationAckPacket();
        conversationAckPacket.setPeerId(str);
        conversationAckPacket.setConversationId(str2);
        conversationAckPacket.setMessageId(str3);
        return conversationAckPacket;
    }

    public Messages.AckCommand getAckCommand() {
        Messages.AckCommand.Builder builderNewBuilder = Messages.AckCommand.newBuilder();
        if (!StringUtil.isEmpty(this.messageId)) {
            builderNewBuilder.setMid(this.messageId);
        }
        Long l = this.largestTimeStamp;
        if (l != null) {
            builderNewBuilder.setTots(l.longValue());
        }
        if (!StringUtil.isEmpty(this.conversationId)) {
            builderNewBuilder.setCid(this.conversationId);
        }
        return builderNewBuilder.build();
    }

    public String getConversationId() {
        return this.conversationId;
    }

    @Override // cn.leancloud.command.PeerBasedCommandPacket, cn.leancloud.command.CommandPacket
    public Messages.GenericCommand.Builder getGenericCommandBuilder() {
        Messages.GenericCommand.Builder genericCommandBuilder = super.getGenericCommandBuilder();
        genericCommandBuilder.setAckMessage(getAckCommand());
        return genericCommandBuilder;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public void setConversationId(String str) {
        this.conversationId = str;
    }

    public void setMessageId(String str) {
        this.messageId = str;
    }

    public void setTimestamp(long j) {
        this.largestTimeStamp = Long.valueOf(j);
    }

    public static ConversationAckPacket getConversationAckPacket(String str, String str2, Long l) {
        ConversationAckPacket conversationAckPacket = new ConversationAckPacket();
        conversationAckPacket.setPeerId(str);
        conversationAckPacket.setConversationId(str2);
        conversationAckPacket.setTimestamp(l.longValue());
        return conversationAckPacket;
    }
}

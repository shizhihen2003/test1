package cn.leancloud.command;

import cn.leancloud.Messages;
import cn.leancloud.im.v2.LCIMClient;
import cn.leancloud.utils.StringUtil;

/* loaded from: classes.dex */
public class ConversationMessageQueryPacket extends PeerBasedCommandPacket {
    String conversationId;
    int direct;
    int limit;
    String msgId;
    int msgType;
    int requestId;
    boolean sclosed;
    boolean tclosed;
    long timestamp;
    String toMsgId;
    long toTimestamp;

    public ConversationMessageQueryPacket() {
        setCmd("logs");
    }

    public static ConversationMessageQueryPacket getConversationMessageQueryPacket(String str, String str2, String str3, long j, boolean z, String str4, long j2, boolean z2, int i, int i2, int i3, int i4) {
        ConversationMessageQueryPacket conversationMessageQueryPacket = new ConversationMessageQueryPacket();
        if (LCIMClient.getClientsCount() > 1) {
            conversationMessageQueryPacket.setPeerId(str);
        }
        conversationMessageQueryPacket.setConversationId(str2);
        conversationMessageQueryPacket.setMsgId(str3);
        conversationMessageQueryPacket.setLimit(i2);
        conversationMessageQueryPacket.setDirect(i);
        conversationMessageQueryPacket.setTimestamp(j);
        conversationMessageQueryPacket.setSclosed(z);
        conversationMessageQueryPacket.setRequestId(i4);
        conversationMessageQueryPacket.setToMsgId(str4);
        conversationMessageQueryPacket.setToTimestamp(j2);
        conversationMessageQueryPacket.setTclosed(z2);
        conversationMessageQueryPacket.setMsgType(i3);
        return conversationMessageQueryPacket;
    }

    public String getConversationId() {
        return this.conversationId;
    }

    public int getDirect() {
        return this.direct;
    }

    @Override // cn.leancloud.command.PeerBasedCommandPacket, cn.leancloud.command.CommandPacket
    public Messages.GenericCommand.Builder getGenericCommandBuilder() {
        Messages.GenericCommand.Builder genericCommandBuilder = super.getGenericCommandBuilder();
        genericCommandBuilder.setLogsMessage(getLogsCommand());
        genericCommandBuilder.setI(this.requestId);
        return genericCommandBuilder;
    }

    public int getLimit() {
        return this.limit;
    }

    public Messages.LogsCommand getLogsCommand() {
        Messages.LogsCommand.Builder builderNewBuilder = Messages.LogsCommand.newBuilder();
        builderNewBuilder.setCid(this.conversationId);
        builderNewBuilder.setLimit(this.limit);
        if (!StringUtil.isEmpty(this.msgId)) {
            builderNewBuilder.setMid(this.msgId);
        }
        long j = this.timestamp;
        if (j > 0) {
            builderNewBuilder.setT(j);
        }
        builderNewBuilder.setTIncluded(this.sclosed);
        if (!StringUtil.isEmpty(this.toMsgId)) {
            builderNewBuilder.setTmid(this.toMsgId);
        }
        long j2 = this.toTimestamp;
        if (j2 > 0) {
            builderNewBuilder.setTt(j2);
        }
        builderNewBuilder.setTtIncluded(this.tclosed);
        if (this.direct == 0) {
            builderNewBuilder.setDirection(Messages.LogsCommand.QueryDirection.OLD);
        } else {
            builderNewBuilder.setDirection(Messages.LogsCommand.QueryDirection.NEW);
        }
        int i = this.msgType;
        if (i != 0) {
            builderNewBuilder.setLctype(i);
        }
        return builderNewBuilder.build();
    }

    public String getMsgId() {
        return this.msgId;
    }

    public int getMsgType() {
        return this.msgType;
    }

    @Override // cn.leancloud.command.CommandPacket
    public int getRequestId() {
        return this.requestId;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public String getToMsgId() {
        return this.toMsgId;
    }

    public long getToTimestamp() {
        return this.toTimestamp;
    }

    public boolean isSclosed() {
        return this.sclosed;
    }

    public boolean isTclosed() {
        return this.tclosed;
    }

    public void setConversationId(String str) {
        this.conversationId = str;
    }

    public void setDirect(int i) {
        this.direct = i;
    }

    public void setLimit(int i) {
        this.limit = i;
    }

    public void setMsgId(String str) {
        this.msgId = str;
    }

    public void setMsgType(int i) {
        this.msgType = i;
    }

    @Override // cn.leancloud.command.CommandPacket
    public void setRequestId(int i) {
        this.requestId = i;
    }

    public void setSclosed(boolean z) {
        this.sclosed = z;
    }

    public void setTclosed(boolean z) {
        this.tclosed = z;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public void setToMsgId(String str) {
        this.toMsgId = str;
    }

    public void setToTimestamp(long j) {
        this.toTimestamp = j;
    }
}

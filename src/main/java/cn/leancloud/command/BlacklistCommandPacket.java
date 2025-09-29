package cn.leancloud.command;

import cn.leancloud.Messages;
import cn.leancloud.im.Signature;
import cn.leancloud.im.v2.LCIMClient;
import cn.leancloud.utils.StringUtil;
import java.util.List;

/* loaded from: classes.dex */
public class BlacklistCommandPacket extends PeerBasedCommandPacket {
    public static final String BLACKLIST_CMD = "blacklist";
    private List<String> clientIds;
    private String conversationId;
    private String nonce;
    private String op;
    private String signature;
    private long timestamp;
    private int offset = 0;
    private int limit = 0;

    public static class BlacklistCommandOp {
        public static final String BLOCK = "block";
        public static final String BLOCKED = "blocked";
        public static final String MEMBER_BLOCKED = "members_blocked";
        public static final String MEMBER_UNBLOCKED = "members_unblocked";
        public static final String QUERY = "query";
        public static final String QUERY_RESULT = "query_result";
        public static final String UNBLOCK = "unblock";
        public static final String UNBLOCKED = "unblocked";
    }

    public BlacklistCommandPacket() {
        setCmd(BLACKLIST_CMD);
    }

    public static BlacklistCommandPacket genBlacklistCommandPacket(String str, String str2, String str3, List<String> list, Signature signature, int i) {
        BlacklistCommandPacket blacklistCommandPacket = new BlacklistCommandPacket();
        if (LCIMClient.getClientsCount() > 1) {
            blacklistCommandPacket.setPeerId(str);
        }
        blacklistCommandPacket.setConversationId(str2);
        blacklistCommandPacket.setOp(str3);
        blacklistCommandPacket.setClientIds(list);
        blacklistCommandPacket.setRequestId(i);
        if (signature != null) {
            blacklistCommandPacket.setSignature(signature.getSignature());
            blacklistCommandPacket.setNonce(signature.getNonce());
            blacklistCommandPacket.setTimestamp(signature.getTimestamp());
        }
        return blacklistCommandPacket;
    }

    public Messages.BlacklistCommand getBlacklistCommand() {
        Messages.BlacklistCommand.Builder builderNewBuilder = Messages.BlacklistCommand.newBuilder();
        builderNewBuilder.setSrcCid(getConversationId());
        List<String> list = this.clientIds;
        if (list != null && list.size() > 0) {
            builderNewBuilder.addAllToPids(this.clientIds);
        }
        int i = this.offset;
        if (i > 0) {
            builderNewBuilder.setNext(Integer.toString(i));
        }
        int i2 = this.limit;
        if (i2 > 0) {
            builderNewBuilder.setLimit(i2);
        }
        if (!StringUtil.isEmpty(this.signature)) {
            builderNewBuilder.setS(getSignature());
            builderNewBuilder.setT(getTimestamp());
            builderNewBuilder.setN(getNonce());
        }
        return builderNewBuilder.build();
    }

    public List<String> getClientIds() {
        return this.clientIds;
    }

    public String getConversationId() {
        return this.conversationId;
    }

    @Override // cn.leancloud.command.PeerBasedCommandPacket, cn.leancloud.command.CommandPacket
    public Messages.GenericCommand.Builder getGenericCommandBuilder() {
        Messages.GenericCommand.Builder genericCommandBuilder = super.getGenericCommandBuilder();
        genericCommandBuilder.setOp(Messages.OpType.valueOf(this.op));
        genericCommandBuilder.setBlacklistMessage(getBlacklistCommand());
        return genericCommandBuilder;
    }

    public int getLimit() {
        return this.limit;
    }

    public String getNonce() {
        return this.nonce;
    }

    public int getOffset() {
        return this.offset;
    }

    public String getOp() {
        return this.op;
    }

    public String getSignature() {
        return this.signature;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setClientIds(List<String> list) {
        this.clientIds = list;
    }

    public void setConversationId(String str) {
        this.conversationId = str;
    }

    public void setLimit(int i) {
        this.limit = i;
    }

    public void setNonce(String str) {
        this.nonce = str;
    }

    public void setOffset(int i) {
        this.offset = i;
    }

    public void setOp(String str) {
        this.op = str;
    }

    public void setSignature(String str) {
        this.signature = str;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public static BlacklistCommandPacket genBlacklistCommandPacket(String str, String str2, String str3, int i, int i2, int i3) {
        BlacklistCommandPacket blacklistCommandPacket = new BlacklistCommandPacket();
        if (LCIMClient.getClientsCount() > 1) {
            blacklistCommandPacket.setPeerId(str);
        }
        blacklistCommandPacket.setConversationId(str2);
        blacklistCommandPacket.setOp(str3);
        blacklistCommandPacket.setOffset(i);
        blacklistCommandPacket.setLimit(i2);
        blacklistCommandPacket.setRequestId(i3);
        return blacklistCommandPacket;
    }
}

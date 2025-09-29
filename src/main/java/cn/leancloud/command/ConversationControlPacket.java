package cn.leancloud.command;

import cn.leancloud.Messages;
import cn.leancloud.im.Signature;
import cn.leancloud.im.v2.conversation.LCIMConversationMemberInfo;
import cn.leancloud.json.JSON;
import cn.leancloud.utils.StringUtil;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class ConversationControlPacket extends PeerBasedCommandPacket {
    public static final String CONVERSATION_CMD = "conv";
    private Map<String, Object> attributes;
    private String conversationId;
    private boolean isTransient;
    private boolean isUnique;
    private List<String> members;
    private String nonce;
    private String op;
    private String signature;
    private long timestamp;
    private boolean isTemporary = false;
    private int tempTTL = 0;
    private Map<String, Object> memberInfo = null;
    private int queryOffset = 0;
    private int queryLimit = 0;

    public static class ConversationControlOp {
        public static final String ADD = "add";
        public static final String ADDED = "added";
        public static final String ADD_SHUTUP = "add_shutup";
        public static final String BLOCKED = "blocked";
        public static final String COUNT = "count";
        public static final String JOINED = "joined";
        public static final String LEFT = "left";
        public static final String MAX_READ = "max_read";
        public static final String MEMBER_BLOCKED_NOTIFY = "members_blocked";
        public static final String MEMBER_COUNT_QUERY_RESULT = "result";
        public static final String MEMBER_INFO_CHANGED = "member_info_changed";
        public static final String MEMBER_JOINED = "members_joined";
        public static final String MEMBER_LEFTED = "members_left";
        public static final String MEMBER_SHUTPED = "members_shutuped";
        public static final String MEMBER_UNBLOCKED_NOTIFY = "members_unblocked";
        public static final String MEMBER_UNSHUTUPED = "members_unshutuped";
        public static final String MEMBER_UPDATE = "member_info_update";
        public static final String MEMBER_UPDATED = "member_info_updated";
        public static final String MUTE = "mute";
        public static final String QUERY = "query";
        public static final String QUERY_RESULT = "results";
        public static final String QUERY_SHUTUP = "query_shutup";
        public static final String QUERY_SHUTUP_RESULT = "shutup_result";
        public static final String REMOVE = "remove";
        public static final String REMOVED = "removed";
        public static final String REMOVE_SHUTUP = "remove_shutup";
        public static final String SHUTUPED = "shutuped";
        public static final String SHUTUP_ADDED = "shutup_added";
        public static final String SHUTUP_REMOVED = "shutup_removed";
        public static final String START = "start";
        public static final String STARTED = "started";
        public static final String UNBLOCKED = "unblocked";
        public static final String UNMUTE = "unmute";
        public static final String UNSHUTUPED = "unshutuped";
        public static final String UPDATE = "update";
        public static final String UPDATED = "updated";
    }

    public ConversationControlPacket() {
        setCmd(CONVERSATION_CMD);
    }

    public static ConversationControlPacket genConversationCommand(String str, String str2, List<String> list, String str3, Map<String, Object> map, Signature signature, boolean z, boolean z2, boolean z3, int i, boolean z4, int i2) {
        ConversationControlPacket conversationControlPacket = new ConversationControlPacket();
        conversationControlPacket.setPeerId(str);
        conversationControlPacket.setConversationId(str2);
        conversationControlPacket.setRequestId(i2);
        conversationControlPacket.setTransient(z);
        conversationControlPacket.setUnique(z2);
        conversationControlPacket.setTemporary(z3);
        if (z3) {
            conversationControlPacket.setTempTTL(i);
        }
        if (list != null && list.size() > 0) {
            conversationControlPacket.setMembers(list);
        }
        conversationControlPacket.setOp(str3);
        if (signature != null && (str3.equals("add") || str3.equals("remove") || str3.equals("start"))) {
            conversationControlPacket.setSignature(signature.getSignature());
            conversationControlPacket.setNonce(signature.getNonce());
            conversationControlPacket.setTimestamp(signature.getTimestamp());
        }
        conversationControlPacket.setRequestId(i2);
        conversationControlPacket.setAttributes(map);
        return conversationControlPacket;
    }

    public static ConversationControlPacket genConversationMemberCommand(String str, String str2, String str3, Map<String, Object> map, Signature signature, int i) {
        ConversationControlPacket conversationControlPacketGenConversationCommand = genConversationCommand(str, str2, null, str3, null, signature, false, false, false, 0, false, i);
        conversationControlPacketGenConversationCommand.setMemberInfo(map);
        return conversationControlPacketGenConversationCommand;
    }

    private Messages.ConvCommand getConvCommand() {
        Messages.ConvCommand.Builder builderNewBuilder = Messages.ConvCommand.newBuilder();
        Map<String, Object> map = this.attributes;
        if (map != null && !map.isEmpty()) {
            Messages.JsonObjectMessage.Builder builderNewBuilder2 = Messages.JsonObjectMessage.newBuilder();
            builderNewBuilder2.setData(JSON.toJSONString(this.attributes));
            builderNewBuilder.setAttr(builderNewBuilder2);
        }
        List<String> list = this.members;
        if (list != null && list.size() > 0) {
            builderNewBuilder.addAllM(this.members);
        }
        if (getSignature() != null) {
            builderNewBuilder.setS(getSignature());
            builderNewBuilder.setT(getTimestamp());
            builderNewBuilder.setN(getNonce());
        }
        if (!StringUtil.isEmpty(this.conversationId)) {
            builderNewBuilder.setCid(this.conversationId);
        }
        boolean z = this.isTransient;
        if (z) {
            builderNewBuilder.setTransient(z);
        }
        boolean z2 = this.isUnique;
        if (z2) {
            builderNewBuilder.setUnique(z2);
        }
        boolean z3 = this.isTemporary;
        if (z3) {
            builderNewBuilder.setTempConv(z3);
            builderNewBuilder.setTempConvTTL(this.tempTTL);
        }
        if (this.memberInfo != null) {
            Messages.ConvMemberInfo.Builder builderNewBuilder3 = Messages.ConvMemberInfo.newBuilder();
            if (this.memberInfo.containsKey(LCIMConversationMemberInfo.ATTR_MEMBERID)) {
                builderNewBuilder3.setPid((String) this.memberInfo.get(LCIMConversationMemberInfo.ATTR_MEMBERID));
                builderNewBuilder.setTargetClientId((String) this.memberInfo.get(LCIMConversationMemberInfo.ATTR_MEMBERID));
            }
            if (this.memberInfo.containsKey("role")) {
                builderNewBuilder3.setRole((String) this.memberInfo.get("role"));
            }
            if (this.memberInfo.containsKey(LCIMConversationMemberInfo.ATTR_OJBECTID)) {
                builderNewBuilder3.setInfoId((String) this.memberInfo.get(LCIMConversationMemberInfo.ATTR_OJBECTID));
            }
            builderNewBuilder.setInfo(builderNewBuilder3.build());
        }
        int i = this.queryOffset;
        if (i > 0) {
            builderNewBuilder.setNext(Integer.toString(i));
        }
        int i2 = this.queryLimit;
        if (i2 > 0) {
            builderNewBuilder.setLimit(i2);
        }
        return builderNewBuilder.build();
    }

    public Map<String, Object> getAttributes() {
        return this.attributes;
    }

    public String getConversationId() {
        return this.conversationId;
    }

    @Override // cn.leancloud.command.PeerBasedCommandPacket, cn.leancloud.command.CommandPacket
    public Messages.GenericCommand.Builder getGenericCommandBuilder() {
        Messages.GenericCommand.Builder genericCommandBuilder = super.getGenericCommandBuilder();
        genericCommandBuilder.setOp(Messages.OpType.valueOf(this.op));
        genericCommandBuilder.setConvMessage(getConvCommand());
        return genericCommandBuilder;
    }

    public List<String> getMembers() {
        return this.members;
    }

    public String getNonce() {
        return this.nonce;
    }

    public String getOp() {
        return this.op;
    }

    public int getQueryLimit() {
        return this.queryLimit;
    }

    public int getQueryOffset() {
        return this.queryOffset;
    }

    public String getSignature() {
        return this.signature;
    }

    public int getTempTTL() {
        return this.tempTTL;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public boolean isTemporary() {
        return this.isTemporary;
    }

    public boolean isTransient() {
        return this.isTransient;
    }

    public boolean isUnique() {
        return this.isUnique;
    }

    public void setAttributes(Map<String, Object> map) {
        this.attributes = map;
    }

    public void setConversationId(String str) {
        this.conversationId = str;
    }

    public void setMemberInfo(Map<String, Object> map) {
        this.memberInfo = map;
    }

    public void setMembers(List<String> list) {
        this.members = list;
    }

    public void setNonce(String str) {
        this.nonce = str;
    }

    public void setOp(String str) {
        this.op = str;
    }

    public void setQueryLimit(int i) {
        this.queryLimit = i;
    }

    public void setQueryOffset(int i) {
        this.queryOffset = i;
    }

    public void setSignature(String str) {
        this.signature = str;
    }

    public void setTempTTL(int i) {
        this.tempTTL = i;
    }

    public void setTemporary(boolean z) {
        this.isTemporary = z;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public void setTransient(boolean z) {
        this.isTransient = z;
    }

    public void setUnique(boolean z) {
        this.isUnique = z;
    }

    public static ConversationControlPacket genConversationCommand(String str, String str2, List<String> list, String str3, Map<String, Object> map, Signature signature, boolean z, int i) {
        return genConversationCommand(str, str2, list, str3, map, signature, z, false, false, 0, false, i);
    }

    public static ConversationControlPacket genConversationCommand(String str, String str2, List<String> list, String str3, Map<String, Object> map, Signature signature, int i) {
        return genConversationCommand(str, str2, list, str3, map, signature, false, i);
    }
}

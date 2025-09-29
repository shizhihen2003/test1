package cn.leancloud.command;

import cn.leancloud.Messages;
import cn.leancloud.core.AppConfiguration;
import cn.leancloud.im.Signature;
import cn.leancloud.im.v2.LCIMClient;
import cn.leancloud.utils.StringUtil;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public class SessionControlPacket extends PeerBasedCommandPacket {
    private static final long PATCH_FLAG = 1;
    private static final long PATCH_FLAG_ACK_4_GROUPCHAT = 64;
    private static final long PATCH_FLAG_ACK_4_TRANSIENT_MSG = 8;
    private static final long PATCH_FLAG_BIND_INSTALLATION_TO_SESSION = 4;
    private static final long PATCH_FLAG_OMIT_PEER_ID = 128;
    private static final long PATCH_FLAG_SUPPORT_CONVMEMBER_INFO = 32;
    private static final long PATCH_FLAG_SUPPORT_RELIABLE_NOTIFICATION = 16;
    private static final long PATCH_FLAG_TEMPORARY_CONV = 2;
    public static final String SESSION_COMMAND = "session";
    String deviceId;
    private String nonce;
    private String op;
    private Collection<String> sessionPeerIds;
    String sessionToken;
    private String signature;
    String tag;
    private long timestamp;
    private boolean reconnectionRequest = false;
    private long lastUnreadNotifyTime = 0;
    private long lastPatchTime = 0;
    private long sessionConfig = 0;

    public static class SessionControlOp {
        public static final String ADD = "add";
        public static final String ADDED = "added";
        public static final String CLOSE = "close";
        public static final String CLOSED = "closed";
        public static final String OPEN = "open";
        public static final String OPENED = "opened";
        public static final String QUERY = "query";
        public static final String QUERY_RESULT = "query_result";
        public static final String REMOVE = "remove";
        public static final String REMOVED = "removed";
        public static final String RENEWED_RTMTOKEN = "refreshed";
        public static final String RENEW_RTMTOKEN = "refresh";
        public static final String SESSION_TOKEN = "st";
        public static final String SESSION_TOKEN_TTL = "stTtl";
    }

    public SessionControlPacket() {
        setCmd(SESSION_COMMAND);
    }

    public static SessionControlPacket genSessionCommand(String str, String str2, List<String> list, String str3, Signature signature, Integer num) {
        return genSessionCommand(str, str2, list, str3, signature, 0L, 0L, num);
    }

    private Messages.SessionCommand getSessionCommand() {
        Messages.SessionCommand.Builder builderNewBuilder = Messages.SessionCommand.newBuilder();
        Collection<String> collection = this.sessionPeerIds;
        if (collection != null && !collection.isEmpty()) {
            builderNewBuilder.addAllSessionPeerIds(this.sessionPeerIds);
        }
        if (this.op.equals(SessionControlOp.OPEN)) {
            builderNewBuilder.setUa(AppConfiguration.getUserAgent());
            if (!StringUtil.isEmpty(this.tag)) {
                builderNewBuilder.setTag(this.tag);
            }
        }
        if ((this.op.equals(SessionControlOp.OPEN) || this.op.equals(SessionControlOp.CLOSE)) && !StringUtil.isEmpty(this.deviceId)) {
            builderNewBuilder.setDeviceId(this.deviceId);
        }
        if (!StringUtil.isEmpty(this.signature)) {
            builderNewBuilder.setS(this.signature);
            builderNewBuilder.setT(this.timestamp);
            builderNewBuilder.setN(this.nonce);
        }
        if (this.reconnectionRequest) {
            builderNewBuilder.setR(true);
        }
        long j = this.lastUnreadNotifyTime;
        if (j > 0) {
            builderNewBuilder.setLastUnreadNotifTime(j);
        }
        long j2 = this.lastPatchTime;
        if (j2 > 0) {
            builderNewBuilder.setLastPatchTime(j2);
        }
        if (!StringUtil.isEmpty(this.sessionToken)) {
            builderNewBuilder.setSt(this.sessionToken);
        }
        long j3 = this.sessionConfig;
        if (0 != j3) {
            builderNewBuilder.setConfigBitmap(j3);
        }
        return builderNewBuilder.build();
    }

    @Override // cn.leancloud.command.PeerBasedCommandPacket, cn.leancloud.command.CommandPacket
    public Messages.GenericCommand.Builder getGenericCommandBuilder() {
        Messages.GenericCommand.Builder genericCommandBuilder = super.getGenericCommandBuilder();
        genericCommandBuilder.setOp(Messages.OpType.valueOf(this.op));
        genericCommandBuilder.setSessionMessage(getSessionCommand());
        return genericCommandBuilder;
    }

    public boolean isReconnectionRequest() {
        return this.reconnectionRequest;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setReconnectionRequest(boolean z) {
        this.reconnectionRequest = z;
    }

    public void setSessionToken(String str) {
        this.sessionToken = str;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public static SessionControlPacket genSessionCommand(String str, String str2, List<String> list, String str3, Signature signature, long j, long j2, Integer num) {
        SessionControlPacket sessionControlPacket = new SessionControlPacket();
        if (signature != null && (str3.equals(SessionControlOp.OPEN) || str3.equals("add"))) {
            sessionControlPacket.signature = signature.getSignature();
            sessionControlPacket.nonce = signature.getNonce();
            sessionControlPacket.timestamp = signature.getTimestamp();
        }
        sessionControlPacket.op = str3;
        sessionControlPacket.sessionPeerIds = list;
        sessionControlPacket.lastUnreadNotifyTime = j;
        sessionControlPacket.lastPatchTime = j2;
        sessionControlPacket.sessionConfig |= 171;
        sessionControlPacket.setDeviceId(str);
        if (str3.equals(SessionControlOp.RENEW_RTMTOKEN)) {
            sessionControlPacket.setPeerId(str2);
        } else if (str3.equals(SessionControlOp.OPEN)) {
            sessionControlPacket.sessionConfig |= PATCH_FLAG_BIND_INSTALLATION_TO_SESSION;
            sessionControlPacket.setPeerId(str2);
        } else if (LCIMClient.getClientsCount() > 1) {
            sessionControlPacket.setPeerId(str2);
        }
        if (num == null) {
            sessionControlPacket.setRequestId(CommandPacket.UNSUPPORTED_OPERATION);
        } else {
            sessionControlPacket.setRequestId(num.intValue());
        }
        return sessionControlPacket;
    }
}

package cn.leancloud.im;

import cn.leancloud.LCLogger;
import cn.leancloud.Messages;
import cn.leancloud.command.CommandPacket;
import cn.leancloud.command.LiveQueryLoginPacket;
import cn.leancloud.command.PushAckPacket;
import cn.leancloud.command.SessionControlPacket;
import cn.leancloud.core.LeanCloud;
import cn.leancloud.utils.LogUtil;
import com.google.protobuf.InvalidProtocolBufferException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class WindTalker {
    private static final LCLogger LOGGER = LogUtil.getLogger(WindTalker.class);
    private static WindTalker instance = null;
    static AtomicInteger acu = new AtomicInteger(-65536);

    private WindTalker() {
    }

    public static WindTalker getInstance() {
        if (instance == null) {
            instance = new WindTalker();
        }
        return instance;
    }

    public static int getNextIMRequestId() {
        int iIncrementAndGet = acu.incrementAndGet();
        if (iIncrementAndGet > 65535) {
            while (iIncrementAndGet > 65535 && !acu.compareAndSet(iIncrementAndGet, -65536)) {
                iIncrementAndGet = acu.get();
            }
        }
        return iIncrementAndGet;
    }

    public CommandPacket assembleLiveQueryLoginPacket(String str, int i) {
        LiveQueryLoginPacket liveQueryLoginPacket = new LiveQueryLoginPacket();
        liveQueryLoginPacket.setSubscribeId(str);
        liveQueryLoginPacket.setClientTs(System.currentTimeMillis());
        if (i != 0) {
            liveQueryLoginPacket.setRequestId(i);
        }
        return liveQueryLoginPacket;
    }

    public CommandPacket assemblePushAckPacket(String str, List<String> list) {
        PushAckPacket pushAckPacket = new PushAckPacket();
        pushAckPacket.setInstallationId(str);
        pushAckPacket.setMessageIds(list);
        return pushAckPacket;
    }

    public CommandPacket assembleSessionOpenPacket(String str, String str2, String str3, String str4, long j, long j2, boolean z, Integer num) {
        SessionControlPacket sessionControlPacketGenSessionCommand = SessionControlPacket.genSessionCommand(str, str2, null, SessionControlPacket.SessionControlOp.OPEN, null, j, j2, num);
        sessionControlPacketGenSessionCommand.setSessionToken(str4);
        sessionControlPacketGenSessionCommand.setReconnectionRequest(z);
        sessionControlPacketGenSessionCommand.setAppId(LeanCloud.getApplicationId());
        return sessionControlPacketGenSessionCommand;
    }

    public CommandPacket assembleSessionPacket(String str, String str2, List<String> list, String str3, Signature signature, Integer num) {
        return SessionControlPacket.genSessionCommand(str, str2, list, str3, signature, num);
    }

    public Messages.GenericCommand disassemblePacket(ByteBuffer byteBuffer) {
        try {
            return Messages.GenericCommand.parseFrom(byteBuffer);
        } catch (InvalidProtocolBufferException e) {
            LOGGER.e("failed to disassemble packet.", e);
            return null;
        }
    }

    public CommandPacket assembleSessionOpenPacket(String str, String str2, String str3, Signature signature, long j, long j2, boolean z, int i) {
        SessionControlPacket sessionControlPacketGenSessionCommand = SessionControlPacket.genSessionCommand(str, str2, null, SessionControlPacket.SessionControlOp.OPEN, signature, j, j2, Integer.valueOf(i));
        sessionControlPacketGenSessionCommand.setTag(str3);
        sessionControlPacketGenSessionCommand.setAppId(LeanCloud.getApplicationId());
        sessionControlPacketGenSessionCommand.setReconnectionRequest(z);
        return sessionControlPacketGenSessionCommand;
    }
}

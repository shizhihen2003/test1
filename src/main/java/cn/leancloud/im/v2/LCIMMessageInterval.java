package cn.leancloud.im.v2;

/* loaded from: classes.dex */
public class LCIMMessageInterval {
    public MessageIntervalBound endIntervalBound;
    public MessageIntervalBound startIntervalBound;

    public static class MessageIntervalBound {
        public boolean closed;
        public String messageId;
        public long timestamp;

        private MessageIntervalBound(String str, long j, boolean z) {
            this.messageId = str;
            this.timestamp = j;
            this.closed = z;
        }
    }

    public LCIMMessageInterval(MessageIntervalBound messageIntervalBound, MessageIntervalBound messageIntervalBound2) {
        this.startIntervalBound = messageIntervalBound;
        this.endIntervalBound = messageIntervalBound2;
    }

    public static MessageIntervalBound createBound(String str, long j, boolean z) {
        return new MessageIntervalBound(str, j, z);
    }
}

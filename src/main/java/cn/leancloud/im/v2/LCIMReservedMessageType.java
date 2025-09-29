package cn.leancloud.im.v2;

/* loaded from: classes.dex */
public enum LCIMReservedMessageType {
    UnsupportedMessageType(0),
    TextMessageType(-1),
    ImageMessageType(-2),
    AudioMessageType(-3),
    VideoMessageType(-4),
    LocationMessageType(-5),
    FileMessageType(-6);

    int type;

    LCIMReservedMessageType(int i) {
        this.type = i;
    }

    public static LCIMReservedMessageType getLCIMReservedMessageType(int i) {
        switch (i) {
        }
        return UnsupportedMessageType;
    }

    public int getType() {
        return this.type;
    }
}

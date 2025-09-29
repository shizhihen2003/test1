package com.hyphenate.chat.adapter;

/* loaded from: classes2.dex */
public class EMACallSession extends EMABase {

    public enum ConnectType {
        NONE,
        DIRECT,
        RELAY
    }

    public enum EndReason {
        HANGUP,
        NORESPONSE,
        REJECT,
        BUSY,
        FAIL
    }

    public enum Mode {
        NORMAL,
        CONFERENCE_1v1,
        CONFERENCE
    }

    public enum NetworkStatus {
        CONNECTED,
        UNSTABLE,
        DISCONNECTED
    }

    public enum Status {
        DISCONNECTED,
        RINGING,
        CONNECTING,
        CONNECTED,
        ACCEPTED
    }

    public enum StreamControlType {
        PAUSE_VOICE,
        RESUME_VOICE,
        PAUSE_VIDEO,
        RESUME_VIDEO
    }

    public enum Type {
        VOICE,
        VIDEO
    }

    public EMACallSession() {
        nativeInit();
    }

    public boolean GetIsCaller() {
        return nativeGetIsCaller();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public String getCallId() {
        return nativeGetCallId();
    }

    public ConnectType getConnectType() {
        int iNativeGetConnectType = nativeGetConnectType();
        ConnectType connectType = ConnectType.DIRECT;
        if (iNativeGetConnectType == connectType.ordinal()) {
            return connectType;
        }
        ConnectType connectType2 = ConnectType.RELAY;
        return iNativeGetConnectType == connectType2.ordinal() ? connectType2 : ConnectType.NONE;
    }

    public String getExt() {
        return nativeGetExt();
    }

    public String getLocalName() {
        return nativeGetLocalName();
    }

    public String getRemoteName() {
        return nativeGetRemoteName();
    }

    public String getServerRecordId() {
        return nativeGetServerRecordId();
    }

    public Status getStatus() {
        int iNativeGetStatus = nativeGetStatus();
        Status status = Status.DISCONNECTED;
        return iNativeGetStatus != 0 ? iNativeGetStatus != 1 ? iNativeGetStatus != 2 ? iNativeGetStatus != 3 ? iNativeGetStatus != 4 ? status : Status.ACCEPTED : Status.CONNECTED : Status.CONNECTING : Status.RINGING : status;
    }

    public Type getType() {
        int iNativeGetType = nativeGetType();
        Type type = Type.VOICE;
        return iNativeGetType == type.ordinal() ? type : Type.VIDEO;
    }

    public boolean isMergeStream() {
        return nativeIsMergeStream();
    }

    public boolean isRecordOnServer() {
        return nativeIsRecordOnServer();
    }

    public native void nativeFinalize();

    public native String nativeGetCallId();

    public native int nativeGetConnectType();

    public native String nativeGetExt();

    public native boolean nativeGetIsCaller();

    public native String nativeGetLocalName();

    public native String nativeGetRemoteName();

    public native String nativeGetServerRecordId();

    public native int nativeGetStatus();

    public native int nativeGetType();

    public native void nativeInit();

    public native void nativeInit(EMACallSession eMACallSession);

    public native boolean nativeIsMergeStream();

    public native boolean nativeIsRecordOnServer();

    public EMACallSession(EMACallSession eMACallSession) {
        nativeInit(eMACallSession);
    }
}

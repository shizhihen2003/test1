package cn.leancloud.livequery;

/* loaded from: classes.dex */
public interface LCLiveQueryConnectionHandler {
    void onConnectionClose();

    void onConnectionError(int i, String str);

    void onConnectionOpen();
}

package cn.leancloud.network;

/* loaded from: classes.dex */
public interface NetworkingDetector {

    public enum NetworkType {
        WIFI,
        Mobile,
        None
    }

    NetworkType getNetworkType();

    boolean isConnected();
}

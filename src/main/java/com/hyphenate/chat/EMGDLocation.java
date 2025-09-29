package com.hyphenate.chat;

import android.util.Pair;
import com.amap.api.discover.Discover;
import com.amap.api.discover.Poi;
import com.amap.api.netlocation.AMapNetworkLocationClient;
import com.hyphenate.util.CryptoUtils;
import com.hyphenate.util.EMLog;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
class EMGDLocation {
    public static final String TAG = "EMGDL";
    static EMGDLocation sInstance;
    private Object lock = new Object();
    private AtomicBoolean working = new AtomicBoolean(false);

    public class DiscoverResult implements Discover.AMapDiscoverListener {
        String discoverUser;
        Object mLock;
        int typeCode = -1;

        public DiscoverResult(Object obj) {
            this.discoverUser = "";
            this.mLock = obj;
            this.discoverUser = EMClient.getInstance().getCurrentUser();
        }

        public int getTypeCode() {
            return this.typeCode;
        }

        public void onDiscovered(com.amap.api.discover.DiscoverResult discoverResult, int i) {
            EMLog.d(EMGDLocation.TAG, "onDiscovered, i:" + i);
            if (i != 1000 || discoverResult == null) {
                synchronized (this.mLock) {
                    this.mLock.notifyAll();
                }
                return;
            }
            try {
                try {
                    if (EMClient.getInstance().isConnected() && this.discoverUser.equals(EMClient.getInstance().getCurrentUser())) {
                        List pois = discoverResult.getPois();
                        if (pois.size() > 0) {
                            try {
                                this.typeCode = Integer.valueOf(((Poi) pois.get(0)).getTypeCode()).intValue();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                    synchronized (this.mLock) {
                        this.mLock.notifyAll();
                    }
                } catch (Throwable th) {
                    synchronized (this.mLock) {
                        this.mLock.notifyAll();
                        throw th;
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                synchronized (this.mLock) {
                    this.mLock.notifyAll();
                }
            }
        }
    }

    public static synchronized EMGDLocation getInstance() {
        try {
            if (sInstance == null) {
                sInstance = new EMGDLocation();
            }
        } catch (Throwable th) {
            throw th;
        }
        return sInstance;
    }

    public synchronized Pair<Integer, String> getLocation() {
        int typeCode;
        this.working.set(true);
        Pair<Integer, String> pair = null;
        if (EMClient.getInstance().isConnected()) {
            Discover discover = new Discover(EMClient.getInstance().getContext());
            try {
                try {
                    EMEncryptProvider encryptProvider = EMClient.getInstance().getEncryptProvider();
                    String strY = EMClient.getInstance().getChatConfigPrivate().y();
                    String strZ = EMClient.getInstance().getChatConfigPrivate().z();
                    String networkLocation = "";
                    if (strY.isEmpty()) {
                        typeCode = -1;
                    } else {
                        discover.setApiKey(new String(encryptProvider.decrypt(CryptoUtils.fromHexString(strY), "")));
                        DiscoverResult discoverResult = new DiscoverResult(this.lock);
                        discover.setDiscoverListener(discoverResult);
                        discover.getDiscover();
                        synchronized (this.lock) {
                            this.lock.wait(20000L);
                            if (!this.working.get()) {
                                return null;
                            }
                            typeCode = discoverResult.getTypeCode();
                        }
                    }
                    if (!strZ.isEmpty()) {
                        String str = new String(encryptProvider.decrypt(CryptoUtils.fromHexString(strZ), ""));
                        AMapNetworkLocationClient aMapNetworkLocationClient = new AMapNetworkLocationClient(EMClient.getInstance().getContext());
                        aMapNetworkLocationClient.setApiKey(str);
                        networkLocation = aMapNetworkLocationClient.getNetworkLocation();
                    }
                    pair = new Pair<>(Integer.valueOf(typeCode), networkLocation);
                } catch (Exception e) {
                    e.printStackTrace();
                    this.working.set(false);
                }
            } finally {
                this.working.set(false);
            }
        }
        return pair;
    }

    public void onDestroy() {
        if (this.lock == null || !this.working.get()) {
            return;
        }
        this.working.set(false);
        synchronized (this.lock) {
            this.lock.notifyAll();
        }
    }
}

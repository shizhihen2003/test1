package com.hyphenate.chat.adapter;

import java.util.List;

/* loaded from: classes2.dex */
public class EMAChatClient extends EMABase {
    private EMAChatManager chatManager = null;
    private EMAChatRoomManager chatRoomManager = null;
    private EMACallManager callManager = null;
    private EMAGroupManager groupManager = null;
    private EMAContactManager contactManager = null;
    private EMAPushManager pushManager = null;
    private EMARTCConfigManager rtcconfigManager = null;

    public static class CheckResultListener {
        public void onResult(int i, int i2, String str) {
        }
    }

    public enum EMANetwork {
        NETWORK_NONE,
        NETWORK_CABLE,
        NETWORK_WIFI,
        NETWORK_MOBILE
    }

    public static EMAChatClient create(EMAChatConfig eMAChatConfig) {
        EMAChatClient eMAChatClient = new EMAChatClient();
        eMAChatClient.nativeHandler = native_create(eMAChatConfig);
        if (eMAChatClient.getChatManager() == null) {
            eMAChatClient.chatManager = new EMAChatManager();
            eMAChatClient.getChatManager().nativeHandler = eMAChatClient.native_getChatManager();
        }
        if (eMAChatClient.getChatRoomManager() == null) {
            eMAChatClient.chatRoomManager = new EMAChatRoomManager();
            eMAChatClient.getChatRoomManager().nativeHandler = eMAChatClient.native_getChatRoomManager();
        }
        if (eMAChatClient.getCallManager() == null) {
            eMAChatClient.callManager = new EMACallManager();
            eMAChatClient.getCallManager().nativeHandler = eMAChatClient.native_getCallManager();
        }
        if (eMAChatClient.getGroupManager() == null) {
            eMAChatClient.groupManager = new EMAGroupManager();
            eMAChatClient.getGroupManager().nativeHandler = eMAChatClient.native_getGroupManager();
        }
        if (eMAChatClient.getContactManager() == null) {
            eMAChatClient.contactManager = new EMAContactManager();
            eMAChatClient.getContactManager().nativeHandler = eMAChatClient.native_getContactManager();
        }
        if (eMAChatClient.getPushMnager() == null) {
            eMAChatClient.pushManager = new EMAPushManager();
            eMAChatClient.getPushMnager().nativeHandler = eMAChatClient.native_getPushManager();
        }
        if (eMAChatClient.getRtcconfigManager() == null) {
            eMAChatClient.rtcconfigManager = new EMARTCConfigManager();
            eMAChatClient.getRtcconfigManager().nativeHandler = eMAChatClient.native_getRtcConfigManager();
        }
        return eMAChatClient;
    }

    public static native long native_create(EMAChatConfig eMAChatConfig);

    public void addConnectionListener(EMAConnectionListener eMAConnectionListener) {
        native_addConnectionListener(eMAConnectionListener);
    }

    public void addMultiDeviceListener(EMAMultiDeviceListener eMAMultiDeviceListener) {
        native_addMultiDeviceListener(eMAMultiDeviceListener);
    }

    public EMAError changeAppkey(String str) {
        return native_changeAppkey(str);
    }

    public void check(String str, String str2, CheckResultListener checkResultListener) {
        nativeCheck(str, str2, checkResultListener);
    }

    public String compressLogs(EMAError eMAError) {
        return native_compressLogs(eMAError);
    }

    public EMAError createAccount(String str, String str2) {
        return native_createAccount(str, str2);
    }

    public void disconnect() {
        native_disconnect();
    }

    public EMACallManager getCallManager() {
        return this.callManager;
    }

    public EMAChatManager getChatManager() {
        return this.chatManager;
    }

    public EMAChatRoomManager getChatRoomManager() {
        return this.chatRoomManager;
    }

    public EMAContactManager getContactManager() {
        return this.contactManager;
    }

    public EMAGroupManager getGroupManager() {
        return this.groupManager;
    }

    public List<EMADeviceInfo> getLoggedInDevicesFromServer(String str, String str2, EMAError eMAError) {
        return nativeGetLoggedInDevicesFromServer(str, str2, eMAError);
    }

    public EMAPushManager getPushMnager() {
        return this.pushManager;
    }

    public EMARTCConfigManager getRtcconfigManager() {
        return this.rtcconfigManager;
    }

    public String getUserToken(boolean z, EMAError eMAError) {
        return native_getUserToken(z, eMAError);
    }

    public String getUserTokenFromServer(String str, String str2, EMAError eMAError) {
        return native_getUserTokenFromServer(str, str2, eMAError);
    }

    public boolean isConnected() {
        return native_isConnected();
    }

    public boolean isLogout() {
        return native_isLogout();
    }

    public void kickAllDevices(String str, String str2, EMAError eMAError) {
        nativeKickAllDevices(str, str2, eMAError);
    }

    public void kickDevice(String str, String str2, String str3, EMAError eMAError) {
        nativeKickDevice(str, str2, str3, eMAError);
    }

    public void login(String str, String str2, boolean z, boolean z2, EMAError eMAError) {
        native_login(str, str2, z, z2, eMAError);
    }

    public void logout() {
        native_logout();
    }

    public native void nativeCheck(String str, String str2, CheckResultListener checkResultListener);

    public native List<EMADeviceInfo> nativeGetLoggedInDevicesFromServer(String str, String str2, EMAError eMAError);

    public native void nativeKickAllDevices(String str, String str2, EMAError eMAError);

    public native void nativeKickDevice(String str, String str2, String str3, EMAError eMAError);

    public native void native_addConnectionListener(EMAConnectionListener eMAConnectionListener);

    public native void native_addMultiDeviceListener(EMAMultiDeviceListener eMAMultiDeviceListener);

    public native EMAError native_changeAppkey(String str);

    public native String native_compressLogs(EMAError eMAError);

    public native EMAError native_createAccount(String str, String str2);

    public native void native_disconnect();

    public native long native_getCallManager();

    public native long native_getChatManager();

    public native long native_getChatRoomManager();

    public native long native_getContactManager();

    public native long native_getGroupManager();

    public native long native_getPushManager();

    public native long native_getRtcConfigManager();

    public native String native_getUserToken(boolean z, EMAError eMAError);

    public native String native_getUserTokenFromServer(String str, String str2, EMAError eMAError);

    public native boolean native_isConnected();

    public native boolean native_isLogout();

    public native void native_login(String str, String str2, boolean z, boolean z2, EMAError eMAError);

    public native void native_logout();

    public native void native_onNetworkChanged(int i);

    public native void native_removeConnectionListener(EMAConnectionListener eMAConnectionListener);

    public native void native_removeMultiDeviceListener(EMAMultiDeviceListener eMAMultiDeviceListener);

    public native boolean native_sendPing(boolean z, long j);

    public native void native_setPresence(String str);

    public native void natvie_reconnect();

    public void onNetworkChanged(EMANetwork eMANetwork) {
        native_onNetworkChanged(eMANetwork.ordinal());
    }

    public void reconnect() {
        natvie_reconnect();
    }

    public void removeConnectionListener(EMAConnectionListener eMAConnectionListener) {
        native_removeConnectionListener(eMAConnectionListener);
    }

    public boolean sendPing(boolean z, long j) {
        return native_sendPing(z, j);
    }

    public void setPresence(String str) {
        native_setPresence(str);
    }
}

package com.hyphenate.chat.adapter;

import java.util.List;

/* loaded from: classes2.dex */
public class EMAPushManager extends EMABase {
    public void disableOfflineNotification(int i, int i2, EMAError eMAError) {
        nativeDisableOfflineNotification(i, i2, eMAError);
    }

    public void enableOfflineNotification(EMAError eMAError) {
        nativeEnableOfflineNotification(eMAError);
    }

    public List<String> getNoPushGroups() {
        return nativeGetNoPushGroups();
    }

    public EMAPushConfigs getPushConfigs() {
        return nativeGetPushConfigs();
    }

    public EMAPushConfigs getPushConfigsFromServer(EMAError eMAError) {
        return nativeGetPushConfigsFromServer(eMAError);
    }

    public native void nativeDisableOfflineNotification(int i, int i2, EMAError eMAError);

    public native void nativeEnableOfflineNotification(EMAError eMAError);

    public native List<String> nativeGetNoPushGroups();

    public native EMAPushConfigs nativeGetPushConfigs();

    public native EMAPushConfigs nativeGetPushConfigsFromServer(EMAError eMAError);

    public native void nativeUpdatePushDisplayStyle(int i, EMAError eMAError);

    public native void nativeUpdatePushNickname(String str, EMAError eMAError);

    public native void nativeUpdatePushServiceForGroup(List<String> list, boolean z, EMAError eMAError);

    public void updatePushDisplayStyle(int i, EMAError eMAError) {
        nativeUpdatePushDisplayStyle(i, eMAError);
    }

    public void updatePushNickname(String str, EMAError eMAError) {
        nativeUpdatePushNickname(str, eMAError);
    }

    public void updatePushServiceForGroup(List<String> list, boolean z, EMAError eMAError) {
        nativeUpdatePushServiceForGroup(list, z, eMAError);
    }
}

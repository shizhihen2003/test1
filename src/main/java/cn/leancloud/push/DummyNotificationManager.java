package cn.leancloud.push;

/* loaded from: classes.dex */
class DummyNotificationManager extends LCNotificationManager {
    @Override // cn.leancloud.push.LCNotificationManager
    public String getApplicationName() {
        return "Notification";
    }

    @Override // cn.leancloud.push.LCNotificationManager
    public void sendBroadcast(String str, String str2, String str3) {
    }

    @Override // cn.leancloud.push.LCNotificationManager
    public void sendNotification(String str, String str2) throws IllegalArgumentException {
    }
}

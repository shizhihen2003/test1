package cn.leancloud.im;

import android.content.BroadcastReceiver;
import cn.leancloud.callback.LCCallback;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class LCIMBaseBroadcastReceiver extends BroadcastReceiver {
    LCCallback callback;

    public LCIMBaseBroadcastReceiver(LCCallback lCCallback) {
        this.callback = lCCallback;
    }

    public abstract void execute(Map<String, Object> map, Throwable th);

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onReceive(android.content.Context r3, android.content.Intent r4) {
        /*
            r2 = this;
            java.lang.String r3 = "callbackException"
            r0 = 0
            if (r4 == 0) goto L22
            android.os.Bundle r1 = r4.getExtras()     // Catch: java.lang.Exception -> L20
            if (r1 == 0) goto L22
            android.os.Bundle r1 = r4.getExtras()     // Catch: java.lang.Exception -> L20
            boolean r1 = r1.containsKey(r3)     // Catch: java.lang.Exception -> L20
            if (r1 == 0) goto L22
            android.os.Bundle r1 = r4.getExtras()     // Catch: java.lang.Exception -> L20
            java.io.Serializable r3 = r1.getSerializable(r3)     // Catch: java.lang.Exception -> L20
            java.lang.Throwable r3 = (java.lang.Throwable) r3     // Catch: java.lang.Exception -> L20
            goto L23
        L20:
            r3 = move-exception
            goto L40
        L22:
            r3 = r0
        L23:
            java.lang.String r1 = "callbackHashMap"
            java.io.Serializable r4 = r4.getSerializableExtra(r1)     // Catch: java.lang.Exception -> L20
            java.util.HashMap r4 = (java.util.HashMap) r4     // Catch: java.lang.Exception -> L20
            r2.execute(r4, r3)     // Catch: java.lang.Exception -> L20
            android.content.Context r3 = cn.leancloud.LeanCloud.getContext()     // Catch: java.lang.Exception -> L20
            if (r3 == 0) goto L4c
            android.content.Context r3 = cn.leancloud.LeanCloud.getContext()     // Catch: java.lang.Exception -> L20
            cn.leancloud.utils.LocalBroadcastManager r3 = cn.leancloud.utils.LocalBroadcastManager.getInstance(r3)     // Catch: java.lang.Exception -> L20
            r3.unregisterReceiver(r2)     // Catch: java.lang.Exception -> L20
            goto L4c
        L40:
            cn.leancloud.callback.LCCallback r4 = r2.callback
            if (r4 == 0) goto L4c
            cn.leancloud.LCException r1 = new cn.leancloud.LCException
            r1.<init>(r3)
            r4.internalDone(r0, r1)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.leancloud.im.LCIMBaseBroadcastReceiver.onReceive(android.content.Context, android.content.Intent):void");
    }
}

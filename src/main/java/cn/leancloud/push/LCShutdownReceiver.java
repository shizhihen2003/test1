package cn.leancloud.push;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes.dex */
public class LCShutdownReceiver extends BroadcastReceiver {
    private LCShutdownListener listener;

    public LCShutdownReceiver(LCShutdownListener lCShutdownListener) {
        this.listener = lCShutdownListener;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        this.listener.onShutdown(context);
    }
}

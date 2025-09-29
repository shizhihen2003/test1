package cn.leancloud.push;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import cn.leancloud.LCLogger;
import cn.leancloud.utils.LogUtil;

/* loaded from: classes.dex */
public class LCBroadcastReceiver extends BroadcastReceiver {
    private static final LCLogger LOGGER = LogUtil.getLogger(LCBroadcastReceiver.class);

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            context.startService(new Intent(context, (Class<?>) PushService.class));
        } catch (Exception e) {
            LOGGER.e("failed to start PushService. cause: " + e.getMessage());
        }
    }
}

package androidx.appcompat.app;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import cn.leancloud.utils.NotificationCompat;

/* loaded from: classes.dex */
public final class AppLocalesMetadataHolderService extends Service {

    public static class a {
        public static int a() {
            return NotificationCompat.FLAG_GROUP_SUMMARY;
        }
    }

    public static ServiceInfo a(Context context) {
        return context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AppLocalesMetadataHolderService.class), a.a() | 128);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException();
    }
}

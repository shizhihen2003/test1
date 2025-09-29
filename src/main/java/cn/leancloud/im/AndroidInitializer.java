package cn.leancloud.im;

import android.content.Context;
import cn.leancloud.LCLogger;
import cn.leancloud.LeanCloud;
import cn.leancloud.internal.ThreadModel;
import cn.leancloud.livequery.LCLiveQueryEventHandler;
import cn.leancloud.push.AndroidNotificationManager;
import cn.leancloud.push.LCPushMessageListener;
import cn.leancloud.util.AndroidUtil;
import cn.leancloud.utils.LogUtil;

/* loaded from: classes.dex */
public class AndroidInitializer {
    private static LCLogger LOGGER = LogUtil.getLogger(AndroidInitializer.class);

    public static class AndroidSystemReporter implements SystemReporter {
        /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
        @Override // cn.leancloud.im.SystemReporter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public cn.leancloud.im.SystemReporter.SystemInfo getInfo() {
            /*
                r4 = this;
                java.lang.String r0 = android.os.Build.FINGERPRINT
                java.lang.String r1 = "generic"
                boolean r2 = r0.startsWith(r1)
                if (r2 != 0) goto L5d
                java.lang.String r2 = "unknown"
                boolean r0 = r0.startsWith(r2)
                if (r0 != 0) goto L5d
                java.lang.String r0 = android.os.Build.MODEL
                java.lang.String r2 = "google_sdk"
                boolean r3 = r0.contains(r2)
                if (r3 != 0) goto L5d
                java.lang.String r3 = "Emulator"
                boolean r3 = r0.contains(r3)
                if (r3 != 0) goto L5d
                java.lang.String r3 = "Android SDK built for x86"
                boolean r0 = r0.contains(r3)
                if (r0 != 0) goto L5d
                java.lang.String r0 = android.os.Build.BOARD
                java.lang.String r3 = "QC_Reference_Phone"
                if (r0 == r3) goto L5d
                java.lang.String r0 = android.os.Build.MANUFACTURER
                java.lang.String r3 = "Genymotion"
                boolean r0 = r0.contains(r3)
                if (r0 != 0) goto L5d
                java.lang.String r0 = android.os.Build.HOST
                java.lang.String r3 = "Build"
                boolean r0 = r0.startsWith(r3)
                if (r0 != 0) goto L5d
                java.lang.String r0 = android.os.Build.BRAND
                boolean r0 = r0.startsWith(r1)
                if (r0 == 0) goto L56
                java.lang.String r0 = android.os.Build.DEVICE
                boolean r0 = r0.startsWith(r1)
                if (r0 != 0) goto L5d
            L56:
                java.lang.String r0 = android.os.Build.PRODUCT
                if (r2 != r0) goto L5b
                goto L5d
            L5b:
                r0 = 0
                goto L5e
            L5d:
                r0 = 1
            L5e:
                cn.leancloud.im.SystemReporter$SystemInfo r1 = new cn.leancloud.im.SystemReporter$SystemInfo
                r1.<init>()
                java.lang.String r2 = android.os.Build.BRAND
                r1.setBrand(r2)
                java.lang.String r2 = android.os.Build.MANUFACTURER
                r1.setManufacturer(r2)
                java.lang.String r2 = android.os.Build.MODEL
                r1.setModel(r2)
                int r2 = android.os.Build.VERSION.SDK_INT
                r1.setOsAPILevel(r2)
                java.lang.String r2 = android.os.Build.VERSION.CODENAME
                r1.setOsCodeName(r2)
                r1.setRunOnEmulator(r0)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.leancloud.im.AndroidInitializer.AndroidSystemReporter.getInfo():cn.leancloud.im.SystemReporter$SystemInfo");
        }
    }

    private static void init() {
        ThreadModel.MainThreadChecker mainThreadChecker = new ThreadModel.MainThreadChecker() { // from class: cn.leancloud.im.AndroidInitializer.1
            @Override // cn.leancloud.internal.ThreadModel.MainThreadChecker
            public boolean isMainThread() {
                return AndroidUtil.isMainThread();
            }
        };
        ThreadModel.ThreadShuttle threadShuttle = new ThreadModel.ThreadShuttle() { // from class: cn.leancloud.im.AndroidInitializer.2
            @Override // cn.leancloud.internal.ThreadModel.ThreadShuttle
            public void launch(Runnable runnable) {
                LeanCloud.getHandler().post(runnable);
            }
        };
        LOGGER.i("[LeanCloud] initialize mainThreadChecker and threadShuttle within AVIMEventHandler.");
        LCIMEventHandler.setMainThreadChecker(mainThreadChecker, threadShuttle);
        LOGGER.i("[LeanCloud] initialize mainThreadChecker and threadShuttle within AVLiveQueryEventHandler.");
        LCLiveQueryEventHandler.setMainThreadChecker(mainThreadChecker, threadShuttle);
        LCPushMessageListener.getInstance().setNotificationManager(AndroidNotificationManager.getInstance());
        LOGGER.i("[LeanCloud] initialize Android System Reporter.");
        LCIMOptions.getGlobalOptions().setSystemReporter(new AndroidSystemReporter());
    }

    public static void init(Context context) {
        if (InternalConfiguration.getDatabaseDelegateFactory() != null) {
            LOGGER.i("[LeanCloud] re-initialize InternalConfiguration.");
            return;
        }
        init();
        LOGGER.i("[LeanCloud] initialize InternalConfiguration within AVIMEventHandler.");
        LCIMOptions.getGlobalOptions().setMessageQueryCacheEnabled(true);
        InternalConfiguration.setFileMetaAccessor(new AndroidFileMetaAccessor());
        InternalConfiguration.setOperationTube(new AndroidOperationTube());
        InternalConfiguration.setDatabaseDelegateFactory(new AndroidDatabaseDelegateFactory(context));
    }
}

package cn.leancloud.push;

import android.content.Intent;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import cn.leancloud.LCLogger;
import cn.leancloud.LeanCloud;
import cn.leancloud.cache.PersistenceUtil;
import cn.leancloud.codec.Base64Decoder;
import cn.leancloud.codec.Base64Encoder;
import cn.leancloud.json.JSON;
import cn.leancloud.utils.LogUtil;
import cn.leancloud.utils.StringUtil;
import java.io.File;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public class NotifyUtil {
    private static LCLogger LOGGER = LogUtil.getLogger(NotifyUtil.class);
    static final int SERVICE_RESTART = 1024;
    static final String SERVICE_RESTART_ACTION = "com.avos.avoscloud.notify.action";
    static Handler notifyHandler;
    protected static HandlerThread thread;

    static {
        HandlerThread handlerThread = new HandlerThread("com.avos.avoscloud.notify");
        thread = handlerThread;
        handlerThread.start();
        notifyHandler = new Handler(thread.getLooper()) { // from class: cn.leancloud.push.NotifyUtil.1
            @Override // android.os.Handler
            public void handleMessage(Message message) throws Throwable {
                if (message.what != 1024 || LeanCloud.getContext() == null) {
                    return;
                }
                removeMessages(1024);
                try {
                    Iterator it = NotifyUtil.getRegisteredApps().iterator();
                    while (it.hasNext()) {
                        String strDecode = Base64Decoder.decode((String) it.next());
                        if (!LeanCloud.getContext().getPackageName().equals(strDecode)) {
                            Intent intent = new Intent();
                            intent.setClassName(strDecode, PushService.class.getName());
                            intent.setAction(NotifyUtil.SERVICE_RESTART_ACTION);
                            NotifyUtil.LOGGER.d("try to start:" + strDecode + " from:" + LeanCloud.getContext().getPackageName());
                            try {
                                LeanCloud.getContext().startService(intent);
                            } catch (Exception e) {
                                NotifyUtil.LOGGER.e("failed to startService. cause: " + e.getMessage());
                            }
                        }
                    }
                } catch (Exception unused) {
                }
                NotifyUtil.registerApp();
            }
        };
    }

    private static File getRegisterAppsFile() {
        File file = new File(Environment.getExternalStorageDirectory() + "/Android/data/leancloud/", "dontpanic.cp");
        if (file.exists()) {
            return file;
        }
        new File(Environment.getExternalStorageDirectory() + "/Android/data/leancloud/").mkdirs();
        return file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Set<String> getRegisteredApps() throws Throwable {
        if (LeanCloud.getContext() == null) {
            return null;
        }
        File registerAppsFile = getRegisterAppsFile();
        HashSet hashSet = new HashSet();
        if (registerAppsFile.exists()) {
            String contentFromFile = PersistenceUtil.sharedInstance().readContentFromFile(registerAppsFile);
            if (!StringUtil.isEmpty(contentFromFile)) {
                try {
                    hashSet.addAll((Collection) JSON.parseObject(contentFromFile, Set.class));
                } catch (Exception e) {
                    LOGGER.e("getRegisteredApps", e);
                }
            }
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void registerApp() throws Throwable {
        Set<String> registeredApps = getRegisteredApps();
        if (registeredApps == null || LeanCloud.getContext() == null) {
            return;
        }
        registeredApps.add(Base64Encoder.encode(LeanCloud.getContext().getPackageName()));
        PersistenceUtil.sharedInstance().saveContentToFile(JSON.toJSONString(registeredApps), getRegisterAppsFile());
    }
}

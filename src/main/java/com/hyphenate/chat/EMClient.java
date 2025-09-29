package com.hyphenate.chat;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.hyphenate.EMCallBack;
import com.hyphenate.EMClientListener;
import com.hyphenate.EMConnectionListener;
import com.hyphenate.EMMultiDeviceListener;
import com.hyphenate.EMValueCallBack;
import com.hyphenate.analytics.EMTimeTag;
import com.hyphenate.chat.EMCheckType;
import com.hyphenate.chat.adapter.EMAChatClient;
import com.hyphenate.chat.adapter.EMAConnectionListener;
import com.hyphenate.chat.adapter.EMADeviceInfo;
import com.hyphenate.chat.adapter.EMAError;
import com.hyphenate.chat.adapter.EMAMultiDeviceListener;
import com.hyphenate.chat.adapter.EMANetCallback;
import com.hyphenate.chat.adapter.EMARTCConfigManager;
import com.hyphenate.chat.core.EMAdvanceDebugManager;
import com.hyphenate.chat.core.EMChatConfigPrivate;
import com.hyphenate.chat.core.EMDBManager;
import com.hyphenate.cloud.EMHttpClient;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.notification.core.a;
import com.hyphenate.push.EMPushConfig;
import com.hyphenate.push.EMPushHelper;
import com.hyphenate.push.EMPushType;
import com.hyphenate.util.CryptoUtils;
import com.hyphenate.util.DeviceUuidFactory;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.NetUtils;
import com.hyphenate.util.PathUtil;
import com.hyphenate.util.Utils;
import defpackage.yr1;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;
import javax.crypto.NoSuchPaddingException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class EMClient {
    public static final String TAG = "EMClient";
    public static final String VERSION = "3.7.5";
    private static EMClient instance = null;
    static boolean libraryLoaded = false;
    private AppStateListener appStateListener;
    private EMCallManager callManager;
    private EMChatManager chatManager;
    private EMChatRoomManager chatroomManager;
    private EMConferenceManager conferenceManager;
    private ConnectivityManager connManager;
    private MyConnectionListener connectionListener;
    private EMContactManager contactManager;
    private EMAChatClient emaObject;
    private EMGroupManager groupManager;
    private EMChatConfigPrivate mChatConfigPrivate;
    private Context mContext;
    private MyMultiDeviceListener multiDeviceListenerImpl;
    private EMPushManager pushManager;
    private PowerManager.WakeLock wakeLock;
    private ExecutorService executor = null;
    private ExecutorService mainQueue = Executors.newSingleThreadExecutor();
    private ExecutorService sendQueue = Executors.newSingleThreadExecutor();
    private EMEncryptProvider encryptProvider = null;
    private CryptoUtils cryptoUtils = new CryptoUtils();
    private boolean sdkInited = false;
    private List<EMConnectionListener> connectionListeners = Collections.synchronizedList(new ArrayList());
    private EMSmartHeartBeat smartHeartbeat = null;
    private List<EMClientListener> clientListeners = Collections.synchronizedList(new ArrayList());
    private List<EMMultiDeviceListener> multiDeviceListeners = Collections.synchronizedList(new ArrayList());
    private EMAChatClient.EMANetwork currentNetworkType = EMAChatClient.EMANetwork.NETWORK_NONE;
    private BroadcastReceiver connectivityBroadcastReceiver = new BroadcastReceiver() { // from class: com.hyphenate.chat.EMClient.11
        /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
            java.util.ConcurrentModificationException
            	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1013)
            	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:967)
            	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
            	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
            	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
            */
        @Override // android.content.BroadcastReceiver
        public void onReceive(
        /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
            java.util.ConcurrentModificationException
            	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1013)
            	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:967)
            	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
            	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
            */
        /*  JADX ERROR: Method generation error
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r5v0 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
            	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:405)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
            */
    };
    private int activitySize = 0;
    private boolean duringChecking = false;

    /* renamed from: com.hyphenate.chat.EMClient$15, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass15 {
        static final /* synthetic */ int[] $SwitchMap$com$hyphenate$util$NetUtils$Types;

        static {
            int[] iArr = new int[NetUtils.Types.values().length];
            $SwitchMap$com$hyphenate$util$NetUtils$Types = iArr;
            try {
                iArr[NetUtils.Types.WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$hyphenate$util$NetUtils$Types[NetUtils.Types.OTHERS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$hyphenate$util$NetUtils$Types[NetUtils.Types.MOBILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$hyphenate$util$NetUtils$Types[NetUtils.Types.ETHERNET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$hyphenate$util$NetUtils$Types[NetUtils.Types.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public interface AppStateListener {
        void onBackground();

        void onForeground();
    }

    public interface CheckResultListener {
        void onResult(@EMCheckType.CheckType int i, int i2, String str);
    }

    public class MyConnectionListener extends EMAConnectionListener {
        public MyConnectionListener() {
        }

        @Override // com.hyphenate.chat.adapter.EMAConnectionListener, com.hyphenate.chat.adapter.EMAConnectionListenerInterface
        public void onConnected() {
            EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.MyConnectionListener.1
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (EMClient.this.connectionListeners) {
                        try {
                            Iterator it = EMClient.this.connectionListeners.iterator();
                            while (it.hasNext()) {
                                ((EMConnectionListener) it.next()).onConnected();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAConnectionListener, com.hyphenate.chat.adapter.EMAConnectionListenerInterface
        public void onDisconnected(final int i) {
            EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.MyConnectionListener.2
                /* JADX WARN: Can't wrap try/catch for region: R(9:33|4|(1:6)(7:10|(1:18)|31|20|(2:23|21)|35|27)|7|31|20|(1:21)|35|27) */
                /* JADX WARN: Code restructure failed: missing block: B:25:0x0053, code lost:
                
                    r1 = move-exception;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
                
                    r1.printStackTrace();
                 */
                /* JADX WARN: Removed duplicated region for block: B:23:0x0047 A[Catch: all -> 0x001e, Exception -> 0x0053, LOOP:0: B:21:0x0041->B:23:0x0047, LOOP_END, TRY_LEAVE, TryCatch #0 {Exception -> 0x0053, blocks: (B:20:0x0035, B:21:0x0041, B:23:0x0047), top: B:31:0x0035, outer: #1 }] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void run() {
                    /*
                        r4 = this;
                        com.hyphenate.chat.EMClient$MyConnectionListener r0 = com.hyphenate.chat.EMClient.MyConnectionListener.this
                        com.hyphenate.chat.EMClient r0 = com.hyphenate.chat.EMClient.this
                        java.util.List r0 = com.hyphenate.chat.EMClient.access$400(r0)
                        monitor-enter(r0)
                        int r1 = r2     // Catch: java.lang.Throwable -> L1e
                        r2 = 207(0xcf, float:2.9E-43)
                        if (r1 != r2) goto L20
                        com.hyphenate.chat.EMSessionManager r1 = com.hyphenate.chat.EMSessionManager.getInstance()     // Catch: java.lang.Throwable -> L1e
                        r1.clearLastLoginUser()     // Catch: java.lang.Throwable -> L1e
                        com.hyphenate.chat.EMSessionManager r1 = com.hyphenate.chat.EMSessionManager.getInstance()     // Catch: java.lang.Throwable -> L1e
                    L1a:
                        r1.clearLastLoginToken()     // Catch: java.lang.Throwable -> L1e
                        goto L35
                    L1e:
                        r1 = move-exception
                        goto L59
                    L20:
                        r2 = 206(0xce, float:2.89E-43)
                        if (r1 == r2) goto L30
                        r2 = 305(0x131, float:4.27E-43)
                        if (r1 == r2) goto L30
                        r2 = 216(0xd8, float:3.03E-43)
                        if (r1 == r2) goto L30
                        r2 = 217(0xd9, float:3.04E-43)
                        if (r1 != r2) goto L35
                    L30:
                        com.hyphenate.chat.EMSessionManager r1 = com.hyphenate.chat.EMSessionManager.getInstance()     // Catch: java.lang.Throwable -> L1e
                        goto L1a
                    L35:
                        com.hyphenate.chat.EMClient$MyConnectionListener r1 = com.hyphenate.chat.EMClient.MyConnectionListener.this     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L53
                        com.hyphenate.chat.EMClient r1 = com.hyphenate.chat.EMClient.this     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L53
                        java.util.List r1 = com.hyphenate.chat.EMClient.access$400(r1)     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L53
                        java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L53
                    L41:
                        boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L53
                        if (r2 == 0) goto L57
                        java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L53
                        com.hyphenate.EMConnectionListener r2 = (com.hyphenate.EMConnectionListener) r2     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L53
                        int r3 = r2     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L53
                        r2.onDisconnected(r3)     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L53
                        goto L41
                    L53:
                        r1 = move-exception
                        r1.printStackTrace()     // Catch: java.lang.Throwable -> L1e
                    L57:
                        monitor-exit(r0)     // Catch: java.lang.Throwable -> L1e
                        return
                    L59:
                        monitor-exit(r0)     // Catch: java.lang.Throwable -> L1e
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.hyphenate.chat.EMClient.MyConnectionListener.AnonymousClass2.run():void");
                }
            });
        }
    }

    public class MyMultiDeviceListener extends EMAMultiDeviceListener {
        public MyMultiDeviceListener() {
        }

        @Override // com.hyphenate.chat.adapter.EMAMultiDeviceListener, com.hyphenate.chat.adapter.EMAMultiDeviceListenerInterface
        public void onContactEvent(final int i, final String str, final String str2) {
            EMLog.d(EMClient.TAG, "onContactEvent:" + i + " target:" + str + " ext:" + str2);
            EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.MyMultiDeviceListener.1
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (EMClient.this.multiDeviceListeners) {
                        try {
                            Iterator it = EMClient.this.multiDeviceListeners.iterator();
                            while (it.hasNext()) {
                                ((EMMultiDeviceListener) it.next()).onContactEvent(i, str, str2);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAMultiDeviceListener, com.hyphenate.chat.adapter.EMAMultiDeviceListenerInterface
        public void onGroupEvent(final int i, final String str, final List<String> list) {
            EMLog.d(EMClient.TAG, "onGroupEvent:" + i + " target:" + str + " usernames:" + list);
            EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.MyMultiDeviceListener.2
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (EMClient.this.multiDeviceListeners) {
                        try {
                            Iterator it = EMClient.this.multiDeviceListeners.iterator();
                            while (it.hasNext()) {
                                ((EMMultiDeviceListener) it.next()).onGroupEvent(i, str, list);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            });
        }
    }

    private EMClient() {
    }

    private boolean _loadLibrary(String str) {
        return _loadLibrary(str, true);
    }

    public static /* synthetic */ int access$1008(EMClient eMClient) {
        int i = eMClient.activitySize;
        eMClient.activitySize = i + 1;
        return i;
    }

    public static /* synthetic */ int access$1010(EMClient eMClient) {
        int i = eMClient.activitySize;
        eMClient.activitySize = i - 1;
        return i;
    }

    public static /* synthetic */ EMAChatClient.EMANetwork access$800(EMClient eMClient) {
        return eMClient.currentNetworkType;
    }

    public static /* synthetic */ EMAChatClient.EMANetwork access$802(EMClient eMClient, EMAChatClient.EMANetwork eMANetwork) {
        eMClient.currentNetworkType = eMANetwork;
        return eMANetwork;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkLogout(CheckResultListener checkResultListener) {
        if (!isLoggedInBefore()) {
            logout();
            notifyCheckResult(checkResultListener, 5, 0, "");
        }
        this.duringChecking = false;
    }

    public static EMClient getInstance() {
        if (instance == null) {
            instance = new EMClient();
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getLocationString(boolean z) throws JSONException {
        JSONObject deviceInfo = !z ? getDeviceInfo() : new JSONObject();
        LocationManager locationManager = (LocationManager) this.mContext.getSystemService("location");
        Location lastKnownLocation = null;
        try {
            lastKnownLocation = locationManager.getLastKnownLocation("network");
            if (lastKnownLocation == null) {
                lastKnownLocation = locationManager.getLastKnownLocation("gps");
            }
        } catch (Exception e) {
            EMLog.d(TAG, e.getMessage());
        }
        if (lastKnownLocation != null) {
            try {
                if (lastKnownLocation.getLongitude() != 0.0d && lastKnownLocation.getLatitude() != 0.0d) {
                    deviceInfo.put("lon", lastKnownLocation.getLongitude()).put(MessageEncoder.ATTR_LATITUDE, lastKnownLocation.getLatitude());
                }
            } catch (JSONException unused) {
            }
        }
        deviceInfo.put("wifissid", NetUtils.getWiFiSSID(this.mContext));
        return deviceInfo.toString();
    }

    private void handleError(EMAError eMAError) throws HyphenateException {
        if (eMAError.errCode() != 0) {
            throw new HyphenateException(eMAError);
        }
    }

    private void initManagers() {
        EMHttpClient.getInstance().onInit(this.mChatConfigPrivate);
        chatManager();
        contactManager();
        groupManager();
        chatroomManager();
        setNatvieNetworkCallback();
    }

    private void loadLibrary() {
        if (libraryLoaded) {
            return;
        }
        _loadLibrary("sqlite");
        yr1.a(this.mContext, "hyphenate");
        libraryLoaded = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyCheckResult(CheckResultListener checkResultListener, @EMCheckType.CheckType int i, int i2, String str) {
        if (checkResultListener == null) {
            return;
        }
        checkResultListener.onResult(i, i2, str);
    }

    @TargetApi(14)
    private void registerActivityLifecycleCallbacks() {
        if (Utils.isSdk14()) {
            ((Application) this.mContext).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.hyphenate.chat.EMClient.12
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                    EMClient.access$1008(EMClient.this);
                    if (EMClient.this.activitySize != 1 || EMClient.this.appStateListener == null) {
                        return;
                    }
                    EMClient.this.appStateListener.onForeground();
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                    if (EMClient.this.activitySize > 0) {
                        EMClient.access$1010(EMClient.this);
                    }
                    if (EMClient.this.activitySize != 0 || EMClient.this.appStateListener == null) {
                        return;
                    }
                    EMClient.this.appStateListener.onBackground();
                }
            });
        }
    }

    public void _login(final String str, final String str2, final EMCallBack eMCallBack, final boolean z, final boolean z2) {
        if (getChatConfigPrivate() == null || !this.sdkInited) {
            eMCallBack.onError(1, "");
            return;
        }
        EMLog.e(TAG, "emchat manager login in process:" + Process.myPid());
        execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.7
            @Override // java.lang.Runnable
            public void run() {
                EMLog.e(EMClient.TAG, "emchat manager login in process:" + Process.myPid() + " threadName:" + Thread.currentThread().getName() + " ID:" + Thread.currentThread().getId());
                if (str == null) {
                    eMCallBack.onError(101, "Invalid user name");
                    return;
                }
                EMAError eMAError = new EMAError();
                EMClient.this.emaObject.login(str, str2, z, z2, eMAError);
                if (eMAError.errCode() == 0) {
                    EMSessionManager.getInstance().setLastLoginUser(str);
                    EMAError eMAError2 = new EMAError();
                    if (eMAError2.errCode() == 0) {
                        if (EMClient.this.mChatConfigPrivate.H() || z2) {
                            EMSessionManager.getInstance().setLastLoginToken(EMClient.this.emaObject.getUserToken(false, eMAError2));
                            EMSessionManager.getInstance().setLastLoginWithToken(true);
                            EMSessionManager.getInstance().clearLastLoginPwd();
                        } else {
                            EMSessionManager.getInstance().setLastLoginPwd(str2);
                            EMSessionManager.getInstance().setLastLoginWithToken(false);
                            EMSessionManager.getInstance().clearLastLoginToken();
                        }
                    }
                    EMClient.this.onNewLogin();
                    EMPushHelper.getInstance().register();
                    eMCallBack.onSuccess();
                } else {
                    eMCallBack.onError(eMAError.errCode(), eMAError.errMsg());
                }
                if (eMAError.errCode() == 0) {
                    if (EMClient.this.getOptions().isEnableStatistics()) {
                        EMClient eMClient = EMClient.this;
                        eMClient.setPresence(eMClient.getLocationString(z));
                    } else {
                        EMLog.d(EMClient.TAG, "statistics is not enabled");
                    }
                }
                if (eMAError.errCode() == 202) {
                    EMSessionManager.getInstance().clearLastLoginPwd();
                    EMSessionManager.getInstance().clearLastLoginToken();
                }
            }
        });
    }

    public void addClientListener(EMClientListener eMClientListener) {
        this.clientListeners.add(eMClientListener);
    }

    public void addConnectionListener(final EMConnectionListener eMConnectionListener) {
        if (eMConnectionListener == null) {
            return;
        }
        synchronized (this.connectionListeners) {
            try {
                if (!this.connectionListeners.contains(eMConnectionListener)) {
                    this.connectionListeners.add(eMConnectionListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.5
            @Override // java.lang.Runnable
            public void run() {
                if (EMClient.this.isConnected()) {
                    eMConnectionListener.onConnected();
                } else {
                    eMConnectionListener.onDisconnected(2);
                }
            }
        });
    }

    public void addMultiDeviceListener(EMMultiDeviceListener eMMultiDeviceListener) {
        this.multiDeviceListeners.add(eMMultiDeviceListener);
    }

    public EMCallManager callManager() {
        if (this.callManager == null) {
            this.callManager = new EMCallManager(this, this.emaObject.getCallManager());
        }
        return this.callManager;
    }

    public void changeAppkey(String str) throws HyphenateException {
        EMAError eMAErrorChangeAppkey = this.emaObject.changeAppkey(str);
        if (eMAErrorChangeAppkey.errCode() == 0) {
            getOptions().updatePath(str);
        }
        handleError(eMAErrorChangeAppkey);
    }

    public EMChatManager chatManager() {
        if (this.chatManager == null) {
            this.chatManager = new EMChatManager(this, this.emaObject.getChatManager());
        }
        return this.chatManager;
    }

    public EMChatRoomManager chatroomManager() {
        if (this.chatroomManager == null) {
            this.chatroomManager = new EMChatRoomManager(this, this.emaObject.getChatRoomManager());
        }
        return this.chatroomManager;
    }

    public void check(final String str, final String str2, final CheckResultListener checkResultListener) {
        if (this.duringChecking) {
            EMLog.i("EMServiceChecker", "During service checking, please hold on...");
            return;
        }
        this.duringChecking = true;
        if (isLoggedInBefore()) {
            str = getCurrentUser();
            str2 = EMSessionManager.getInstance().getLastLoginPwd();
        }
        new Thread(new Runnable() { // from class: com.hyphenate.chat.EMClient.14
            @Override // java.lang.Runnable
            public void run() {
                EMClient.this.emaObject.check(str, str2, new EMAChatClient.CheckResultListener() { // from class: com.hyphenate.chat.EMClient.14.1
                    @Override // com.hyphenate.chat.adapter.EMAChatClient.CheckResultListener
                    public void onResult(int i, int i2, String str3) {
                        EMLog.i("EMServiceChecker", "type: " + i + ", result: " + i2 + ", desc: " + str3);
                        AnonymousClass14 anonymousClass14 = AnonymousClass14.this;
                        EMClient.this.notifyCheckResult(checkResultListener, i, i2, str3);
                        if (i2 != 0) {
                            EMClient.this.duringChecking = false;
                        } else if (i == 3) {
                            AnonymousClass14 anonymousClass142 = AnonymousClass14.this;
                            EMClient.this.checkLogout(checkResultListener);
                        }
                    }
                });
            }
        }).start();
    }

    public String compressLogs() throws HyphenateException {
        EMAError eMAError = new EMAError();
        String strCompressLogs = this.emaObject.compressLogs(eMAError);
        handleError(eMAError);
        return strCompressLogs;
    }

    public EMConferenceManager conferenceManager() {
        if (this.conferenceManager == null) {
            this.conferenceManager = new EMConferenceManager(this.emaObject.getCallManager());
        }
        return this.conferenceManager;
    }

    public EMContactManager contactManager() {
        if (this.contactManager == null) {
            this.contactManager = new EMContactManager(this, this.emaObject.getContactManager());
        }
        return this.contactManager;
    }

    public void createAccount(String str, String str2) throws HyphenateException {
        String lowerCase = str.toLowerCase();
        if (!Pattern.compile("^[a-zA-Z0-9_-]+$").matcher(lowerCase).find()) {
            throw new HyphenateException(205, "illegal user name");
        }
        handleError(this.emaObject.createAccount(lowerCase, str2));
    }

    public void disconnect() {
        EMLog.d(TAG, "disconnect");
        this.emaObject.disconnect();
    }

    public void execute(Runnable runnable) {
        this.executor.execute(runnable);
    }

    public void executeOnMainQueue(Runnable runnable) {
        this.mainQueue.submit(runnable);
    }

    public void executeOnSendQueue(Runnable runnable) {
        this.sendQueue.submit(runnable);
    }

    public void forceReconnect() {
        EMLog.d(TAG, "forceReconnect");
        disconnect();
        reconnect();
    }

    public String getAccessToken() {
        return getChatConfigPrivate().n();
    }

    public EMChatConfigPrivate getChatConfigPrivate() {
        return this.mChatConfigPrivate;
    }

    public Context getContext() {
        return this.mContext;
    }

    public CryptoUtils getCryptoUtils() {
        return this.cryptoUtils;
    }

    public synchronized String getCurrentUser() {
        if (EMSessionManager.getInstance().currentUser != null && EMSessionManager.getInstance().currentUser.username != null && !EMSessionManager.getInstance().currentUser.username.equals("")) {
            return EMSessionManager.getInstance().currentUser.username;
        }
        return EMSessionManager.getInstance().getLastLoginUser();
    }

    public JSONObject getDeviceInfo() throws JSONException {
        int i;
        double d;
        int i2;
        JSONObject jSONObject = new JSONObject();
        WindowManager windowManager = (WindowManager) this.mContext.getSystemService("window");
        int i3 = 0;
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            i2 = displayMetrics.widthPixels;
            try {
                i3 = displayMetrics.heightPixels;
                d = displayMetrics.densityDpi;
            } catch (Exception e) {
                e = e;
                int i4 = i3;
                i3 = i2;
                i = i4;
                EMLog.d(TAG, e.getMessage());
                d = 0.0d;
                int i5 = i3;
                i3 = i;
                i2 = i5;
                String string = new DeviceUuidFactory(this.mContext).getDeviceUuid().toString();
                String string2 = Settings.Secure.getString(this.mContext.getContentResolver(), "android_id");
                jSONObject.put("deviceid", string);
                jSONObject.put("android-id", string2);
                jSONObject.put("app-id", this.mContext.getPackageName());
                jSONObject.put("hid", getInstance().getCurrentUser());
                jSONObject.put("os", "android");
                jSONObject.put("os-version", Build.VERSION.RELEASE);
                jSONObject.put("manufacturer", Build.MANUFACTURER);
                jSONObject.put("model", Build.MODEL);
                jSONObject.put("width", i2);
                jSONObject.put("height", i3);
                jSONObject.put("dpi", d);
                return jSONObject;
            }
        } catch (Exception e2) {
            e = e2;
            i = 0;
        }
        String string3 = new DeviceUuidFactory(this.mContext).getDeviceUuid().toString();
        String string22 = Settings.Secure.getString(this.mContext.getContentResolver(), "android_id");
        try {
            jSONObject.put("deviceid", string3);
            jSONObject.put("android-id", string22);
            jSONObject.put("app-id", this.mContext.getPackageName());
            jSONObject.put("hid", getInstance().getCurrentUser());
            jSONObject.put("os", "android");
            jSONObject.put("os-version", Build.VERSION.RELEASE);
            jSONObject.put("manufacturer", Build.MANUFACTURER);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("width", i2);
            jSONObject.put("height", i3);
            jSONObject.put("dpi", d);
        } catch (JSONException e3) {
            EMLog.d(TAG, e3.getMessage());
        }
        return jSONObject;
    }

    public EMEncryptProvider getEncryptProvider() {
        if (this.encryptProvider == null) {
            EMLog.d(TAG, "encrypt provider is not set, create default");
            this.encryptProvider = new EMEncryptProvider() { // from class: com.hyphenate.chat.EMClient.10
                @Override // com.hyphenate.chat.EMEncryptProvider
                public byte[] decrypt(byte[] bArr, String str) {
                    try {
                        return EMClient.this.cryptoUtils.decrypt(bArr);
                    } catch (Exception e) {
                        e.printStackTrace();
                        return bArr;
                    }
                }

                @Override // com.hyphenate.chat.EMEncryptProvider
                public byte[] encrypt(byte[] bArr, String str) {
                    try {
                        return EMClient.this.cryptoUtils.encrypt(bArr);
                    } catch (Exception e) {
                        e.printStackTrace();
                        return bArr;
                    }
                }
            };
        }
        return this.encryptProvider;
    }

    public List<EMDeviceInfo> getLoggedInDevicesFromServer(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        List<EMADeviceInfo> loggedInDevicesFromServer = this.emaObject.getLoggedInDevicesFromServer(str, str2, eMAError);
        handleError(eMAError);
        ArrayList arrayList = new ArrayList();
        Iterator<EMADeviceInfo> it = loggedInDevicesFromServer.iterator();
        while (it.hasNext()) {
            arrayList.add(new EMDeviceInfo(it.next()));
        }
        return arrayList;
    }

    public EMOptions getOptions() {
        return this.mChatConfigPrivate.b();
    }

    public List<EMContact> getRobotsFromServer() throws HyphenateException {
        return EMExtraService.getInstance().getRobotsFromServer();
    }

    public void getUserTokenFromServer(final String str, final String str2, final EMValueCallBack<String> eMValueCallBack) {
        execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.6
            @Override // java.lang.Runnable
            public void run() {
                EMAError eMAError = new EMAError();
                String userTokenFromServer = EMClient.this.emaObject.getUserTokenFromServer(str, str2, eMAError);
                if (eMValueCallBack == null) {
                    return;
                }
                if (eMAError.errCode() == 0) {
                    eMValueCallBack.onSuccess(userTokenFromServer);
                } else {
                    eMValueCallBack.onError(eMAError.errCode(), eMAError.errMsg());
                }
            }
        });
    }

    public EMGroupManager groupManager() {
        if (this.groupManager == null) {
            this.groupManager = new EMGroupManager(this, this.emaObject.getGroupManager());
        }
        return this.groupManager;
    }

    public void init(Context context, EMOptions eMOptions) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        EMChatConfigPrivate.a mipushConfig;
        if (this.sdkInited) {
            return;
        }
        final EMTimeTag eMTimeTag = new EMTimeTag();
        eMTimeTag.start();
        this.mContext = context.getApplicationContext();
        this.connManager = (ConnectivityManager) context.getSystemService("connectivity");
        registerActivityLifecycleCallbacks();
        loadLibrary();
        EMChatConfigPrivate eMChatConfigPrivate = new EMChatConfigPrivate();
        this.mChatConfigPrivate = eMChatConfigPrivate;
        eMChatConfigPrivate.a(context, eMOptions);
        eMOptions.setConfig(this.mChatConfigPrivate);
        getChatConfigPrivate().f(new DeviceUuidFactory(getInstance().getContext()).getDeviceUuid().toString());
        getChatConfigPrivate().g(Build.MANUFACTURER + Build.MODEL);
        EMPushConfig pushConfig = eMOptions.getPushConfig();
        if (pushConfig == null) {
            pushConfig = new EMPushConfig.Builder(this.mContext).build();
        }
        EMPushConfig.Builder builder = new EMPushConfig.Builder(this.mContext, pushConfig);
        if (TextUtils.isEmpty(pushConfig.getFcmSenderId())) {
            builder.enableFCM(eMOptions.getFCMNumber());
        }
        if ((TextUtils.isEmpty(pushConfig.getMiAppId()) || TextUtils.isEmpty(pushConfig.getMiAppKey())) && (mipushConfig = eMOptions.getMipushConfig()) != null) {
            builder.enableMiPush(mipushConfig.a, mipushConfig.b);
        }
        EMPushHelper.getInstance().init(context, builder.build());
        this.emaObject = EMAChatClient.create(this.mChatConfigPrivate.a);
        MyConnectionListener myConnectionListener = new MyConnectionListener();
        this.connectionListener = myConnectionListener;
        this.emaObject.addConnectionListener(myConnectionListener);
        MyMultiDeviceListener myMultiDeviceListener = new MyMultiDeviceListener();
        this.multiDeviceListenerImpl = myMultiDeviceListener;
        this.emaObject.addMultiDeviceListener(myMultiDeviceListener);
        this.executor = Executors.newCachedThreadPool();
        this.cryptoUtils.init(1);
        initManagers();
        final String lastLoginUser = EMSessionManager.getInstance().getLastLoginUser();
        EMLog.e(TAG, "is autoLogin : " + eMOptions.getAutoLogin());
        EMLog.e(TAG, "lastLoginUser : " + lastLoginUser);
        EMLog.e(TAG, "hyphenate SDK is initialized with version : " + getChatConfigPrivate().e());
        this.wakeLock = ((PowerManager) this.mContext.getSystemService("power")).newWakeLock(1, "emclient");
        a.a().a(context);
        this.sdkInited = true;
        if (eMOptions.getAutoLogin() && isLoggedInBefore()) {
            final String lastLoginToken = EMSessionManager.getInstance().getLastLoginToken();
            final String lastLoginPwd = EMSessionManager.getInstance().getLastLoginPwd();
            EMSessionManager.getInstance().currentUser = new EMContact(lastLoginUser);
            final EMCallBack eMCallBack = new EMCallBack() { // from class: com.hyphenate.chat.EMClient.1
                @Override // com.hyphenate.EMCallBack
                public void onError(int i, String str) {
                    eMTimeTag.stop();
                    EMLog.d(EMClient.TAG, "[Collector][sdk init]init time is : " + eMTimeTag.timeStr());
                }

                @Override // com.hyphenate.EMCallBack
                public void onProgress(int i, String str) {
                }

                @Override // com.hyphenate.EMCallBack
                public void onSuccess() {
                    EMSessionManager.getInstance().currentUser = new EMContact(lastLoginUser);
                    eMTimeTag.stop();
                    EMLog.d(EMClient.TAG, "[Collector][sdk init]init time is : " + eMTimeTag.timeStr());
                }
            };
            execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.2
                @Override // java.lang.Runnable
                public void run() {
                    EMClient.this.getChatConfigPrivate().b(lastLoginUser);
                    EMClient.this.groupManager().loadAllGroups();
                    EMClient.this.chatManager().loadAllConversationsFromDB();
                    EMClient.this._login(lastLoginUser, EMSessionManager.getInstance().isLastLoginWithToken() ? lastLoginToken : lastLoginPwd, eMCallBack, true, EMSessionManager.getInstance().isLastLoginWithToken());
                }
            });
            return;
        }
        eMTimeTag.stop();
        EMLog.d(TAG, "[Collector][sdk init]init time is : " + eMTimeTag.timeStr());
    }

    public boolean isConnected() {
        return this.emaObject.isConnected();
    }

    public boolean isFCMAvailable() {
        return EMPushHelper.getInstance().getPushType() == EMPushType.FCM;
    }

    public boolean isLoggedInBefore() {
        EMSessionManager eMSessionManager = EMSessionManager.getInstance();
        String lastLoginUser = eMSessionManager.getLastLoginUser();
        String lastLoginPwd = eMSessionManager.getLastLoginPwd();
        String lastLoginToken = eMSessionManager.getLastLoginToken();
        if (lastLoginUser == null || lastLoginUser.isEmpty()) {
            return false;
        }
        if (lastLoginPwd == null || lastLoginPwd.isEmpty()) {
            return (lastLoginToken == null || lastLoginToken.isEmpty()) ? false : true;
        }
        return true;
    }

    public void kickAllDevices(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.kickAllDevices(str, str2, eMAError);
        handleError(eMAError);
    }

    public void kickDevice(String str, String str2, String str3) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.kickDevice(str, str2, str3, eMAError);
        handleError(eMAError);
    }

    public void login(String str, String str2, EMCallBack eMCallBack) throws IllegalArgumentException {
        if (eMCallBack == null) {
            throw new IllegalArgumentException("callback is null!");
        }
        if (str == null || str2 == null || str.equals("") || str2.equals("")) {
            throw new IllegalArgumentException("username or password is null or empty!");
        }
        if (TextUtils.isEmpty(getChatConfigPrivate().l())) {
            throw new IllegalArgumentException("please setup your appkey either in AndroidManifest.xml or through the EMOptions");
        }
        if (this.sdkInited) {
            _login(str.toLowerCase(), str2, eMCallBack, false, false);
        } else {
            eMCallBack.onError(1, "sdk not initialized");
        }
    }

    public void loginWithToken(String str, String str2, EMCallBack eMCallBack) {
        if (TextUtils.isEmpty(getChatConfigPrivate().l())) {
            throw new RuntimeException("please setup your appkey either in AndroidManifest.xml or through the EMOptions");
        }
        if (eMCallBack == null) {
            throw new IllegalArgumentException("callback is null!");
        }
        if (str == null || str2 == null || str.equals("") || str2.equals("")) {
            throw new IllegalArgumentException("username or password is null or empty!");
        }
        if (this.sdkInited) {
            _login(str.toLowerCase(), str2, eMCallBack, false, true);
        } else {
            eMCallBack.onError(1, "sdk not initialized");
        }
    }

    public int logout(boolean z) {
        if (this.emaObject.isLogout()) {
            EMPushHelper.getInstance().unregister(false);
            EMLog.e(TAG, "already logout, skip unbind token");
        } else if (!EMPushHelper.getInstance().unregister(z)) {
            return 212;
        }
        logout();
        return 0;
    }

    public void onNetworkChanged() {
        try {
            if (!NetUtils.isWifiConnected(this.mContext) && !NetUtils.isOthersConnected(this.mContext)) {
                if (NetUtils.isMobileConnected(this.mContext)) {
                    EMLog.d(TAG, "has mobile connection");
                    EMAChatClient.EMANetwork eMANetwork = EMAChatClient.EMANetwork.NETWORK_MOBILE;
                    this.currentNetworkType = eMANetwork;
                    this.emaObject.onNetworkChanged(eMANetwork);
                    return;
                }
                if (NetUtils.isEthernetConnected(this.mContext)) {
                    EMLog.d(TAG, "has ethernet connection");
                    EMAChatClient.EMANetwork eMANetwork2 = EMAChatClient.EMANetwork.NETWORK_CABLE;
                    this.currentNetworkType = eMANetwork2;
                    this.emaObject.onNetworkChanged(eMANetwork2);
                    return;
                }
                EMAChatClient.EMANetwork eMANetwork3 = EMAChatClient.EMANetwork.NETWORK_NONE;
                this.currentNetworkType = eMANetwork3;
                EMLog.d(TAG, "no data connection");
                this.emaObject.onNetworkChanged(eMANetwork3);
                return;
            }
            EMLog.d(TAG, "has wifi connection");
            EMAChatClient.EMANetwork eMANetwork4 = EMAChatClient.EMANetwork.NETWORK_WIFI;
            this.currentNetworkType = eMANetwork4;
            this.emaObject.onNetworkChanged(eMANetwork4);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onNewLogin() {
        EMLog.d(TAG, "on new login created");
        String lastLoginUser = EMSessionManager.getInstance().getLastLoginUser();
        PathUtil.getInstance().initDirs(getChatConfigPrivate().l(), lastLoginUser, this.mContext);
        EMDBManager.a(lastLoginUser, this.mChatConfigPrivate);
        EMDBManager.a().a(new EMDBManager.a() { // from class: com.hyphenate.chat.EMClient.8
            @Override // com.hyphenate.chat.core.EMDBManager.a
            public void onMigrationFinish(final boolean z) {
                EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (EMClient.this.clientListeners != null) {
                            synchronized (EMClient.this.clientListeners) {
                                try {
                                    Iterator it = EMClient.this.clientListeners.iterator();
                                    while (it.hasNext()) {
                                        ((EMClientListener) it.next()).onMigrate2x(z);
                                    }
                                } finally {
                                }
                            }
                        }
                    }
                });
            }
        });
        EMDBManager.a().c();
        EMAdvanceDebugManager.a().a(this.mChatConfigPrivate);
        this.mContext.registerReceiver(this.connectivityBroadcastReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        if (this.smartHeartbeat == null) {
            this.smartHeartbeat = EMSmartHeartBeat.create(this.mContext);
        }
        if (getChatConfigPrivate().a.hasHeartBeatCustomizedParams()) {
            this.smartHeartbeat.setCustomizedParams(getChatConfigPrivate().a.getWifiHeartBeatCustomizedParams(), getChatConfigPrivate().a.getMobileHeartBeatCustomizedParams());
        }
        this.smartHeartbeat.onInit();
        if (getOptions().getFixedInterval() != -1) {
            this.smartHeartbeat.setFixedInterval(getOptions().getFixedInterval());
        }
    }

    public EMPushManager pushManager() {
        if (this.pushManager == null) {
            this.pushManager = new EMPushManager(this, this.emaObject.getPushMnager());
        }
        return this.pushManager;
    }

    public void reconnect() {
        EMLog.d(TAG, "reconnect");
        this.wakeLock.acquire();
        this.emaObject.reconnect();
        if (this.wakeLock.isHeld()) {
            this.wakeLock.release();
        }
    }

    public void removeClientListener(EMClientListener eMClientListener) {
        this.clientListeners.remove(eMClientListener);
    }

    public void removeConnectionListener(EMConnectionListener eMConnectionListener) {
        if (eMConnectionListener == null) {
            return;
        }
        synchronized (this.connectionListeners) {
            this.connectionListeners.remove(eMConnectionListener);
        }
    }

    public void removeMultiDeviceListener(EMMultiDeviceListener eMMultiDeviceListener) {
        this.multiDeviceListeners.remove(eMMultiDeviceListener);
    }

    public EMARTCConfigManager rtcConfigManager() {
        return this.emaObject.getRtcconfigManager();
    }

    public void sendFCMTokenToServer(String str) {
        EMLog.i(TAG, "sendFCMTokenToServer: " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!str.equals(EMPushHelper.getInstance().getFCMPushToken())) {
            EMPushHelper.getInstance().setFCMPushToken(str);
        }
        if (TextUtils.isEmpty(getCurrentUser())) {
            EMLog.i(TAG, "No user login currently, stop upload the token.");
            return;
        }
        EMPushType pushType = EMPushHelper.getInstance().getPushType();
        EMLog.i(TAG, "pushType: " + pushType);
        if (pushType == EMPushType.FCM) {
            EMPushHelper.getInstance().onReceiveToken(pushType, str);
        }
    }

    public void sendHMSPushTokenToServer(String str) {
        EMPushType pushType = EMPushHelper.getInstance().getPushType();
        EMPushType eMPushType = EMPushType.HMSPUSH;
        if (pushType == eMPushType) {
            EMPushHelper.getInstance().onReceiveToken(eMPushType, str);
        }
    }

    public boolean sendPing(boolean z, long j) {
        return this.emaObject.sendPing(z, j);
    }

    public void setAppStateListener(AppStateListener appStateListener) {
        this.appStateListener = appStateListener;
    }

    public void setDebugMode(boolean z) {
        String strE;
        if (this.sdkInited && (strE = EMAdvanceDebugManager.a().e()) != null) {
            z = Boolean.parseBoolean(strE);
        }
        EMLog.debugMode = z;
        getChatConfigPrivate().c(z);
    }

    public void setEncryptProvider(EMEncryptProvider eMEncryptProvider) {
        this.encryptProvider = eMEncryptProvider;
    }

    public void setNatvieNetworkCallback() {
        this.mChatConfigPrivate.a.setNetCallback(new EMANetCallback() { // from class: com.hyphenate.chat.EMClient.9
            /* JADX WARN: Removed duplicated region for block: B:4:0x000c  */
            @Override // com.hyphenate.chat.adapter.EMANetCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public int getNetState() {
                /*
                    r1 = this;
                    com.hyphenate.chat.EMClient r0 = com.hyphenate.chat.EMClient.this
                    android.content.Context r0 = com.hyphenate.chat.EMClient.access$600(r0)
                    boolean r0 = com.hyphenate.util.NetUtils.hasDataConnection(r0)
                    if (r0 != 0) goto L13
                Lc:
                    com.hyphenate.chat.adapter.EMAChatClient$EMANetwork r0 = com.hyphenate.chat.adapter.EMAChatClient.EMANetwork.NETWORK_NONE
                Le:
                    int r0 = r0.ordinal()
                    return r0
                L13:
                    com.hyphenate.chat.EMClient r0 = com.hyphenate.chat.EMClient.this
                    android.content.Context r0 = com.hyphenate.chat.EMClient.access$600(r0)
                    boolean r0 = com.hyphenate.util.NetUtils.isWifiConnected(r0)
                    if (r0 != 0) goto L4a
                    com.hyphenate.chat.EMClient r0 = com.hyphenate.chat.EMClient.this
                    android.content.Context r0 = com.hyphenate.chat.EMClient.access$600(r0)
                    boolean r0 = com.hyphenate.util.NetUtils.isOthersConnected(r0)
                    if (r0 == 0) goto L2c
                    goto L4a
                L2c:
                    com.hyphenate.chat.EMClient r0 = com.hyphenate.chat.EMClient.this
                    android.content.Context r0 = com.hyphenate.chat.EMClient.access$600(r0)
                    boolean r0 = com.hyphenate.util.NetUtils.isMobileConnected(r0)
                    if (r0 == 0) goto L3b
                    com.hyphenate.chat.adapter.EMAChatClient$EMANetwork r0 = com.hyphenate.chat.adapter.EMAChatClient.EMANetwork.NETWORK_MOBILE
                    goto Le
                L3b:
                    com.hyphenate.chat.EMClient r0 = com.hyphenate.chat.EMClient.this
                    android.content.Context r0 = com.hyphenate.chat.EMClient.access$600(r0)
                    boolean r0 = com.hyphenate.util.NetUtils.isEthernetConnected(r0)
                    if (r0 == 0) goto Lc
                    com.hyphenate.chat.adapter.EMAChatClient$EMANetwork r0 = com.hyphenate.chat.adapter.EMAChatClient.EMANetwork.NETWORK_CABLE
                    goto Le
                L4a:
                    com.hyphenate.chat.adapter.EMAChatClient$EMANetwork r0 = com.hyphenate.chat.adapter.EMAChatClient.EMANetwork.NETWORK_WIFI
                    goto Le
                */
                throw new UnsupportedOperationException("Method not decompiled: com.hyphenate.chat.EMClient.AnonymousClass9.getNetState():int");
            }
        });
    }

    public void setPresence(final String str) {
        execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.13
            @Override // java.lang.Runnable
            public void run() {
                EMClient.this.emaObject.setPresence(str);
            }
        });
    }

    @Deprecated
    public boolean updateCurrentUserNick(String str) throws HyphenateException, IllegalArgumentException {
        return pushManager().updatePushNickname(str);
    }

    public void uploadLog(EMCallBack eMCallBack) {
        chatManager().emaObject.uploadLog();
    }

    private boolean _loadLibrary(String str, boolean z) {
        try {
            yr1.a(this.mContext, str);
            return true;
        } catch (Throwable th) {
            if (!z) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    public void logout() {
        EMLog.d(TAG, " SDK Logout");
        try {
            BroadcastReceiver broadcastReceiver = this.connectivityBroadcastReceiver;
            if (broadcastReceiver != null) {
                this.mContext.unregisterReceiver(broadcastReceiver);
            }
        } catch (Exception unused) {
        }
        EMSessionManager.getInstance().clearLastLoginUser();
        EMSessionManager.getInstance().clearLastLoginToken();
        EMSmartHeartBeat eMSmartHeartBeat = this.smartHeartbeat;
        if (eMSmartHeartBeat != null) {
            eMSmartHeartBeat.stop();
        }
        if (this.wakeLock.isHeld()) {
            this.wakeLock.release();
        }
        EMAChatClient eMAChatClient = this.emaObject;
        if (eMAChatClient != null) {
            eMAChatClient.logout();
        }
        EMChatManager eMChatManager = this.chatManager;
        if (eMChatManager != null) {
            eMChatManager.onLogout();
        }
        EMGroupManager eMGroupManager = this.groupManager;
        if (eMGroupManager != null) {
            eMGroupManager.onLogout();
        }
        EMContactManager eMContactManager = this.contactManager;
        if (eMContactManager != null) {
            eMContactManager.onLogout();
        }
        EMChatRoomManager eMChatRoomManager = this.chatroomManager;
        if (eMChatRoomManager != null) {
            eMChatRoomManager.onLogout();
        }
        try {
            EMAdvanceDebugManager.a().f();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (EMChatConfigPrivate.a()) {
            com.hyphenate.a.a.c();
        }
    }

    public void onNetworkChanged(EMAChatClient.EMANetwork eMANetwork) {
        this.emaObject.onNetworkChanged(eMANetwork);
    }

    @Deprecated
    public void sendHMSPushTokenToServer(String str, String str2) {
        sendHMSPushTokenToServer(str2);
    }

    public void logout(final EMCallBack eMCallBack) {
        Thread thread = new Thread() { // from class: com.hyphenate.chat.EMClient.4
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                EMCallBack eMCallBack2 = eMCallBack;
                if (eMCallBack2 != null) {
                    eMCallBack2.onProgress(0, null);
                }
                EMClient.this.logout();
                EMCallBack eMCallBack3 = eMCallBack;
                if (eMCallBack3 != null) {
                    eMCallBack3.onSuccess();
                }
            }
        };
        thread.setPriority(9);
        thread.start();
    }

    public void logout(final boolean z, final EMCallBack eMCallBack) {
        new Thread() { // from class: com.hyphenate.chat.EMClient.3
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                int iLogout = EMClient.this.logout(z);
                if (iLogout != 0) {
                    EMCallBack eMCallBack2 = eMCallBack;
                    if (eMCallBack2 != null) {
                        eMCallBack2.onError(iLogout, "faild to unbind device token");
                        return;
                    }
                    return;
                }
                EMCallBack eMCallBack3 = eMCallBack;
                if (eMCallBack3 != null) {
                    eMCallBack3.onSuccess();
                }
            }
        }.start();
    }
}

package com.hyphenate.chat.core;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMOptions;
import com.hyphenate.chat.adapter.EMACallback;
import com.hyphenate.chat.adapter.EMAChatConfig;
import com.hyphenate.chat.adapter.message.EMAMessage;
import com.hyphenate.util.EMLog;
import java.io.File;
import java.util.List;

/* loaded from: classes2.dex */
public class EMChatConfigPrivate {
    static final String b = "uuid";
    static final String c = "share-secret";
    static final String d = "entities";
    private static final String f = "conf";
    private static final String g = "EASEMOB_APPKEY";
    private static final String h = "EASEMOB_CHAT_ADDRESS";
    private static final String i = "EASEMOB_CHAT_DOMAIN";
    private static final String j = "EASEMOB_GROUP_DOMAIN";
    private static final String k = "EASEMOB_CHAT_PORT";
    private static final String l = "EASEMOB_API_URL";
    private String n;
    private String p;
    private String q;
    private String r;
    private String s;
    private EMOptions t;
    private String m = null;
    private int o = -1;
    private Context u = null;
    boolean e = false;
    public EMAChatConfig a = new EMAChatConfig();

    public enum EMEnvMode {
        EMSandboxMode,
        EMProductMode,
        EMDevMode
    }

    public enum EMSDKMode {
        EMChatMode,
        EMHelpDeskMode
    }

    @Deprecated
    public static class a {
        public String a;
        public String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    private void I() {
        try {
            String strE = EMAdvanceDebugManager.a().e();
            if (strE != null) {
                EMLog.debugMode = Boolean.parseBoolean(strE);
            }
            if (EMAdvanceDebugManager.a().d() != null) {
                this.m = EMAdvanceDebugManager.a().d();
            }
            String strB = EMAdvanceDebugManager.a().b();
            String strC = EMAdvanceDebugManager.a().c();
            if (strB == null || strC == null) {
                return;
            }
            if (strB.contains(":")) {
                this.o = Integer.valueOf(strB.split(":")[1]).intValue();
                strB = strB.split(":")[0];
            }
            this.n = strB;
            this.p = strC;
            this.e = true;
        } catch (Exception unused) {
        }
    }

    private void J() {
        EMLog.d(f, " APPKEY:" + this.m + " CHATSERVER:" + this.a.getChatAddress());
        StringBuilder sb = new StringBuilder();
        sb.append("STORAGE_URL:");
        sb.append(this.a.getRestServer());
        EMLog.d(f, sb.toString());
        EMLog.d(f, "RTCSERVER: " + this.q);
    }

    public boolean A() {
        return this.a.getUsingHttpsOnly();
    }

    public boolean B() {
        return this.a.getTransferAttachments();
    }

    public boolean C() {
        return this.a.getAutodownloadThumbnail();
    }

    public boolean D() {
        return this.a.getUseRtcConfig();
    }

    public String E() {
        return this.a.getRtcConfigUrl();
    }

    public String F() {
        return this.a.getDownloadPath();
    }

    public String G() {
        return this.a.getDnsUrl();
    }

    public boolean H() {
        return this.a.getUsingSQLCipher();
    }

    public void a(int i2) {
        this.a.setChatPort(i2);
    }

    public EMOptions b() {
        return this.t;
    }

    public EMSDKMode c() {
        return EMSDKMode.EMChatMode;
    }

    public EMEnvMode d() {
        return this.a.getIsSandboxMode() ? EMEnvMode.EMSandboxMode : EMEnvMode.EMProductMode;
    }

    public String e() {
        return EMClient.VERSION;
    }

    public String f() {
        return this.a.getBaseUrl();
    }

    public void g(String str) {
        this.a.setDeviceName(str);
    }

    public void h() {
        this.a.retrieveDNSConfig();
    }

    public void i(boolean z) {
        this.a.setIsChatroomOwnerLeaveAllowed(z);
    }

    public void j(boolean z) {
        this.a.setDeleteMessageAsExitChatRoom(z);
    }

    public String k() {
        return this.a.getRestServer();
    }

    public String l() {
        return this.a.getAppKey();
    }

    public String m() {
        return this.a.getNextAvailableBaseUrl();
    }

    public String n() {
        return this.a.getAccessToken();
    }

    public long o() {
        return this.a.getTokenSaveTime();
    }

    public void p(boolean z) {
        this.a.setUseRtcConfig(z);
    }

    public boolean q() {
        return this.a.getRequireReadAck();
    }

    public boolean r() {
        return this.a.getAutoAccept();
    }

    public boolean s() {
        return this.a.getDeleteMessageAsExitGroup();
    }

    public boolean t() {
        return this.a.getAutoAcceptGroupInvitation();
    }

    public boolean u() {
        return this.a.getIsChatroomOwnerLeaveAllowed();
    }

    public boolean v() {
        return this.a.getDeleteMessageAsExitChatRoom();
    }

    public void w() {
        this.a.reloadAll();
    }

    public boolean x() {
        return this.a.getSortMessageByServerTime();
    }

    public String y() {
        return this.a.getGaoDeDiscoverKey();
    }

    public String z() {
        return this.a.getGaoDeLocationKey();
    }

    public void a(EMCallBack eMCallBack) {
        this.a.uploadLog(new EMACallback(eMCallBack));
    }

    public String b(boolean z) {
        return this.a.getAccessToken(z);
    }

    public void c(String str) {
        this.a.setChatServer(str);
    }

    public void d(String str) {
        this.a.setRestServer(str);
    }

    public void e(String str) {
        this.a.setRtcConfigUrl(str);
    }

    public void f(String str) {
        this.a.setDeviceUuid(str);
    }

    public void g(boolean z) {
        this.a.setDeleteMessageAsExitGroup(z);
    }

    public void h(String str) {
        this.a.setDnsUrl(str);
    }

    public boolean i() {
        return this.a.isEnableDnsConfig();
    }

    public boolean j() {
        return this.a.isGcmEnabled();
    }

    public void k(boolean z) {
        this.a.setSortMessageByServerTime(z);
    }

    public void l(boolean z) {
        this.a.setUseHttps(z);
    }

    public void m(boolean z) {
        this.a.setUsingHttpsOnly(z);
    }

    public void n(boolean z) {
        this.a.setTransferAttachments(z);
    }

    public void o(boolean z) {
        this.a.setAutodownloadThumbnail(z);
    }

    public boolean p() {
        return this.a.getRequireDeliveryAck();
    }

    private void a(EMOptions eMOptions) {
        this.t = eMOptions;
        this.a.setRequireReadAck(eMOptions.getRequireAck());
        this.a.setRequireDeliveryAck(eMOptions.getRequireDeliveryAck());
        this.a.setAutoAccept(eMOptions.getAcceptInvitationAlways());
        this.a.setDeleteMessageAsExitGroup(eMOptions.isDeleteMessagesAsExitGroup());
        this.a.setIsChatroomOwnerLeaveAllowed(eMOptions.isChatroomOwnerLeaveAllowed());
        this.a.setDeleteMessageAsExitChatRoom(eMOptions.isDeleteMessagesAsExitChatRoom());
        this.a.setAutoAcceptGroupInvitation(eMOptions.isAutoAcceptGroupInvitation());
        this.a.enableDnsConfig(eMOptions.getEnableDNSConfig());
        this.a.setSortMessageByServerTime(eMOptions.isSortMessageByServerTime());
        this.a.setUsingHttpsOnly(eMOptions.getUsingHttpsOnly());
        this.a.setTransferAttachments(eMOptions.getAutoTransferMessageAttachments());
        this.a.setAutodownloadThumbnail(eMOptions.getAutodownloadThumbnail());
        this.a.setUseRtcConfig(eMOptions.getUseRtcConfig());
        if (eMOptions.getDnsUrl() != null && !eMOptions.getDnsUrl().isEmpty()) {
            this.a.setDnsUrl(eMOptions.getDnsUrl());
        }
        if (eMOptions.getRestServer() != null && eMOptions.getImServer() != null) {
            this.a.enableDnsConfig(false);
            this.p = eMOptions.getRestServer();
            this.n = eMOptions.getImServer();
            if (eMOptions.getImPort() > 0) {
                this.o = eMOptions.getImPort();
            }
        }
        if (eMOptions.getRtcServer() != null) {
            this.a.enableDnsConfig(false);
            this.q = eMOptions.getRtcServer();
        }
    }

    public void b(List<String> list) {
        this.a.importContacts(list);
    }

    public void c(List<EMAMessage> list) {
        this.a.importMessages(list);
    }

    public void d(boolean z) {
        this.a.setRequireDeliveryAck(z);
    }

    public void e(boolean z) {
        this.a.setRequireReadAck(z);
    }

    public void f(boolean z) {
        this.a.setAutoAccept(z);
    }

    public boolean g() {
        return this.a.useHttps();
    }

    public void h(boolean z) {
        this.a.setAutoAcceptGroupInvitation(z);
    }

    public void a(EMSDKMode eMSDKMode) {
    }

    public boolean b(String str) {
        return this.a.openDatabase(str);
    }

    public void c(boolean z) {
        this.a.setDebugMode(z);
    }

    public void a(String str) {
        String str2;
        Context context = this.u;
        if (context == null) {
            return;
        }
        String absolutePath = context.getFilesDir().getAbsolutePath();
        File externalFilesDir = this.u.getExternalFilesDir(null);
        if (externalFilesDir != null && externalFilesDir.exists() && externalFilesDir.canWrite()) {
            String absolutePath2 = externalFilesDir.getAbsolutePath();
            String strSubstring = absolutePath2.substring(0, absolutePath2.indexOf("/files"));
            String str3 = strSubstring + "/" + str + "/core_log";
            String str4 = strSubstring + "/" + str + "/files";
            new File(str3).mkdirs();
            new File(str4).mkdirs();
            str2 = str4;
            absolutePath = str3;
        } else {
            str2 = absolutePath;
        }
        this.a.setLogPath(absolutePath);
        this.a.setDownloadPath(str2);
    }

    public void a(String str, int i2) {
        this.a.updateConversationUnreadCount(str, i2);
    }

    public void a(String str, int i2, String str2) {
        this.a.importConversation(str, i2, str2);
    }

    public void a(String str, int i2, String str2, String str3, String str4, List<String> list, boolean z, int i3) {
        this.a.importGroup(str, i2, str2, str3, str4, list, z, i3);
    }

    public void a(String str, String str2, String str3, String str4, List<String> list, int i2) {
        this.a.importChatRoom(str, str2, str3, str4, list, i2);
    }

    public void a(List<String> list) {
        this.a.importBlackList(list);
    }

    public void a(boolean z) {
        this.a.enableDnsConfig(z);
    }

    public static boolean a() {
        return false;
    }

    public boolean a(Context context, EMOptions eMOptions) {
        ApplicationInfo applicationInfo;
        String absolutePath = context.getFilesDir().getAbsolutePath();
        this.u = context;
        String appKey = null;
        try {
            applicationInfo = this.u.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException e) {
            EMLog.e(f, e.getMessage());
            EMLog.e(f, "找不到ApplicationInfo");
            applicationInfo = null;
        }
        if (eMOptions != null && !TextUtils.isEmpty(eMOptions.getAppKey())) {
            appKey = eMOptions.getAppKey();
        }
        this.m = appKey;
        if (applicationInfo != null) {
            Bundle bundle = applicationInfo.metaData;
            if (bundle == null) {
                EMLog.w(f, "请确认meta属性写在清单文件里的application节点以内");
            } else {
                String string = bundle.getString(g);
                if (string == null && this.m == null) {
                    System.exit(-1);
                } else if (TextUtils.isEmpty(this.m)) {
                    this.m = string;
                }
                String string2 = bundle.getString(h);
                if (string2 != null) {
                    this.n = string2;
                }
                int i2 = bundle.getInt(k, -1);
                if (i2 != -1) {
                    this.o = i2;
                }
                String string3 = bundle.getString(l);
                if (string3 != null) {
                    this.p = string3;
                }
                String string4 = bundle.getString(i);
                if (string4 != null) {
                    this.r = string4;
                }
                String string5 = bundle.getString(j);
                if (string5 != null) {
                    this.s = string5;
                }
            }
        }
        this.a.init(absolutePath, absolutePath, this.m);
        a(eMOptions);
        I();
        a(this.m);
        EMLog.i(f, "EASEMOB_APPKEY is set to:" + this.m);
        String str = this.n;
        if (str != null && !str.equals("")) {
            this.a.setChatServer(this.n);
        }
        String str2 = this.p;
        if (str2 != null && !str2.equals("")) {
            this.a.setRestServer(this.p);
        }
        String str3 = this.q;
        if (str3 != null && !str3.equals("")) {
            this.a.setRtcServer(this.q);
        }
        String str4 = this.r;
        if (str4 != null && !str4.equals("")) {
            this.a.setChatDomain(this.r);
        }
        String str5 = this.s;
        if (str5 != null && !str5.equals("")) {
            this.a.setGroupDomain(this.s);
        }
        int i3 = this.o;
        if (i3 != -1) {
            this.a.setChatPort(i3);
        }
        if (this.e) {
            this.a.enableDnsConfig(false);
        }
        this.a.setSDKVersion(EMClient.VERSION);
        J();
        return true;
    }
}

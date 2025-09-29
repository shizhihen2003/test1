package com.hyphenate.notification.core;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.text.TextUtils;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.cloud.EMCloudOperationCallback;
import com.hyphenate.cloud.EMHttpClient;
import com.hyphenate.notification.EMNotificationBuilder;
import com.hyphenate.util.EMLog;
import defpackage.mf1;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class a {
    private static final String A = "hyphenate.notification.cancel.";
    private static final String b = "em_custom_notification";
    private static final String c = "em_notification";
    private static final String d = "title";
    private static final String e = "content";
    private static final String f = "icon_url";
    private static final String g = "operation";
    private static final String h = "type";
    private static final String i = "open_url";
    private static final String j = "open_action";
    private static final String k = "channel_id";
    private static final String l = "channel_name";
    private static final String m = "channel_level";
    private static final String n = "id";
    private static final String o = "expires_time";
    private static final String p = "cancel_time";
    private static final String q = "auto_cancel";
    private static final String r = "sound";
    private static final String s = "vibrate";
    private static final String t = "style";
    private static final String u = "big_picture";
    private static final String v = "big_txt";
    private static a x;
    private Context a;
    private AlarmManager y;
    private BroadcastReceiver z;
    private Handler w = new Handler();
    private int B = 1;

    private a() {
    }

    public static a a() {
        if (x == null) {
            x = new a();
        }
        return x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final JSONObject jSONObject, final EMNotificationBuilder.EMNotificationDefaultStyle eMNotificationDefaultStyle, final String str) {
        this.w.post(new Runnable() { // from class: com.hyphenate.notification.core.a.3
            @Override // java.lang.Runnable
            public void run() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
                a.this.a(jSONObject, eMNotificationDefaultStyle, str);
            }
        });
    }

    private void a(int i2, long j2) {
        Intent intent = new Intent(A + EMClient.getInstance().getChatConfigPrivate().l());
        intent.putExtra("notifyId", i2);
        Context context = this.a;
        int i3 = this.B;
        this.B = i3 + 1;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, i3, intent, 0);
        if (this.z == null) {
            this.z = new EMNotificationCancelReceiver();
            this.a.registerReceiver(this.z, new IntentFilter(A + EMClient.getInstance().getChatConfigPrivate().l()));
        }
        this.y.setExactAndAllowWhileIdle(0, j2, broadcast);
    }

    private boolean b(Context context) {
        return mf1.c(context).a();
    }

    public void a(Context context) {
        this.a = context.getApplicationContext();
        this.y = (AlarmManager) context.getSystemService("alarm");
    }

    public void a(EMMessage eMMessage) {
        if (!b(this.a)) {
            a("notification is disabled!");
            return;
        }
        if (eMMessage.getType() == EMMessage.Type.CMD && b.equalsIgnoreCase(((EMCmdMessageBody) eMMessage.getBody()).action())) {
            try {
                JSONObject jSONObjectAttribute = eMMessage.getJSONObjectAttribute(c);
                if (jSONObjectAttribute == null) {
                    a("em_notification is not found");
                } else {
                    a(jSONObjectAttribute);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private void a(String str) {
        EMLog.d(c, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, final EMCallBack eMCallBack) {
        EMHttpClient.getInstance().downloadFile(str, str2, null, new EMCloudOperationCallback() { // from class: com.hyphenate.notification.core.a.2
            @Override // com.hyphenate.cloud.CloudOperationCallback
            public void onError(String str3) {
                EMCallBack eMCallBack2 = eMCallBack;
                if (eMCallBack2 != null) {
                    eMCallBack2.onError(403, str3);
                }
            }

            @Override // com.hyphenate.cloud.CloudOperationCallback
            public void onProgress(int i2) {
            }

            @Override // com.hyphenate.cloud.CloudOperationCallback
            public void onSuccess(String str3) {
                EMCallBack eMCallBack2 = eMCallBack;
                if (eMCallBack2 != null) {
                    eMCallBack2.onSuccess();
                }
            }
        });
    }

    private void a(final JSONObject jSONObject) {
        long jOptLong = jSONObject.optLong(o, 0L);
        if (jOptLong > 0 && System.currentTimeMillis() - jOptLong > 0) {
            a("out of range time");
            return;
        }
        final int iOptInt = jSONObject.optInt(t, 0);
        String strOptString = jSONObject.optString(f, "");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        final String path = new File(this.a.getCacheDir(), UUID.randomUUID().toString() + ".png").getPath();
        a(strOptString, path, new EMCallBack() { // from class: com.hyphenate.notification.core.a.1
            @Override // com.hyphenate.EMCallBack
            public void onError(int i2, String str) {
            }

            @Override // com.hyphenate.EMCallBack
            public void onProgress(int i2, String str) {
            }

            @Override // com.hyphenate.EMCallBack
            public void onSuccess() {
                int i2 = iOptInt;
                if (i2 == 0) {
                    a.this.b(jSONObject, new EMNotificationBuilder.EMNotificationDefaultStyle(), path);
                    return;
                }
                if (i2 == 1) {
                    a.this.b(jSONObject, new EMNotificationBuilder.EMNotificationBigTextStyle().setBigTxt(jSONObject.optString(a.v, "")), path);
                    return;
                }
                if (i2 == 2) {
                    String strOptString2 = jSONObject.optString(a.u, "");
                    if (TextUtils.isEmpty(strOptString2)) {
                        return;
                    }
                    final File file = new File(a.this.a.getCacheDir(), UUID.randomUUID().toString() + ".png");
                    a.this.a(strOptString2, file.getPath(), new EMCallBack() { // from class: com.hyphenate.notification.core.a.1.1
                        @Override // com.hyphenate.EMCallBack
                        public void onError(int i3, String str) {
                        }

                        @Override // com.hyphenate.EMCallBack
                        public void onProgress(int i3, String str) {
                        }

                        @Override // com.hyphenate.EMCallBack
                        public void onSuccess() {
                            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getPath());
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            a.this.b(jSONObject, new EMNotificationBuilder.EMNotificationBigPicStyle().setBigPic(bitmapDecodeFile), path);
                        }
                    });
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(org.json.JSONObject r17, com.hyphenate.notification.EMNotificationBuilder.EMNotificationDefaultStyle r18, java.lang.String r19) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyphenate.notification.core.a.a(org.json.JSONObject, com.hyphenate.notification.EMNotificationBuilder$EMNotificationDefaultStyle, java.lang.String):void");
    }
}

package com.hyphenate.notification;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.text.TextUtils;
import android.widget.RemoteViews;
import defpackage.jr1;
import defpackage.ye1;
import java.lang.ref.SoftReference;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes2.dex */
public class EMNotificationBuilder {
    private Context appContext;
    private String channelId;
    private int channelLevel;
    private String channelName;
    private String content;
    private String formatedDate;
    private PendingIntent fullScreenIntent;
    private SoftReference<Bitmap> iconBitmapRef;
    private PendingIntent pendingIntent;
    private boolean sound;
    private String ticker;
    private String title;
    private boolean vibrate;
    private boolean autoCancel = true;
    private EMNotificationDefaultStyle style = new EMNotificationDefaultStyle();
    private int smallIcon = R.drawable.sym_def_app_icon;

    public static class EMNotificationBigPicStyle extends EMNotificationDefaultStyle {
        private SoftReference<Bitmap> bitmapRef;

        public Bitmap getBigPic() {
            SoftReference<Bitmap> softReference = this.bitmapRef;
            if (softReference == null || softReference.get() == null) {
                return null;
            }
            return this.bitmapRef.get();
        }

        public EMNotificationBigPicStyle setBigPic(Bitmap bitmap) {
            if (bitmap != null) {
                this.bitmapRef = new SoftReference<>(bitmap);
            }
            return this;
        }
    }

    public static class EMNotificationBigTextStyle extends EMNotificationDefaultStyle {
        private String bigTxt;

        public String getBigTxt() {
            return this.bigTxt;
        }

        public EMNotificationBigTextStyle setBigTxt(String str) {
            this.bigTxt = str;
            return this;
        }
    }

    public static class EMNotificationDefaultStyle {
    }

    public EMNotificationBuilder(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context cannot is null");
        }
        this.appContext = context.getApplicationContext();
    }

    private void createNotificationChannel(Context context, boolean z, String str, String str2, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            if (i < 0 || i > 5) {
                i = 3;
            }
            NotificationChannel notificationChannelA = jr1.a(str, str2, i);
            if (z) {
                notificationChannelA.enableVibration(true);
                notificationChannelA.setVibrationPattern(new long[]{100, 200, 300, 400, 500});
            }
            ((NotificationManager) context.getSystemService("notification")).createNotificationChannel(notificationChannelA);
        }
    }

    private RemoteViews getBigRemoteView(Context context, String str, String str2, SoftReference<Bitmap> softReference, String str3, EMNotificationDefaultStyle eMNotificationDefaultStyle) {
        String str4;
        RemoteViews remoteView = getRemoteView(context, str, str2, softReference, str3);
        if (remoteView != null) {
            int identifier = context.getResources().getIdentifier("em_bigview_TextView", "id", context.getPackageName());
            int identifier2 = context.getResources().getIdentifier("em_bigview_imageView", "id", context.getPackageName());
            remoteView.setViewVisibility(identifier, 8);
            remoteView.setViewVisibility(identifier2, 8);
            if (eMNotificationDefaultStyle instanceof EMNotificationBigTextStyle) {
                String bigTxt = ((EMNotificationBigTextStyle) eMNotificationDefaultStyle).getBigTxt();
                if (identifier <= 0) {
                    str4 = "bigTxt id is not exist";
                    printLog(str4);
                    return null;
                }
                remoteView.setViewVisibility(identifier, 0);
                remoteView.setTextViewText(identifier, bigTxt);
                a.a(context).a(remoteView, identifier);
            } else if (eMNotificationDefaultStyle instanceof EMNotificationBigPicStyle) {
                Bitmap bigPic = ((EMNotificationBigPicStyle) eMNotificationDefaultStyle).getBigPic();
                if (identifier2 <= 0) {
                    str4 = "bigPic id is not exist";
                    printLog(str4);
                    return null;
                }
                if (bigPic != null) {
                    remoteView.setImageViewBitmap(identifier2, bigPic);
                    remoteView.setViewVisibility(identifier2, 0);
                } else {
                    remoteView.setViewVisibility(identifier2, 8);
                }
            }
        }
        return remoteView;
    }

    private RemoteViews getRemoteView(Context context, String str, String str2, SoftReference<Bitmap> softReference, String str3) {
        String packageName = context.getPackageName();
        int identifier = context.getResources().getIdentifier("em_simple_notification", "layout", packageName);
        if (identifier <= 0) {
            printLog("layout id is not exist");
            return null;
        }
        int identifier2 = context.getResources().getIdentifier("em_notification_icon", "id", packageName);
        if (identifier2 <= 0) {
            printLog("icon id is not exist");
            return null;
        }
        int identifier3 = context.getResources().getIdentifier("em_notification_title", "id", packageName);
        if (identifier3 <= 0) {
            printLog("title id is not exist");
            return null;
        }
        int identifier4 = context.getResources().getIdentifier("em_notification_content", "id", packageName);
        if (identifier4 <= 0) {
            printLog("content id is not exist");
            return null;
        }
        int identifier5 = context.getResources().getIdentifier("em_notification_date", "id", packageName);
        if (identifier5 <= 0) {
            printLog("date id is not exist");
            return null;
        }
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), identifier);
        remoteViews.setTextViewText(identifier3, str);
        remoteViews.setTextViewText(identifier4, str2);
        if (softReference == null || softReference.get() == null) {
            remoteViews.setViewVisibility(identifier2, 8);
        } else {
            remoteViews.setImageViewBitmap(identifier2, softReference.get());
        }
        remoteViews.setTextViewText(identifier5, str3);
        a.a(context).a(remoteViews, identifier3).b(remoteViews, identifier4).b(remoteViews, identifier5);
        return remoteViews;
    }

    private void printLog(String str) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, ye1] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [int] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.reflect.AccessibleObject, java.lang.reflect.Method] */
    public Notification build() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String str;
        if (this.channelId == null) {
            this.channelId = "chat";
        }
        if (this.channelName == null) {
            this.channelName = "消息";
        }
        createNotificationChannel(this.appContext, this.vibrate, this.channelId, this.channelName, this.channelLevel);
        if (TextUtils.isEmpty(this.formatedDate)) {
            this.formatedDate = new SimpleDateFormat("HH:mm").format(new Date()).toString();
        }
        RemoteViews remoteView = getRemoteView(this.appContext, this.title, this.content, this.iconBitmapRef, this.formatedDate);
        if (remoteView == null) {
            str = "remoteViews create failed!";
        } else {
            RemoteViews bigRemoteView = getBigRemoteView(this.appContext, this.title, this.content, this.iconBitmapRef, this.formatedDate, this.style);
            if (bigRemoteView != null) {
                boolean z = this.sound;
                boolean z2 = this.vibrate;
                ?? r4 = z2 ? 2 : z;
                if (z && z2) {
                    r4 = -1;
                }
                ?? ye1Var = new ye1(this.appContext);
                try {
                    ?? declaredMethod = ye1.class.getDeclaredMethod("g", String.class);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(ye1Var, this.channelId);
                } catch (Exception unused) {
                }
                ye1Var.t(this.smallIcon);
                if (r4 != 0) {
                    ye1Var.m(r4);
                }
                SoftReference<Bitmap> softReference = this.iconBitmapRef;
                if (softReference != null && softReference.get() != null) {
                    ye1Var.p(this.iconBitmapRef.get());
                }
                ye1Var.u(this.ticker).r(this.channelLevel - 3).w(1).e(this.autoCancel).l(remoteView).k(bigRemoteView).j(this.title).i(this.content).h(this.pendingIntent).x(System.currentTimeMillis());
                PendingIntent pendingIntent = this.fullScreenIntent;
                if (pendingIntent != null) {
                    ye1Var.o(pendingIntent, true);
                }
                if (this.vibrate) {
                    ye1Var.v(new long[]{100, 200, 300, 400, 500});
                }
                Notification notificationA = ye1Var.a();
                ye1Var.s(notificationA);
                return notificationA;
            }
            str = "bigRemoteViews create failed!";
        }
        printLog(str);
        return null;
    }

    public EMNotificationBuilder setAutoCancel(boolean z) {
        this.autoCancel = z;
        return this;
    }

    public EMNotificationBuilder setChannelId(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.channelId = str;
        }
        return this;
    }

    public EMNotificationBuilder setChannelName(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.channelName = str;
        }
        return this;
    }

    public EMNotificationBuilder setContent(String str) {
        this.content = str;
        return this;
    }

    public EMNotificationBuilder setFormatedDate(String str) {
        this.formatedDate = str;
        return this;
    }

    public EMNotificationBuilder setFullScreenIntent(PendingIntent pendingIntent) {
        this.fullScreenIntent = pendingIntent;
        return this;
    }

    public EMNotificationBuilder setIcon(int i) {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(this.appContext.getResources(), i);
        if (bitmapDecodeResource != null) {
            this.iconBitmapRef = new SoftReference<>(bitmapDecodeResource);
        }
        return this;
    }

    public EMNotificationBuilder setLevel(int i) {
        this.channelLevel = i;
        return this;
    }

    public EMNotificationBuilder setPendingIntent(PendingIntent pendingIntent) {
        this.pendingIntent = pendingIntent;
        return this;
    }

    public EMNotificationBuilder setSmallIcon(int i) {
        this.smallIcon = i;
        return this;
    }

    public EMNotificationBuilder setSound(boolean z) {
        this.sound = z;
        return this;
    }

    public EMNotificationBuilder setStyle(EMNotificationDefaultStyle eMNotificationDefaultStyle) {
        this.style = eMNotificationDefaultStyle;
        return this;
    }

    public EMNotificationBuilder setTicker(String str) {
        this.ticker = str;
        return this;
    }

    public EMNotificationBuilder setTitle(String str) {
        this.title = str;
        return this;
    }

    public EMNotificationBuilder setVibrate(boolean z) {
        this.vibrate = z;
        return this;
    }

    public EMNotificationBuilder setIcon(Bitmap bitmap) {
        if (bitmap != null) {
            this.iconBitmapRef = new SoftReference<>(bitmap);
        }
        return this;
    }
}

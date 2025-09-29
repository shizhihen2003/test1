package defpackage;

import android.app.Notification;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import cn.leancloud.utils.NotificationCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class kf1 {
    public final Context a;
    public final Notification.Builder b;
    public final ye1 c;
    public RemoteViews d;
    public RemoteViews e;
    public final List f = new ArrayList();
    public final Bundle g = new Bundle();
    public int h;
    public RemoteViews i;

    public kf1(ye1 ye1Var) {
        int i;
        this.c = ye1Var;
        this.a = ye1Var.a;
        if (Build.VERSION.SDK_INT >= 26) {
            af1.a();
            this.b = jf1.a(ye1Var.a, ye1Var.J);
        } else {
            this.b = new Notification.Builder(ye1Var.a);
        }
        Notification notification = ye1Var.Q;
        this.b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, ye1Var.i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(ye1Var.e).setContentText(ye1Var.f).setContentInfo(ye1Var.k).setContentIntent(ye1Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(ye1Var.h, (notification.flags & 128) != 0).setLargeIcon(ye1Var.j).setNumber(ye1Var.l).setProgress(ye1Var.s, ye1Var.t, ye1Var.u);
        this.b.setSubText(ye1Var.p).setUsesChronometer(ye1Var.o).setPriority(ye1Var.m);
        Iterator it = ye1Var.b.iterator();
        while (it.hasNext()) {
            df2.a(it.next());
            a(null);
        }
        Bundle bundle = ye1Var.C;
        if (bundle != null) {
            this.g.putAll(bundle);
        }
        int i2 = Build.VERSION.SDK_INT;
        this.d = ye1Var.G;
        this.e = ye1Var.H;
        this.b.setShowWhen(ye1Var.n);
        this.b.setLocalOnly(ye1Var.y).setGroup(ye1Var.v).setGroupSummary(ye1Var.w).setSortKey(ye1Var.x);
        this.h = ye1Var.N;
        this.b.setCategory(ye1Var.B).setColor(ye1Var.D).setVisibility(ye1Var.E).setPublicVersion(ye1Var.F).setSound(notification.sound, notification.audioAttributes);
        List listD = i2 < 28 ? d(e(ye1Var.c), ye1Var.T) : ye1Var.T;
        if (listD != null && !listD.isEmpty()) {
            Iterator it2 = listD.iterator();
            while (it2.hasNext()) {
                this.b.addPerson((String) it2.next());
            }
        }
        this.i = ye1Var.I;
        if (ye1Var.d.size() > 0) {
            Bundle bundle2 = ye1Var.b().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i3 = 0; i3 < ye1Var.d.size(); i3++) {
                String string = Integer.toString(i3);
                df2.a(ye1Var.d.get(i3));
                bundle4.putBundle(string, lf1.a(null));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            ye1Var.b().putBundle("android.car.EXTENSIONS", bundle2);
            this.g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i4 = Build.VERSION.SDK_INT;
        Icon icon = ye1Var.S;
        if (icon != null) {
            this.b.setSmallIcon(icon);
        }
        this.b.setExtras(ye1Var.C).setRemoteInputHistory(ye1Var.r);
        RemoteViews remoteViews = ye1Var.G;
        if (remoteViews != null) {
            this.b.setCustomContentView(remoteViews);
        }
        RemoteViews remoteViews2 = ye1Var.H;
        if (remoteViews2 != null) {
            this.b.setCustomBigContentView(remoteViews2);
        }
        RemoteViews remoteViews3 = ye1Var.I;
        if (remoteViews3 != null) {
            this.b.setCustomHeadsUpContentView(remoteViews3);
        }
        if (i4 >= 26) {
            this.b.setBadgeIconType(ye1Var.K).setSettingsText(ye1Var.q).setShortcutId(ye1Var.L).setTimeoutAfter(ye1Var.M).setGroupAlertBehavior(ye1Var.N);
            if (ye1Var.A) {
                this.b.setColorized(ye1Var.z);
            }
            if (!TextUtils.isEmpty(ye1Var.J)) {
                this.b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i4 >= 28) {
            Iterator it3 = ye1Var.c.iterator();
            if (it3.hasNext()) {
                df2.a(it3.next());
                throw null;
            }
        }
        if (i4 >= 29) {
            this.b.setAllowSystemGeneratedContextualActions(ye1Var.P);
            this.b.setBubbleMetadata(xe1.a(null));
        }
        if (i4 >= 31 && (i = ye1Var.O) != 0) {
            this.b.setForegroundServiceBehavior(i);
        }
        if (ye1Var.R) {
            if (this.c.w) {
                this.h = 2;
            } else {
                this.h = 1;
            }
            this.b.setVibrate(null);
            this.b.setSound(null);
            int i5 = notification.defaults & (-4);
            notification.defaults = i5;
            this.b.setDefaults(i5);
            if (i4 >= 26) {
                if (TextUtils.isEmpty(this.c.v)) {
                    this.b.setGroup("silent");
                }
                this.b.setGroupAlertBehavior(this.h);
            }
        }
    }

    public static List d(List list, List list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        x8 x8Var = new x8(list.size() + list2.size());
        x8Var.addAll(list);
        x8Var.addAll(list2);
        return new ArrayList(x8Var);
    }

    public static List e(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return arrayList;
        }
        df2.a(it.next());
        throw null;
    }

    public final void a(we1 we1Var) {
        throw null;
    }

    public Notification b() {
        this.c.getClass();
        Notification notificationC = c();
        RemoteViews remoteViews = this.c.G;
        if (remoteViews != null) {
            notificationC.contentView = remoteViews;
        }
        return notificationC;
    }

    public Notification c() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.b.build();
        }
        Notification notificationBuild = this.b.build();
        if (this.h != 0) {
            if (notificationBuild.getGroup() != null && (notificationBuild.flags & NotificationCompat.FLAG_GROUP_SUMMARY) != 0 && this.h == 2) {
                f(notificationBuild);
            }
            if (notificationBuild.getGroup() != null && (notificationBuild.flags & NotificationCompat.FLAG_GROUP_SUMMARY) == 0 && this.h == 1) {
                f(notificationBuild);
            }
        }
        return notificationBuild;
    }

    public final void f(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }
}

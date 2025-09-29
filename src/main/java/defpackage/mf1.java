package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class mf1 {
    public static final Object c = new Object();
    public static Set d = new HashSet();
    public static final Object e = new Object();
    public final Context a;
    public final NotificationManager b;

    public mf1(Context context) {
        this.a = context;
        this.b = (NotificationManager) context.getSystemService("notification");
    }

    public static mf1 c(Context context) {
        return new mf1(context);
    }

    public boolean a() {
        return this.b.areNotificationsEnabled();
    }

    public void b(String str, int i) {
        this.b.cancel(str, i);
    }
}

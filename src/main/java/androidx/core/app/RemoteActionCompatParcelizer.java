package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.uk2;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(uk2 uk2Var) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.a = (IconCompat) uk2Var.v(remoteActionCompat.a, 1);
        remoteActionCompat.b = uk2Var.l(remoteActionCompat.b, 2);
        remoteActionCompat.c = uk2Var.l(remoteActionCompat.c, 3);
        remoteActionCompat.d = (PendingIntent) uk2Var.r(remoteActionCompat.d, 4);
        remoteActionCompat.e = uk2Var.h(remoteActionCompat.e, 5);
        remoteActionCompat.f = uk2Var.h(remoteActionCompat.f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, uk2 uk2Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        uk2Var.x(false, false);
        uk2Var.M(remoteActionCompat.a, 1);
        uk2Var.D(remoteActionCompat.b, 2);
        uk2Var.D(remoteActionCompat.c, 3);
        uk2Var.H(remoteActionCompat.d, 4);
        uk2Var.z(remoteActionCompat.e, 5);
        uk2Var.z(remoteActionCompat.f, 6);
    }
}

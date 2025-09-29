package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.R$dimen;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class ye1 {
    public boolean A;
    public String B;
    public Bundle C;
    public int D;
    public int E;
    public Notification F;
    public RemoteViews G;
    public RemoteViews H;
    public RemoteViews I;
    public String J;
    public int K;
    public String L;
    public long M;
    public int N;
    public int O;
    public boolean P;
    public Notification Q;
    public boolean R;
    public Icon S;
    public ArrayList T;
    public Context a;
    public ArrayList b;
    public ArrayList c;
    public ArrayList d;
    public CharSequence e;
    public CharSequence f;
    public PendingIntent g;
    public PendingIntent h;
    public RemoteViews i;
    public Bitmap j;
    public CharSequence k;
    public int l;
    public int m;
    public boolean n;
    public boolean o;
    public CharSequence p;
    public CharSequence q;
    public CharSequence[] r;
    public int s;
    public int t;
    public boolean u;
    public String v;
    public boolean w;
    public String x;
    public boolean y;
    public boolean z;

    public ye1(Context context, String str) {
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.n = true;
        this.y = false;
        this.D = 0;
        this.E = 0;
        this.K = 0;
        this.N = 0;
        this.O = 0;
        Notification notification = new Notification();
        this.Q = notification;
        this.a = context;
        this.J = str;
        notification.when = System.currentTimeMillis();
        this.Q.audioStreamType = -1;
        this.m = 0;
        this.T = new ArrayList();
        this.P = true;
    }

    public static CharSequence c(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public Notification a() {
        return new kf1(this).b();
    }

    public Bundle b() {
        if (this.C == null) {
            this.C = new Bundle();
        }
        return this.C;
    }

    public final Bitmap d(Bitmap bitmap) throws Resources.NotFoundException {
        if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
            return bitmap;
        }
        Resources resources = this.a.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.compat_notification_large_icon_max_width);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R$dimen.compat_notification_large_icon_max_height);
        if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
            return bitmap;
        }
        double dMin = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
        return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * dMin), (int) Math.ceil(bitmap.getHeight() * dMin), true);
    }

    public ye1 e(boolean z) {
        n(16, z);
        return this;
    }

    public ye1 f(String str) {
        this.B = str;
        return this;
    }

    public ye1 g(String str) {
        this.J = str;
        return this;
    }

    public ye1 h(PendingIntent pendingIntent) {
        this.g = pendingIntent;
        return this;
    }

    public ye1 i(CharSequence charSequence) {
        this.f = c(charSequence);
        return this;
    }

    public ye1 j(CharSequence charSequence) {
        this.e = c(charSequence);
        return this;
    }

    public ye1 k(RemoteViews remoteViews) {
        this.H = remoteViews;
        return this;
    }

    public ye1 l(RemoteViews remoteViews) {
        this.G = remoteViews;
        return this;
    }

    public ye1 m(int i) {
        Notification notification = this.Q;
        notification.defaults = i;
        if ((i & 4) != 0) {
            notification.flags |= 1;
        }
        return this;
    }

    public final void n(int i, boolean z) {
        if (z) {
            Notification notification = this.Q;
            notification.flags = i | notification.flags;
        } else {
            Notification notification2 = this.Q;
            notification2.flags = (~i) & notification2.flags;
        }
    }

    public ye1 o(PendingIntent pendingIntent, boolean z) {
        this.h = pendingIntent;
        n(128, z);
        return this;
    }

    public ye1 p(Bitmap bitmap) {
        this.j = d(bitmap);
        return this;
    }

    public ye1 q(boolean z) {
        n(2, z);
        return this;
    }

    public ye1 r(int i) {
        this.m = i;
        return this;
    }

    public ye1 s(Notification notification) {
        this.F = notification;
        return this;
    }

    public ye1 t(int i) {
        this.Q.icon = i;
        return this;
    }

    public ye1 u(CharSequence charSequence) {
        this.Q.tickerText = c(charSequence);
        return this;
    }

    public ye1 v(long[] jArr) {
        this.Q.vibrate = jArr;
        return this;
    }

    public ye1 w(int i) {
        this.E = i;
        return this;
    }

    public ye1 x(long j) {
        this.Q.when = j;
        return this;
    }

    public ye1(Context context) {
        this(context, null);
    }
}

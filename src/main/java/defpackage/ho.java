package defpackage;

import android.content.Context;
import android.view.OrientationEventListener;

/* loaded from: classes2.dex */
public class ho extends OrientationEventListener {
    public int a;
    public a b;

    public interface a {
        void a(int i);
    }

    public ho(Context context, a aVar) {
        super(context);
        this.a = 0;
        this.b = aVar;
    }

    public void a() {
        enable();
    }

    public void b() {
        disable();
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i) {
        if (i == -1) {
            return;
        }
        int i2 = (i <= 80 || i >= 100) ? (i <= 170 || i >= 190) ? (i <= 260 || i >= 280) ? 0 : 1 : 2 : 3;
        if (this.a != i2) {
            this.a = i2;
            a aVar = this.b;
            if (aVar != null) {
                aVar.a(i2);
            }
        }
    }
}

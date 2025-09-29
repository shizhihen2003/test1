package defpackage;

import android.os.Handler;
import android.os.Message;

/* loaded from: classes.dex */
public final class nt2 implements cs2 {
    public tr2 a;
    public boolean b = true;
    public boolean c = false;
    public boolean d = true;
    public boolean e = true;
    public boolean f = true;
    public boolean g = false;
    public int h = 0;
    public int i = 0;
    public final Handler j = new a();
    public boolean k;

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message == null || nt2.this.a == null) {
                return;
            }
            try {
                int i = message.what;
                if (i == 0) {
                    nt2.this.a.k(nt2.this.e);
                    return;
                }
                if (i == 1) {
                    nt2.this.a.C(nt2.this.g);
                } else if (i == 2) {
                    nt2.this.a.r(nt2.this.f);
                } else {
                    if (i != 3) {
                        return;
                    }
                    nt2.this.a.u(nt2.this.c);
                }
            } catch (Throwable th) {
                ut2.j(th, "UiSettingsDelegateImp", "handle_handleMessage");
            }
        }
    }

    public nt2(tr2 tr2Var) {
        this.a = tr2Var;
    }

    @Override // defpackage.ao0
    public final void a(boolean z) {
        this.c = z;
        this.j.obtainMessage(3).sendToTarget();
    }

    @Override // defpackage.ao0
    public final void b(int i) {
        this.h = i;
        this.a.b(i);
    }

    @Override // defpackage.ao0
    public final void c(boolean z) {
        this.f = z;
        this.j.obtainMessage(2).sendToTarget();
    }

    @Override // defpackage.ao0
    public final boolean d() {
        return this.g;
    }

    @Override // defpackage.ao0
    public final boolean e() {
        return this.d;
    }

    @Override // defpackage.ao0
    public final boolean f() {
        return this.c;
    }

    @Override // defpackage.ao0
    public final void g(boolean z) {
        this.d = z;
    }

    @Override // defpackage.ao0
    public final void h(boolean z) {
        this.g = z;
        this.j.obtainMessage(1).sendToTarget();
    }

    @Override // defpackage.ao0
    public final void i(boolean z) {
        this.e = z;
        this.j.obtainMessage(0).sendToTarget();
    }

    @Override // defpackage.ao0
    public final boolean j() {
        return this.k;
    }

    @Override // defpackage.ao0
    public final void k(boolean z) {
        this.b = z;
    }

    @Override // defpackage.ao0
    public final boolean l() {
        return this.b;
    }
}

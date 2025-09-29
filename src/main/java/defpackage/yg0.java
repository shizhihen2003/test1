package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

/* loaded from: classes.dex */
public class yg0 {
    public final zg0 a;

    public yg0(zg0 zg0Var) {
        this.a = zg0Var;
    }

    public static yg0 b(zg0 zg0Var) {
        return new yg0((zg0) rn1.h(zg0Var, "callbacks == null"));
    }

    public void a(Fragment fragment) {
        zg0 zg0Var = this.a;
        zg0Var.e.m(zg0Var, zg0Var, fragment);
    }

    public void c() {
        this.a.e.x();
    }

    public boolean d(MenuItem menuItem) {
        return this.a.e.A(menuItem);
    }

    public void e() {
        this.a.e.B();
    }

    public void f() {
        this.a.e.D();
    }

    public void g() {
        this.a.e.M();
    }

    public void h() {
        this.a.e.Q();
    }

    public void i() {
        this.a.e.R();
    }

    public void j() {
        this.a.e.T();
    }

    public boolean k() {
        return this.a.e.a0(true);
    }

    public FragmentManager l() {
        return this.a.e;
    }

    public void m() {
        this.a.e.Y0();
    }

    public View n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.a.e.w0().onCreateView(view, str, context, attributeSet);
    }
}

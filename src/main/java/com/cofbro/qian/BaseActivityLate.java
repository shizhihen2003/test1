package com.cofbro.qian;

import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.appcompat.app.AppCompatActivity;
import defpackage.a11;
import defpackage.f11;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rt0;
import defpackage.u01;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public abstract class BaseActivityLate<B extends ql2> extends AppCompatActivity {
    public final Function1 a;
    public final a11 b;

    public static final class a extends u01 implements Function0 {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ql2 invoke() {
            Function1 function1G = BaseActivityLate.this.G();
            LayoutInflater layoutInflater = BaseActivityLate.this.getLayoutInflater();
            rt0.e(layoutInflater, n72.a("mP5jopshdjaL0nmIljltJo2zOcDUcQ==\n", "/5sX7vpYGUM=\n"));
            return (ql2) function1G.invoke(layoutInflater);
        }
    }

    public BaseActivityLate(Function1 function1) {
        rt0.f(function1, n72.a("1ekedFfjaqDW4wR/TPQ=\n", "t4BwED6NDeY=\n"));
        this.a = function1;
        this.b = f11.a(new a());
    }

    public final Function1 G() {
        return this.a;
    }

    public void H() {
    }

    public final ql2 getBinding() {
        return (ql2) this.b.getValue();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getBinding().getRoot());
        H();
    }
}

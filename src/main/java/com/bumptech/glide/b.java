package com.bumptech.glide;

import android.content.Context;
import com.bumptech.glide.a;
import com.bumptech.glide.d;
import defpackage.b90;
import defpackage.ba1;
import defpackage.c40;
import defpackage.da1;
import defpackage.ee;
import defpackage.ex1;
import defpackage.fe;
import defpackage.gx1;
import defpackage.j00;
import defpackage.n61;
import defpackage.q61;
import defpackage.q8;
import defpackage.qt0;
import defpackage.r8;
import defpackage.sj0;
import defpackage.u61;
import defpackage.vv;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class b {
    public b90 c;
    public ee d;
    public r8 e;
    public ba1 f;
    public sj0 g;
    public sj0 h;
    public c40.a i;
    public da1 j;
    public vv k;
    public ex1.b n;
    public sj0 o;
    public boolean p;
    public List q;
    public final Map a = new q8();
    public final d.a b = new d.a();
    public int l = 4;
    public a.InterfaceC0041a m = new a();

    public class a implements a.InterfaceC0041a {
        public a() {
        }

        @Override // com.bumptech.glide.a.InterfaceC0041a
        public gx1 build() {
            return new gx1();
        }
    }

    /* renamed from: com.bumptech.glide.b$b, reason: collision with other inner class name */
    public static final class C0042b {
    }

    public static final class c {
    }

    public static final class d {
    }

    public static final class e {
    }

    public com.bumptech.glide.a a(Context context) {
        if (this.g == null) {
            this.g = sj0.g();
        }
        if (this.h == null) {
            this.h = sj0.e();
        }
        if (this.o == null) {
            this.o = sj0.c();
        }
        if (this.j == null) {
            this.j = new da1.a(context).a();
        }
        if (this.k == null) {
            this.k = new j00();
        }
        if (this.d == null) {
            int iB = this.j.b();
            if (iB > 0) {
                this.d = new q61(iB);
            } else {
                this.d = new fe();
            }
        }
        if (this.e == null) {
            this.e = new n61(this.j.a());
        }
        if (this.f == null) {
            this.f = new u61(this.j.d());
        }
        if (this.i == null) {
            this.i = new qt0(context);
        }
        if (this.c == null) {
            this.c = new b90(this.f, this.i, this.h, this.g, sj0.h(), this.o, this.p);
        }
        List list = this.q;
        if (list == null) {
            this.q = Collections.emptyList();
        } else {
            this.q = Collections.unmodifiableList(list);
        }
        com.bumptech.glide.d dVarB = this.b.b();
        return new com.bumptech.glide.a(context, this.c, this.f, this.d, this.e, new ex1(this.n, dVarB), this.k, this.l, this.m, this.a, this.q, dVarB);
    }

    public void b(ex1.b bVar) {
        this.n = bVar;
    }
}

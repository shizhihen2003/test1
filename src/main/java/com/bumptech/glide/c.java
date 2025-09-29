package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import com.bumptech.glide.a;
import defpackage.b90;
import defpackage.fr0;
import defpackage.gw1;
import defpackage.gx1;
import defpackage.ig2;
import defpackage.r8;
import defpackage.vi0;
import defpackage.zm2;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class c extends ContextWrapper {
    public static final ig2 k = new vi0();
    public final r8 a;
    public final gw1 b;
    public final fr0 c;
    public final a.InterfaceC0041a d;
    public final List e;
    public final Map f;
    public final b90 g;
    public final d h;
    public final int i;
    public gx1 j;

    public c(Context context, r8 r8Var, gw1 gw1Var, fr0 fr0Var, a.InterfaceC0041a interfaceC0041a, Map map, List list, b90 b90Var, d dVar, int i) {
        super(context.getApplicationContext());
        this.a = r8Var;
        this.b = gw1Var;
        this.c = fr0Var;
        this.d = interfaceC0041a;
        this.e = list;
        this.f = map;
        this.g = b90Var;
        this.h = dVar;
        this.i = i;
    }

    public zm2 a(ImageView imageView, Class cls) {
        return this.c.a(imageView, cls);
    }

    public r8 b() {
        return this.a;
    }

    public List c() {
        return this.e;
    }

    public synchronized gx1 d() {
        try {
            if (this.j == null) {
                this.j = (gx1) this.d.build().K();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.j;
    }

    public ig2 e(Class cls) {
        ig2 ig2Var = (ig2) this.f.get(cls);
        if (ig2Var == null) {
            for (Map.Entry entry : this.f.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    ig2Var = (ig2) entry.getValue();
                }
            }
        }
        return ig2Var == null ? k : ig2Var;
    }

    public b90 f() {
        return this.g;
    }

    public d g() {
        return this.h;
    }

    public int h() {
        return this.i;
    }

    public gw1 i() {
        return this.b;
    }
}

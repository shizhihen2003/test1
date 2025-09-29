package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import com.facebook.react.uimanager.ViewProps;
import defpackage.x5;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class f70 implements x5.b {
    public static final r m = new f("translationX");
    public static final r n = new g("translationY");
    public static final r o = new h("translationZ");
    public static final r p = new i(ViewProps.SCALE_X);
    public static final r q = new j(ViewProps.SCALE_Y);
    public static final r r = new k(ViewProps.ROTATION);
    public static final r s = new l("rotationX");
    public static final r t = new m("rotationY");
    public static final r u = new n("x");
    public static final r v = new a("y");
    public static final r w = new b("z");
    public static final r x = new c("alpha");
    public static final r y = new d("scrollX");
    public static final r z = new e("scrollY");
    public final Object d;
    public final xe0 e;
    public float j;
    public float a = 0.0f;
    public float b = Float.MAX_VALUE;
    public boolean c = false;
    public boolean f = false;
    public float g = Float.MAX_VALUE;
    public float h = -Float.MAX_VALUE;
    public long i = 0;
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public static class a extends r {
        public a(String str) {
            super(str, null);
        }

        @Override // defpackage.xe0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getY();
        }

        @Override // defpackage.xe0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f) {
            view.setY(f);
        }
    }

    public static class b extends r {
        public b(String str) {
            super(str, null);
        }

        @Override // defpackage.xe0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return tl2.O(view);
        }

        @Override // defpackage.xe0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f) {
            tl2.P0(view, f);
        }
    }

    public static class c extends r {
        public c(String str) {
            super(str, null);
        }

        @Override // defpackage.xe0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getAlpha();
        }

        @Override // defpackage.xe0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f) {
            view.setAlpha(f);
        }
    }

    public static class d extends r {
        public d(String str) {
            super(str, null);
        }

        @Override // defpackage.xe0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getScrollX();
        }

        @Override // defpackage.xe0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f) {
            view.setScrollX((int) f);
        }
    }

    public static class e extends r {
        public e(String str) {
            super(str, null);
        }

        @Override // defpackage.xe0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getScrollY();
        }

        @Override // defpackage.xe0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f) {
            view.setScrollY((int) f);
        }
    }

    public static class f extends r {
        public f(String str) {
            super(str, null);
        }

        @Override // defpackage.xe0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getTranslationX();
        }

        @Override // defpackage.xe0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f) {
            view.setTranslationX(f);
        }
    }

    public static class g extends r {
        public g(String str) {
            super(str, null);
        }

        @Override // defpackage.xe0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getTranslationY();
        }

        @Override // defpackage.xe0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f) {
            view.setTranslationY(f);
        }
    }

    public static class h extends r {
        public h(String str) {
            super(str, null);
        }

        @Override // defpackage.xe0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return tl2.L(view);
        }

        @Override // defpackage.xe0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f) {
            tl2.N0(view, f);
        }
    }

    public static class i extends r {
        public i(String str) {
            super(str, null);
        }

        @Override // defpackage.xe0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getScaleX();
        }

        @Override // defpackage.xe0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f) {
            view.setScaleX(f);
        }
    }

    public static class j extends r {
        public j(String str) {
            super(str, null);
        }

        @Override // defpackage.xe0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getScaleY();
        }

        @Override // defpackage.xe0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f) {
            view.setScaleY(f);
        }
    }

    public static class k extends r {
        public k(String str) {
            super(str, null);
        }

        @Override // defpackage.xe0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getRotation();
        }

        @Override // defpackage.xe0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f) {
            view.setRotation(f);
        }
    }

    public static class l extends r {
        public l(String str) {
            super(str, null);
        }

        @Override // defpackage.xe0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getRotationX();
        }

        @Override // defpackage.xe0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f) {
            view.setRotationX(f);
        }
    }

    public static class m extends r {
        public m(String str) {
            super(str, null);
        }

        @Override // defpackage.xe0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getRotationY();
        }

        @Override // defpackage.xe0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f) {
            view.setRotationY(f);
        }
    }

    public static class n extends r {
        public n(String str) {
            super(str, null);
        }

        @Override // defpackage.xe0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getX();
        }

        @Override // defpackage.xe0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f) {
            view.setX(f);
        }
    }

    public static class o {
        public float a;
        public float b;
    }

    public interface p {
    }

    public interface q {
    }

    public static abstract class r extends xe0 {
        public /* synthetic */ r(String str, f fVar) {
            this(str);
        }

        public r(String str) {
            super(str);
        }
    }

    public f70(Object obj, xe0 xe0Var) {
        this.d = obj;
        this.e = xe0Var;
        if (xe0Var == r || xe0Var == s || xe0Var == t) {
            this.j = 0.1f;
            return;
        }
        if (xe0Var == x) {
            this.j = 0.00390625f;
        } else if (xe0Var == p || xe0Var == q) {
            this.j = 0.00390625f;
        } else {
            this.j = 1.0f;
        }
    }

    public static void g(ArrayList arrayList, Object obj) {
        int iIndexOf = arrayList.indexOf(obj);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
        }
    }

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    @Override // x5.b
    public boolean a(long j2) {
        long j3 = this.i;
        if (j3 == 0) {
            this.i = j2;
            i(this.b);
            return false;
        }
        this.i = j2;
        boolean zM = m(j2 - j3);
        float fMin = Math.min(this.b, this.g);
        this.b = fMin;
        float fMax = Math.max(fMin, this.h);
        this.b = fMax;
        i(fMax);
        if (zM) {
            c(false);
        }
        return zM;
    }

    public f70 b(p pVar) {
        if (!this.k.contains(pVar)) {
            this.k.add(pVar);
        }
        return this;
    }

    public final void c(boolean z2) {
        this.f = false;
        x5.d().g(this);
        this.i = 0L;
        this.c = false;
        for (int i2 = 0; i2 < this.k.size(); i2++) {
            if (this.k.get(i2) != null) {
                df2.a(this.k.get(i2));
                throw null;
            }
        }
        h(this.k);
    }

    public final float d() {
        return this.e.getValue(this.d);
    }

    public float e() {
        return this.j * 0.75f;
    }

    public boolean f() {
        return this.f;
    }

    public void i(float f2) {
        this.e.setValue(this.d, f2);
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            if (this.l.get(i2) != null) {
                df2.a(this.l.get(i2));
                throw null;
            }
        }
        h(this.l);
    }

    public f70 j(float f2) {
        this.b = f2;
        this.c = true;
        return this;
    }

    public void k() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f) {
            return;
        }
        l();
    }

    public final void l() {
        if (this.f) {
            return;
        }
        this.f = true;
        if (!this.c) {
            this.b = d();
        }
        float f2 = this.b;
        if (f2 > this.g || f2 < this.h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        x5.d().a(this, 0L);
    }

    public abstract boolean m(long j2);

    public void removeEndListener(p pVar) {
        g(this.k, pVar);
    }

    public void removeUpdateListener(q qVar) {
        g(this.l, qVar);
    }
}

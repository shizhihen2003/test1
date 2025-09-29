package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes.dex */
public abstract class pz0 {
    public static int f = -1;
    public int a;
    public int b;
    public String c;
    public int d;
    public HashMap e;

    public pz0() {
        int i = f;
        this.a = i;
        this.b = i;
        this.c = null;
    }

    public abstract void a(HashMap map);

    public abstract pz0 b();

    public pz0 c(pz0 pz0Var) {
        this.a = pz0Var.a;
        this.b = pz0Var.b;
        this.c = pz0Var.c;
        this.d = pz0Var.d;
        this.e = pz0Var.e;
        return this;
    }

    public abstract void d(HashSet hashSet);

    public abstract void e(Context context, AttributeSet attributeSet);

    public boolean f(String str) {
        String str2 = this.c;
        if (str2 == null || str == null) {
            return false;
        }
        return str.matches(str2);
    }

    public void g(int i) {
        this.a = i;
    }

    public void h(HashMap map) {
    }

    public pz0 i(int i) {
        this.b = i;
        return this;
    }

    public boolean j(Object obj) {
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(obj.toString());
    }

    public float k(Object obj) {
        return obj instanceof Float ? ((Float) obj).floatValue() : Float.parseFloat(obj.toString());
    }

    public int l(Object obj) {
        return obj instanceof Integer ? ((Integer) obj).intValue() : Integer.parseInt(obj.toString());
    }
}

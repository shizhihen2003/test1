package defpackage;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class f32 implements uw {
    public final String a;
    public final List b;
    public final boolean c;

    public f32(String str, List list, boolean z) {
        this.a = str;
        this.b = list;
        this.c = z;
    }

    @Override // defpackage.uw
    public fw a(x51 x51Var, w41 w41Var, oc ocVar) {
        return new gw(x51Var, ocVar, this, w41Var);
    }

    public List b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public boolean d() {
        return this.c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.a + "' Shapes: " + Arrays.toString(this.b.toArray()) + '}';
    }
}

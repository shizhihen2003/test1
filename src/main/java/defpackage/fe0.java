package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class fe0 {
    public static final fe0 a = new fe0("TOP_DOWN", 0);
    public static final fe0 b = new fe0("BOTTOM_UP", 1);
    public static final /* synthetic */ fe0[] c;
    public static final /* synthetic */ k90 d;

    static {
        fe0[] fe0VarArrA = a();
        c = fe0VarArrA;
        d = l90.a(fe0VarArrA);
    }

    public fe0(String str, int i) {
    }

    public static final /* synthetic */ fe0[] a() {
        return new fe0[]{a, b};
    }

    public static fe0 valueOf(String str) {
        return (fe0) Enum.valueOf(fe0.class, str);
    }

    public static fe0[] values() {
        return (fe0[]) c.clone();
    }
}

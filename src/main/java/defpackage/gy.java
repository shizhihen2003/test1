package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class gy {
    public static final gy a = new gy("COROUTINE_SUSPENDED", 0);
    public static final gy b = new gy("UNDECIDED", 1);
    public static final gy c = new gy("RESUMED", 2);
    public static final /* synthetic */ gy[] d;
    public static final /* synthetic */ k90 e;

    static {
        gy[] gyVarArrA = a();
        d = gyVarArrA;
        e = l90.a(gyVarArrA);
    }

    public gy(String str, int i) {
    }

    public static final /* synthetic */ gy[] a() {
        return new gy[]{a, b, c};
    }

    public static gy valueOf(String str) {
        return (gy) Enum.valueOf(gy.class, str);
    }

    public static gy[] values() {
        return (gy[]) d.clone();
    }
}

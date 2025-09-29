package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class q62 {
    public static final q62 a = new q62("Ready", 0);
    public static final q62 b = new q62("NotReady", 1);
    public static final q62 c = new q62("Done", 2);
    public static final q62 d = new q62("Failed", 3);
    public static final /* synthetic */ q62[] e;
    public static final /* synthetic */ k90 f;

    static {
        q62[] q62VarArrA = a();
        e = q62VarArrA;
        f = l90.a(q62VarArrA);
    }

    public q62(String str, int i) {
    }

    public static final /* synthetic */ q62[] a() {
        return new q62[]{a, b, c, d};
    }

    public static q62 valueOf(String str) {
        return (q62) Enum.valueOf(q62.class, str);
    }

    public static q62[] values() {
        return (q62[]) e.clone();
    }
}

package defpackage;

/* loaded from: classes.dex */
public enum vd0 {
    JSON(".json"),
    ZIP(".zip");

    public final String a;

    vd0(String str) {
        this.a = str;
    }

    public String b() {
        return ".temp" + this.a;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.a;
    }
}

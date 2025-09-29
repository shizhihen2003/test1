package defpackage;

/* loaded from: classes3.dex */
public enum l11 {
    ERROR(40, "ERROR"),
    WARN(30, "WARN"),
    INFO(20, "INFO"),
    DEBUG(10, "DEBUG"),
    TRACE(0, "TRACE");

    public int a;
    public String b;

    l11(int i2, String str) {
        this.a = i2;
        this.b = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.b;
    }
}

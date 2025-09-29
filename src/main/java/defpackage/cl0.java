package defpackage;

/* loaded from: classes2.dex */
public class cl0 extends gl0 implements os {
    public String c = "*";

    @Override // defpackage.ns
    public String b() {
        return this.c;
    }

    @Override // defpackage.os
    public void h(String str) {
        if (str == null) {
            throw new IllegalArgumentException("http resource descriptor must not be null");
        }
        this.c = str;
    }
}

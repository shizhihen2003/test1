package defpackage;

/* loaded from: classes2.dex */
public class rc2 extends lz {
    public rc2() {
        super(bi1.TEXT);
    }

    @Override // defpackage.lz, defpackage.uh0
    public void h() throws vt0 {
        super.h();
        if (!mr.b(f())) {
            throw new vt0(1007, "Received text is no valid utf8 string!");
        }
    }
}

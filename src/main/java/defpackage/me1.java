package defpackage;

import defpackage.eg2;

/* loaded from: classes.dex */
public class me1 implements eg2 {
    public static final me1 a = new me1();
    public static final fg2 b = new a();

    public static class a implements fg2 {
        @Override // defpackage.fg2
        public eg2 a(mz mzVar, boolean z) {
            return me1.a;
        }
    }

    public static fg2 b() {
        return b;
    }

    @Override // defpackage.eg2
    public boolean a(Object obj, eg2.a aVar) {
        return false;
    }
}

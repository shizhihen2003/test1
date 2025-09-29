package defpackage;

/* loaded from: classes.dex */
public abstract class sn {
    public static rn a(mk mkVar) {
        int iD = mkVar.d();
        int i = 1;
        if (iD != 1) {
            i = 2;
            if (iD != 2) {
                i = 3;
                if (iD != 3) {
                    i = 4;
                    if (iD != 4) {
                        i = 5;
                        if (iD != 5) {
                            i = iD != 10001 ? 0 : 6;
                        }
                    }
                }
            }
        }
        return new rn(i, mkVar);
    }
}

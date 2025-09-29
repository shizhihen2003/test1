package defpackage;

/* loaded from: classes2.dex */
public abstract class lx extends uh0 {
    public lx(bi1 bi1Var) {
        super(bi1Var);
    }

    @Override // defpackage.uh0
    public void h() throws xt0 {
        if (!e()) {
            throw new xt0("Control frame cant have fin==false set");
        }
        if (a()) {
            throw new xt0("Control frame cant have rsv1==true set");
        }
        if (b()) {
            throw new xt0("Control frame cant have rsv2==true set");
        }
        if (d()) {
            throw new xt0("Control frame cant have rsv3==true set");
        }
    }
}

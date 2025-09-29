package defpackage;

import java.util.Random;

/* loaded from: classes2.dex */
public abstract class y extends tr1 {
    @Override // defpackage.tr1
    public int b(int i) {
        return ur1.e(f().nextInt(), i);
    }

    @Override // defpackage.tr1
    public int c() {
        return f().nextInt();
    }

    @Override // defpackage.tr1
    public int d(int i) {
        return f().nextInt(i);
    }

    public abstract Random f();
}

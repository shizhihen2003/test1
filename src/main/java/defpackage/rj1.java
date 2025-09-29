package defpackage;

import android.os.Build;
import android.os.ParcelFileDescriptor;

/* loaded from: classes.dex */
public final class rj1 implements vx1 {
    public final d60 a;

    public rj1(d60 d60Var) {
        this.a = d60Var;
    }

    @Override // defpackage.vx1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public px1 b(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, ji1 ji1Var) {
        return this.a.e(parcelFileDescriptor, i, i2, ji1Var);
    }

    @Override // defpackage.vx1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(ParcelFileDescriptor parcelFileDescriptor, ji1 ji1Var) {
        return e(parcelFileDescriptor) && this.a.o(parcelFileDescriptor);
    }

    public final boolean e(ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return !("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912;
    }
}

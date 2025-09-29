package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import defpackage.uk2;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(uk2 uk2Var) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.a = uk2Var.p(iconCompat.a, 1);
        iconCompat.c = uk2Var.j(iconCompat.c, 2);
        iconCompat.d = uk2Var.r(iconCompat.d, 3);
        iconCompat.e = uk2Var.p(iconCompat.e, 4);
        iconCompat.f = uk2Var.p(iconCompat.f, 5);
        iconCompat.g = (ColorStateList) uk2Var.r(iconCompat.g, 6);
        iconCompat.i = uk2Var.t(iconCompat.i, 7);
        iconCompat.j = uk2Var.t(iconCompat.j, 8);
        iconCompat.f();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, uk2 uk2Var) {
        uk2Var.x(true, true);
        iconCompat.g(uk2Var.f());
        int i = iconCompat.a;
        if (-1 != i) {
            uk2Var.F(i, 1);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            uk2Var.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            uk2Var.H(parcelable, 3);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            uk2Var.F(i2, 4);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            uk2Var.F(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            uk2Var.H(colorStateList, 6);
        }
        String str = iconCompat.i;
        if (str != null) {
            uk2Var.J(str, 7);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            uk2Var.J(str2, 8);
        }
    }
}

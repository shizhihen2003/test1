package defpackage;

import android.text.TextUtils;
import java.util.Map;

/* loaded from: classes.dex */
public final class w13 extends ev2 {
    public Map l = null;
    public Map m = null;
    public String n = "";
    public byte[] o = null;
    public String p = null;

    public final void J(String str) {
        this.n = str;
    }

    public final void K(Map map) {
        this.l = map;
    }

    public final void L(byte[] bArr) {
        this.o = bArr;
    }

    public final void M(String str) {
        this.p = str;
    }

    @Override // defpackage.ev2, defpackage.lx2
    public final String m() {
        return !TextUtils.isEmpty(this.p) ? this.p : super.m();
    }

    @Override // defpackage.lx2
    public final Map q() {
        return this.l;
    }

    @Override // defpackage.lx2
    public final Map s() {
        return this.m;
    }

    @Override // defpackage.lx2
    public final String t() {
        return this.n;
    }

    @Override // defpackage.lx2
    public final byte[] u() {
        return this.o;
    }
}

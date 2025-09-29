package defpackage;

import android.content.Context;
import java.util.Map;

/* loaded from: classes.dex */
public final class h33 extends fx2 {
    public Map o;
    public String p;
    public String q;
    public byte[] r;
    public byte[] s;
    public boolean t;
    public String u;
    public Map v;
    public boolean w;

    public h33(Context context, lv2 lv2Var) {
        super(context, lv2Var);
        this.o = null;
        this.p = "";
        this.q = "";
        this.r = null;
        this.s = null;
        this.t = false;
        this.u = null;
        this.v = null;
        this.w = false;
    }

    @Override // defpackage.fx2
    public final byte[] O() {
        return this.r;
    }

    @Override // defpackage.fx2
    public final byte[] P() {
        return this.s;
    }

    @Override // defpackage.fx2
    public final boolean R() {
        return this.t;
    }

    @Override // defpackage.fx2
    public final String S() {
        return this.u;
    }

    @Override // defpackage.fx2
    public final boolean T() {
        return this.w;
    }

    public final void U() {
        this.t = true;
    }

    public final void V() {
        this.w = true;
    }

    public final void W(String str) {
        this.u = str;
    }

    public final void X(Map map) {
        this.v = map;
    }

    public final void Y(String str) {
        this.q = str;
    }

    public final void Z(Map map) {
        this.o = map;
    }

    public final void a0(byte[] bArr) {
        this.r = bArr;
    }

    @Override // defpackage.lx2
    public final Map q() {
        return this.o;
    }

    @Override // defpackage.fx2, defpackage.lx2
    public final Map s() {
        return this.v;
    }

    @Override // defpackage.lx2
    public final String t() {
        return this.q;
    }

    @Override // defpackage.lx2
    public final String v() {
        return this.p;
    }
}

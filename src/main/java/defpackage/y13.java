package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes.dex */
public final class y13 extends fx2 {
    public Map o;
    public String p;
    public String q;
    public String r;
    public byte[] s;
    public byte[] t;
    public boolean u;
    public String v;
    public Map w;
    public boolean x;

    public y13(Context context, lv2 lv2Var) {
        super(context, lv2Var);
        this.o = null;
        this.p = "";
        this.q = "";
        this.r = "";
        this.s = null;
        this.t = null;
        this.u = false;
        this.v = null;
        this.w = null;
        this.x = false;
    }

    @Override // defpackage.fx2
    public final byte[] O() {
        return this.s;
    }

    @Override // defpackage.fx2
    public final byte[] P() {
        return this.t;
    }

    @Override // defpackage.fx2
    public final boolean R() {
        return this.u;
    }

    @Override // defpackage.fx2
    public final String S() {
        return this.v;
    }

    @Override // defpackage.fx2
    public final boolean T() {
        return this.x;
    }

    public final void U(String str) {
        this.v = str;
    }

    public final void V(Map map) {
        this.w = map;
    }

    public final void W(String str) {
        this.q = str;
    }

    public final void X(Map map) {
        this.o = map;
    }

    public final void Y(boolean z) {
        this.u = z;
    }

    public final void Z(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            if (bArr != null) {
                try {
                    byteArrayOutputStream2.write(fx2.N(bArr));
                    byteArrayOutputStream2.write(bArr);
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        th.printStackTrace();
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                                return;
                            } catch (IOException e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        return;
                    } catch (Throwable th2) {
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        throw th2;
                    }
                }
            }
            this.t = byteArrayOutputStream2.toByteArray();
            try {
                byteArrayOutputStream2.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void a0(String str) {
        this.r = str;
    }

    public final void b0(boolean z) {
        this.x = z;
    }

    public final void c0(byte[] bArr) {
        this.s = bArr;
    }

    public final void d0(String str) {
        if (TextUtils.isEmpty(str)) {
            this.p = "";
        } else {
            this.p = str;
        }
    }

    @Override // defpackage.ev2, defpackage.lx2
    public final String m() {
        return this.r;
    }

    @Override // defpackage.lx2
    public final String n() {
        return "loc";
    }

    @Override // defpackage.lx2
    public final Map q() {
        return this.o;
    }

    @Override // defpackage.fx2, defpackage.lx2
    public final Map s() {
        return this.w;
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

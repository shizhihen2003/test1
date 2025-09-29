package defpackage;

import defpackage.r00;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* loaded from: classes.dex */
public class n00 extends oc0 {
    public vf1 c;
    public boolean d;

    public n00(wj1 wj1Var, Class cls, pc0 pc0Var) {
        super(cls, pc0Var);
        boolean z = false;
        this.d = false;
        pu0 pu0VarD = pc0Var.d();
        if (pu0VarD != null) {
            Class clsDeserializeUsing = pu0VarD.deserializeUsing();
            if (clsDeserializeUsing != null && clsDeserializeUsing != Void.class) {
                z = true;
            }
            this.d = z;
        }
    }

    @Override // defpackage.oc0
    public int b() {
        vf1 vf1Var = this.c;
        if (vf1Var != null) {
            return vf1Var.c();
        }
        return 2;
    }

    @Override // defpackage.oc0
    public void d(r00 r00Var, Object obj, Type type, Map map) throws IOException {
        Object objE;
        pc0 pc0Var;
        int i;
        if (this.c == null) {
            k(r00Var.h());
        }
        vf1 vf1VarO = this.c;
        Type typeH = this.a.f;
        if (type instanceof ParameterizedType) {
            tj1 tj1VarI = r00Var.i();
            if (tj1VarI != null) {
                tj1VarI.e = type;
            }
            if (typeH != type) {
                typeH = pc0.h(this.b, type, typeH);
                if (vf1VarO == null) {
                    vf1VarO = r00Var.h().o(typeH);
                }
            }
        }
        Type type2 = typeH;
        if (!(vf1VarO instanceof kv0) || (i = (pc0Var = this.a).m) == 0) {
            pc0 pc0Var2 = this.a;
            String str = pc0Var2.x;
            objE = (!(str == null && pc0Var2.m == 0) && (vf1VarO instanceof zw)) ? ((zw) vf1VarO).e(r00Var, type2, pc0Var2.a, str, pc0Var2.m) : vf1VarO.b(r00Var, type2, pc0Var2.a);
        } else {
            objE = ((kv0) vf1VarO).g(r00Var, type2, pc0Var.a, i);
        }
        if ((objE instanceof byte[]) && ("gzip".equals(this.a.x) || "gzip,base64".equals(this.a.x))) {
            try {
                GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream((byte[]) objE));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    byte[] bArr = new byte[1024];
                    int i2 = gZIPInputStream.read(bArr);
                    if (i2 == -1) {
                        break;
                    } else if (i2 > 0) {
                        byteArrayOutputStream.write(bArr, 0, i2);
                    }
                }
                objE = byteArrayOutputStream.toByteArray();
            } catch (IOException e) {
                throw new ou0("unzip bytes error.", e);
            }
        }
        if (r00Var.q() == 1) {
            r00.a aVarN = r00Var.n();
            aVarN.c = this;
            aVarN.d = r00Var.i();
            r00Var.T(0);
            return;
        }
        if (obj == null) {
            map.put(this.a.a, objE);
        } else {
            h(obj, objE);
        }
    }

    public vf1 k(wj1 wj1Var) {
        if (this.c == null) {
            pu0 pu0VarD = this.a.d();
            if (pu0VarD == null || pu0VarD.deserializeUsing() == Void.class) {
                pc0 pc0Var = this.a;
                this.c = wj1Var.n(pc0Var.e, pc0Var.f);
            } else {
                try {
                    this.c = (vf1) pu0VarD.deserializeUsing().newInstance();
                } catch (Exception e) {
                    throw new ou0("create deserializeUsing ObjectDeserializer error", e);
                }
            }
        }
        return this.c;
    }
}

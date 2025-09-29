package defpackage;

import android.content.Context;
import cn.leancloud.im.v2.Conversation;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class fx2 extends ev2 {
    public Context l;
    public lv2 m;
    public byte[] n;

    public fx2(Context context, lv2 lv2Var) {
        if (context != null) {
            this.l = context.getApplicationContext();
        }
        this.m = lv2Var;
        C();
    }

    public static byte[] J() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(mv2.o("PANDORA$"));
            byteArrayOutputStream.write(new byte[]{1});
            byteArrayOutputStream.write(new byte[]{0});
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                hw2.e(th, "bre", "gbh");
                try {
                    byteArrayOutputStream.close();
                    return null;
                } catch (Throwable th2) {
                    hw2.e(th2, "bre", "gbh");
                    return null;
                }
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    hw2.e(th3, "bre", "gbh");
                }
            }
        }
    }

    public static byte[] N(byte[] bArr) {
        return mv2.n(bArr.length);
    }

    public final byte[] K() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(new byte[]{3});
            if (R()) {
                Context context = this.l;
                boolean zT = T();
                lv2 lv2Var = this.m;
                byte[] bArrF = av2.f(context, zT, lv2Var != null && "navi".equals(lv2Var.a()));
                byteArrayOutputStream.write(N(bArrF));
                byteArrayOutputStream.write(bArrF);
            } else {
                byteArrayOutputStream.write(new byte[]{0, 0});
            }
            byte[] bArrO = mv2.o(Q());
            if (bArrO == null || bArrO.length <= 0) {
                byteArrayOutputStream.write(new byte[]{0, 0});
            } else {
                byteArrayOutputStream.write(N(bArrO));
                byteArrayOutputStream.write(bArrO);
            }
            byte[] bArrO2 = mv2.o(S());
            if (bArrO2 == null || bArrO2.length <= 0) {
                byteArrayOutputStream.write(new byte[]{0, 0});
            } else {
                byteArrayOutputStream.write(N(bArrO2));
                byteArrayOutputStream.write(bArrO2);
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                hw2.e(th, "bre", "gpd");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    hw2.e(th2, "bre", "gred");
                }
                return new byte[]{0};
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    hw2.e(th3, "bre", "gred");
                }
            }
        }
    }

    public final byte[] L() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArrO = O();
            if (bArrO != null && bArrO.length != 0) {
                byteArrayOutputStream.write(new byte[]{1});
                byteArrayOutputStream.write(N(bArrO));
                byteArrayOutputStream.write(bArrO);
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(new byte[]{0});
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                hw2.e(th, "bre", "grrd");
            }
            return byteArray;
        } catch (Throwable th2) {
            try {
                hw2.e(th2, "bre", "grrd");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    hw2.e(th3, "bre", "grrd");
                }
                return new byte[]{0};
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    hw2.e(th4, "bre", "grrd");
                }
            }
        }
    }

    public final byte[] M() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArrP = P();
            if (bArrP != null && bArrP.length != 0) {
                byteArrayOutputStream.write(new byte[]{1});
                byte[] bArrG = av2.g(bArrP);
                byteArrayOutputStream.write(N(bArrG));
                byteArrayOutputStream.write(bArrG);
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(new byte[]{0});
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                hw2.e(th, "bre", "gred");
            }
            return byteArray;
        } catch (Throwable th2) {
            try {
                hw2.e(th2, "bre", "gred");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    hw2.e(th3, "bre", "gred");
                }
                return new byte[]{0};
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    hw2.e(th4, "bre", "gred");
                }
            }
        }
    }

    public abstract byte[] O();

    public abstract byte[] P();

    public String Q() {
        return "2.1";
    }

    public boolean R() {
        return true;
    }

    public String S() {
        return String.format("platform=Android&sdkversion=%s&product=%s", this.m.f(), this.m.a());
    }

    public boolean T() {
        return false;
    }

    @Override // defpackage.lx2
    public Map s() {
        String strJ = yu2.j(this.l);
        String strA = av2.a();
        String strC = av2.c(this.l, strA, "key=".concat(String.valueOf(strJ)));
        HashMap map = new HashMap();
        map.put(Conversation.PARAM_MESSAGE_QUERY_TIMESTAMP, strA);
        map.put("key", strJ);
        map.put("scode", strC);
        return map;
    }

    @Override // defpackage.lx2
    public final byte[] u() {
        byte[] bArr = this.n;
        if (bArr != null) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(J());
            byteArrayOutputStream.write(K());
            byteArrayOutputStream.write(L());
            byteArrayOutputStream.write(M());
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            this.n = byteArray;
            return byteArray;
        } catch (Throwable th) {
            try {
                hw2.e(th, "bre", "geb");
                try {
                    byteArrayOutputStream.close();
                    return null;
                } catch (Throwable th2) {
                    hw2.e(th2, "bre", "geb");
                    return null;
                }
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    hw2.e(th3, "bre", "geb");
                }
            }
        }
    }
}

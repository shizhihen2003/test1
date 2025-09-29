package defpackage;

import android.content.Context;
import defpackage.bx2;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public abstract class tx2 {
    public static nx2 a(WeakReference weakReference) {
        if (weakReference == null || weakReference.get() == null) {
            weakReference = new WeakReference(new nx2());
        }
        return (nx2) weakReference.get();
    }

    public static String b() {
        return mv2.b(System.currentTimeMillis());
    }

    public static String c(Context context, lv2 lv2Var) {
        StringBuilder sb = new StringBuilder();
        try {
            String strB = bv2.B();
            sb.append("\"sim\":\"");
            sb.append(strB);
            sb.append("\",\"sdkversion\":\"");
            sb.append(lv2Var.f());
            sb.append("\",\"product\":\"");
            sb.append(lv2Var.a());
            sb.append("\",\"ed\":\"");
            sb.append(lv2Var.g());
            sb.append("\",\"nt\":\"");
            sb.append(bv2.x(context));
            sb.append("\",\"np\":\"");
            sb.append(bv2.v(context));
            sb.append("\",\"mnc\":\"");
            sb.append(bv2.A());
            sb.append("\",\"ant\":\"");
            sb.append(bv2.z(context));
            sb.append("\"");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb.toString();
    }

    public static String d(String str, String str2, int i, String str3, String str4) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(",\"timestamp\":\"");
        stringBuffer.append(str2);
        stringBuffer.append("\",\"et\":\"");
        stringBuffer.append(i);
        stringBuffer.append("\",\"classname\":\"");
        stringBuffer.append(str3);
        stringBuffer.append("\",");
        stringBuffer.append("\"detail\":\"");
        stringBuffer.append(str4);
        stringBuffer.append("\"");
        return stringBuffer.toString();
    }

    public static void e(Context context, nx2 nx2Var, String str, int i, int i2, String str2) {
        nx2Var.a = kw2.i(context, str);
        nx2Var.d = i;
        nx2Var.b = i2;
        nx2Var.c = str2;
    }

    public static byte[] f(bx2 bx2Var, String str) {
        bx2.e eVarA;
        byte[] bArr = new byte[0];
        InputStream inputStream = null;
        try {
            eVarA = bx2Var.a(str);
            if (eVarA == null) {
                if (eVarA != null) {
                    try {
                        eVarA.close();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                return bArr;
            }
            try {
                InputStream inputStreamA = eVarA.a();
                if (inputStreamA == null) {
                    if (inputStreamA != null) {
                        try {
                            inputStreamA.close();
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                    try {
                        eVarA.close();
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                    }
                    return bArr;
                }
                bArr = new byte[inputStreamA.available()];
                inputStreamA.read(bArr);
                try {
                    inputStreamA.close();
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
                try {
                    eVarA.close();
                } catch (Throwable th5) {
                    th5.printStackTrace();
                }
                return bArr;
            } catch (Throwable th6) {
                th = th6;
                try {
                    mw2.o(th, "sui", "rdS");
                    if (0 != 0) {
                        try {
                            inputStream.close();
                        } catch (Throwable th7) {
                            th7.printStackTrace();
                        }
                    }
                    if (eVarA != null) {
                        try {
                            eVarA.close();
                        } catch (Throwable th8) {
                            th8.printStackTrace();
                        }
                    }
                    return bArr;
                } finally {
                }
            }
        } catch (Throwable th9) {
            th = th9;
            eVarA = null;
        }
    }
}

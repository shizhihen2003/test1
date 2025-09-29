package defpackage;

import android.content.Context;
import com.alibaba.idst.nui.Constants;

/* loaded from: classes.dex */
public abstract class ru2 {
    public static rx2 a;

    public static String a(b bVar) {
        if (bVar == null) {
            return null;
        }
        if (bVar.c() != 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(bVar.b());
            return sb.toString();
        }
        int iB = bVar.b();
        if (iB == 0) {
            return Constants.ModeAsrCloud;
        }
        int iPow = (int) Math.pow(10.0d, Math.floor(Math.log10(iB)));
        return String.valueOf((iB % iPow) + (iPow * 4));
    }

    public static String b(String str, long j, boolean z) {
        try {
            return "{\"RequestPath\":\"" + str + "\",\"ResponseTime\":" + j + ",\"Success\":" + z + "}";
        } catch (Throwable th) {
            au2.d(th, "StatisticsUtil", "generateNetWorkResponseStatisticsEntity");
            return null;
        }
    }

    public static String c(String str, boolean z) {
        String strSubstring;
        try {
            strSubstring = "";
            int iIndexOf = str.indexOf("?");
            int length = str.length();
            if (iIndexOf > 0) {
                String strSubstring2 = str.substring(0, iIndexOf);
                int i = iIndexOf + 1;
                strSubstring = i < length ? str.substring(i) : "";
                str = strSubstring2;
            }
            return "{\"RequestPath\":\"" + str + "\",\"RequestParm\":\"" + strSubstring + "\",\"IsCacheRequest\":" + z + "}";
        } catch (Throwable th) {
            au2.d(th, "StatisticsUtil", "generateNetWorkResponseStatisticsEntity");
            return null;
        }
    }

    public static void d(Context context, String str, long j, boolean z) {
        try {
            String strB = b(str, j, z);
            if (strB != null && strB.length() > 0) {
                if (a == null) {
                    a = new rx2(context, "sea", "9.7.0", "O002");
                }
                a.a(strB);
                sx2.d(a, context);
            }
        } catch (Throwable th) {
            au2.d(th, "StatisticsUtil", "recordResponseAction");
        }
    }

    public static void e(Context context, String str, boolean z) {
        try {
            String strC = c(str, z);
            if (strC != null && strC.length() > 0) {
                rx2 rx2Var = new rx2(context, "sea", "9.7.0", "O006");
                rx2Var.a(strC);
                sx2.d(rx2Var, context);
            }
        } catch (Throwable th) {
            au2.d(th, "StatisticsUtil", "recordResponseAction");
        }
    }

    public static void f(String str, String str2, b bVar) {
        if (str != null) {
            String strE = bVar.e();
            String strA = a(bVar);
            if (strA == null || strA.length() <= 0) {
                return;
            }
            mw2.i(zt2.a(true), str, strE, str2, strA);
        }
    }
}

package defpackage;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import cn.leancloud.Messages;
import com.alibaba.idst.nui.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import javax.crypto.NoSuchPaddingException;

/* loaded from: classes.dex */
public abstract class av2 {

    public static class a {
        public String A;
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public String i;
        public String j;
        public String k;
        public String l;
        public String m;
        public String n;
        public String o;
        public String p;
        public String q;
        public String r;
        public String s;
        public String t;
        public String u;
        public String v;
        public String w;
        public String x;
        public String y;
        public String z;

        public a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    public static String a() {
        try {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            String str = Constants.ModeFullCloud;
            if (!yu2.d()) {
                str = Constants.ModeFullMix;
            }
            int length = strValueOf.length();
            return strValueOf.substring(0, length - 2) + str + strValueOf.substring(length - 1);
        } catch (Throwable th) {
            hw2.e(th, "CI", "TS");
            return null;
        }
    }

    public static String b(Context context) {
        try {
            a aVar = new a((byte) 0);
            aVar.d = yu2.f(context);
            aVar.i = yu2.h(context);
            return d(aVar);
        } catch (Throwable th) {
            hw2.e(th, "CI", "IX");
            return null;
        }
    }

    public static String c(Context context, String str, String str2) {
        try {
            return fv2.a(yu2.i(context) + ":" + str.substring(0, str.length() - 3) + ":" + str2);
        } catch (Throwable th) {
            hw2.e(th, "CI", "Sco");
            return null;
        }
    }

    public static String d(a aVar) {
        return cv2.f(j(aVar));
    }

    public static void e(ByteArrayOutputStream byteArrayOutputStream, String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            mv2.j(byteArrayOutputStream, (byte) 0, new byte[0]);
        } else {
            mv2.j(byteArrayOutputStream, str.getBytes().length > 255 ? (byte) -1 : (byte) str.getBytes().length, mv2.o(str));
        }
    }

    public static byte[] f(Context context, boolean z, boolean z2) {
        try {
            return j(h(context, z, z2));
        } catch (Throwable th) {
            hw2.e(th, "CI", "gz");
            return null;
        }
    }

    public static byte[] g(byte[] bArr) {
        return cv2.b(bArr);
    }

    public static a h(Context context, boolean z, boolean z2) {
        a aVar = new a((byte) 0);
        aVar.a = bv2.O();
        aVar.b = bv2.H();
        String strE = bv2.E(context);
        if (strE == null) {
            strE = "";
        }
        aVar.c = strE;
        aVar.d = yu2.f(context);
        aVar.e = Build.MODEL;
        aVar.f = Build.MANUFACTURER;
        aVar.g = Build.DEVICE;
        aVar.h = yu2.e(context);
        aVar.i = yu2.h(context);
        aVar.j = String.valueOf(Build.VERSION.SDK_INT);
        aVar.k = bv2.S();
        aVar.l = bv2.R(context);
        StringBuilder sb = new StringBuilder();
        sb.append(bv2.L(context));
        aVar.m = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(bv2.J(context));
        aVar.n = sb2.toString();
        aVar.o = bv2.b0(context);
        aVar.p = bv2.I(context);
        aVar.q = "";
        aVar.r = "";
        if (z) {
            aVar.s = "";
            aVar.t = "";
        } else {
            String[] strArrK = bv2.K();
            aVar.s = strArrK[0];
            aVar.t = strArrK[1];
        }
        aVar.w = bv2.n();
        String strO = bv2.o(context);
        if (TextUtils.isEmpty(strO)) {
            aVar.x = "";
        } else {
            aVar.x = strO;
        }
        aVar.y = "aid=" + bv2.F();
        if ((z2 && vv2.e) || vv2.f) {
            String strC = bv2.C(context);
            if (!TextUtils.isEmpty(strC)) {
                aVar.y += "|oaid=" + strC;
            }
        }
        String strM = bv2.M();
        if (!TextUtils.isEmpty(strM)) {
            aVar.y += "|multiImeis=" + strM;
        }
        String strQ = bv2.Q();
        if (!TextUtils.isEmpty(strQ)) {
            aVar.y += "|meid=" + strQ;
        }
        aVar.y += "|serial=" + bv2.D();
        String strU = bv2.u();
        if (!TextUtils.isEmpty(strU)) {
            aVar.y += "|adiuExtras=" + strU;
        }
        aVar.y += "|storage=" + bv2.U() + "|ram=" + bv2.Z(context) + "|arch=" + bv2.W();
        String strD = gw2.a().d();
        if (TextUtils.isEmpty(strD)) {
            aVar.z = "";
        } else {
            aVar.z = strD;
        }
        if (z) {
            String strB = rv2.a(context).b();
            if (!TextUtils.isEmpty(strB)) {
                aVar.A = strB;
            }
        }
        return aVar;
    }

    public static String i(Context context) {
        return l(context);
    }

    public static byte[] j(a aVar) {
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Throwable th) {
            th = th;
            byteArrayOutputStream = null;
        }
        try {
            e(byteArrayOutputStream, aVar.a);
            e(byteArrayOutputStream, aVar.b);
            e(byteArrayOutputStream, aVar.c);
            e(byteArrayOutputStream, aVar.d);
            e(byteArrayOutputStream, aVar.e);
            e(byteArrayOutputStream, aVar.f);
            e(byteArrayOutputStream, aVar.g);
            e(byteArrayOutputStream, aVar.h);
            e(byteArrayOutputStream, aVar.i);
            e(byteArrayOutputStream, aVar.j);
            e(byteArrayOutputStream, aVar.k);
            e(byteArrayOutputStream, aVar.l);
            e(byteArrayOutputStream, aVar.m);
            e(byteArrayOutputStream, aVar.n);
            e(byteArrayOutputStream, aVar.o);
            e(byteArrayOutputStream, aVar.p);
            e(byteArrayOutputStream, aVar.q);
            e(byteArrayOutputStream, aVar.r);
            e(byteArrayOutputStream, aVar.s);
            e(byteArrayOutputStream, aVar.t);
            e(byteArrayOutputStream, aVar.u);
            e(byteArrayOutputStream, aVar.v);
            e(byteArrayOutputStream, aVar.w);
            e(byteArrayOutputStream, aVar.x);
            e(byteArrayOutputStream, aVar.y);
            e(byteArrayOutputStream, aVar.z);
            e(byteArrayOutputStream, aVar.A);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            new String(byteArray);
            byte[] bArrK = k(mv2.t(byteArray));
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            return bArrK;
        } catch (Throwable th3) {
            th = th3;
            try {
                hw2.e(th, "CI", "gzx");
                return null;
            } finally {
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                    }
                }
            }
        }
    }

    public static byte[] k(byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        PublicKey publicKeyY = mv2.y();
        if (bArr.length <= 117) {
            return cv2.c(bArr, publicKeyY);
        }
        byte[] bArr2 = new byte[Messages.GenericCommand.LOGGEDINMESSAGE_FIELD_NUMBER];
        System.arraycopy(bArr, 0, bArr2, 0, Messages.GenericCommand.LOGGEDINMESSAGE_FIELD_NUMBER);
        byte[] bArrC = cv2.c(bArr2, publicKeyY);
        byte[] bArr3 = new byte[bArr.length + 11];
        System.arraycopy(bArrC, 0, bArr3, 0, 128);
        System.arraycopy(bArr, Messages.GenericCommand.LOGGEDINMESSAGE_FIELD_NUMBER, bArr3, 128, bArr.length - Messages.GenericCommand.LOGGEDINMESSAGE_FIELD_NUMBER);
        return bArr3;
    }

    public static String l(Context context) {
        try {
            return d(h(context, false, false));
        } catch (Throwable th) {
            hw2.e(th, "CI", "gCXi");
            return null;
        }
    }
}

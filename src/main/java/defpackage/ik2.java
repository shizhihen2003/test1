package defpackage;

import android.content.Context;
import com.hyphenate.util.HanziToPinyin;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class ik2 {
    public static final String[] a = {n72.a("4S/1\n", "q267nIjYW1U=\n"), n72.a("WDU0\n", "HnB2+syjxuo=\n"), n72.a("r0mo\n", "4gj6J1yo5n4=\n"), n72.a("/ske\n", "v5lM9GDuTjI=\n"), n72.a("HG4m\n", "US9/Ds1Lpsg=\n"), n72.a("m9M0\n", "0YZ6wYKXRcI=\n"), n72.a("qq0W\n", "4PhaMR/Q3PQ=\n"), n72.a("SpB4\n", "C8U/lmuGJjQ=\n"), n72.a("SYMa\n", "GsZKCL+qGgg=\n"), n72.a("GdXy\n", "Vpam739VHzI=\n"), n72.a("gH9y\n", "zjAkaDFN5B8=\n"), n72.a("41mI\n", "pxzLqdUGHww=\n")};

    public static final int a(Context context) {
        rt0.f(context, n72.a("yjnH6R1IvA==\n", "qVapnXgwyMU=\n"));
        int iA = e60.a(context, 37);
        try {
            int identifier = context.getResources().getIdentifier(n72.a("wfanL6LDW3TT8JkzstljfsY=\n", "soLGW9ewBBY=\n"), n72.a("5ZV16SA=\n", "gfwYjE4FcOk=\n"), n72.a("rk6rjmomiQ==\n", "zyDP/AVP7Sg=\n"));
            return identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : iA;
        } catch (Exception unused) {
            return iA;
        }
    }

    public static final long b(String str) {
        if (str == null || str.length() == 0) {
            return 0L;
        }
        return Long.parseLong(str);
    }

    public static final void c(String str) {
        rt0.f(str, n72.a("vLaZyz+i\n", "gMLxokycOw8=\n"));
        af2.g((a82.G(str, n72.a("/YzPiP2EbQ==\n", "jvms65j3HgM=\n"), false, 2, null) || a82.G(str, n72.a("BGjNfMnw7dhzIPkG\n", "48VzmUFAC1A=\n"), false, 2, null)) ? n72.a("ZaWqSi1PsaQS7Z4w\n", "gggUr6X/Vyw=\n") : a82.G(str, n72.a("012WNEszeOCzFJJX\n", "NPAo0cODkF8=\n"), false, 2, null) ? n72.a("G0M6ivCSwndyJj/RoqiVJEJGd/rhXg==\n", "/cGSb0cgJcw=\n") : n72.a("PxPF6S5ldeppVs+phw==\n", "2L57DKbVkE4=\n"));
    }

    public static final List d(String str) {
        rt0.f(str, n72.a("UNHI9Q==\n", "NLC8kOTDPgE=\n"));
        ArrayList arrayList = new ArrayList();
        String str2 = (String) vt.D(a82.o0(str, new String[]{HanziToPinyin.Token.SEPARATOR}, false, 0, 6, null), 0);
        List listO0 = a82.o0(str2 == null ? "" : str2, new String[]{n72.a("1g==\n", "+8k2LtfToHw=\n")}, false, 0, 6, null);
        String str3 = (String) vt.D(listO0, 0);
        if (str3 == null) {
            str3 = "";
        }
        String str4 = (String) vt.D(listO0, 1);
        int i = str4 != null ? Integer.parseInt(str4) : 0;
        String str5 = (String) vt.D(listO0, 2);
        String str6 = str5 != null ? str5 : "";
        arrayList.add(str3);
        arrayList.add(a[i - 1]);
        arrayList.add(str6);
        arrayList.add(String.valueOf(i));
        return arrayList;
    }
}

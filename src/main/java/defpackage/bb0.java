package defpackage;

/* loaded from: classes.dex */
public abstract class bb0 {
    public static final Object a(ju0 ju0Var, String str) throws NumberFormatException {
        ku0 ku0VarA;
        rt0.f(ju0Var, n72.a("trmfM48B\n", "is33Wvw/Dk0=\n"));
        rt0.f(str, n72.a("76mf/whbn+Tx\n", "mcjzim0L/pA=\n"));
        try {
            int iR = a82.R(str, n72.a("rQ==\n", "g34c1QFwqzM=\n"), 0, false, 6, null);
            int iR2 = a82.R(str, n72.a("Lw==\n", "dPmNIy4Uc/8=\n"), 0, false, 6, null);
            int iR3 = a82.R(str, n72.a("ZA==\n", "Ob1SfMEOv60=\n"), 0, false, 6, null);
            if (iR != -1 || iR2 == -1 || iR3 == -1) {
                if (iR == -1 && iR2 == -1 && iR3 == -1) {
                    su0 su0Var = ju0Var instanceof su0 ? (su0) ju0Var : null;
                    if (su0Var != null) {
                        return su0Var.get(str);
                    }
                    return null;
                }
                String strSubstring = str.substring(0, iR);
                rt0.e(strSubstring, n72.a("WbP7moxxHrdN7rfH1io=\n", "KsaZ6fgDd9k=\n"));
                String string = a82.G0(strSubstring).toString();
                String strSubstring2 = str.substring(iR + 1, str.length());
                rt0.e(strSubstring2, n72.a("tBSmAO7zN4egSepdtKg=\n", "x2HEc5qBXuk=\n"));
                su0 su0Var2 = ju0Var instanceof su0 ? (su0) ju0Var : null;
                Object objA = su0Var2 != null ? a(su0Var2, string) : null;
                ju0 ju0Var2 = objA instanceof ju0 ? (ju0) objA : null;
                if (ju0Var2 != null) {
                    return a(ju0Var2, strSubstring2);
                }
                return null;
            }
            String strSubstring3 = str.substring(0, iR2);
            rt0.e(strSubstring3, n72.a("VaU0a5MZQ3hB+Hg2yUI=\n", "JtBWGOdrKhY=\n"));
            String strSubstring4 = str.substring(iR2 + 1, iR3);
            rt0.e(strSubstring4, n72.a("R/ACtAF8FRpTrU7pWyc=\n", "NIVgx3UOfHQ=\n"));
            int i = Integer.parseInt(strSubstring4);
            su0 su0Var3 = ju0Var instanceof su0 ? (su0) ju0Var : null;
            if (su0Var3 != null && (ku0VarA = su0Var3.A(strSubstring3)) != null) {
                if (ku0VarA.size() > i) {
                    return ku0VarA.get(i);
                }
                n72.a("k3NUhxm6kQ==\n", "yDQ17njizOM=\n");
                StringBuilder sb = new StringBuilder();
                sb.append(n72.a("qAtD9Jb209G7Tn7bnOru5roaeNO64OPHqx0NlaDf992nVBc=\n", "z243tfiPlqk=\n"));
                sb.append(str);
                sb.append(n72.a("E6a8N1c17Jc=\n", "M+/SUzJN1rc=\n"));
                sb.append(i);
                sb.append(n72.a("PGbmo+g3ayE=\n", "EEa1ypJSUQE=\n"));
                sb.append(ku0VarA.size());
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final boolean b(ju0 ju0Var, String str) throws NumberFormatException {
        rt0.f(ju0Var, n72.a("Frt7h0uo\n", "Ks8T7jiWImA=\n"));
        rt0.f(str, n72.a("gbaRxUbIh/6LoA==\n", "5M7htyO79Jc=\n"));
        Object objA = a(ju0Var, str);
        if (objA == null) {
            objA = "";
        }
        return z72.o(n72.a("bJuTaw==\n", "GOnmDg8n77k=\n"), objA.toString(), true);
    }

    public static final int c(ju0 ju0Var, String str) throws NumberFormatException {
        rt0.f(ju0Var, n72.a("qukVZYhS\n", "lp19DPtspmM=\n"));
        rt0.f(str, n72.a("R12FRhhiFBhNSw==\n", "IiX1NH0RZ3E=\n"));
        Object objA = a(ju0Var, str);
        if (objA == null) {
            objA = "";
        }
        String string = objA.toString();
        try {
            if (string.length() > 0) {
                return Integer.parseInt(string);
            }
            return -1;
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public static final ku0 d(ju0 ju0Var, String str) throws NumberFormatException {
        rt0.f(ju0Var, n72.a("bfdIB0VO\n", "UYMgbjZwlmE=\n"));
        rt0.f(str, n72.a("UdRSFkR3qo5bwg==\n", "NKwiZCEE2ec=\n"));
        Object objA = a(ju0Var, str);
        ku0 ku0Var = objA instanceof ku0 ? (ku0) objA : null;
        return ku0Var == null ? new ku0() : ku0Var;
    }

    public static final long e(ju0 ju0Var, String str) throws NumberFormatException {
        rt0.f(ju0Var, n72.a("HFg6zU4q\n", "ICxSpD0UeHo=\n"));
        rt0.f(str, n72.a("Ie9ab+t0k8Er+Q==\n", "RJcqHY4H4Kg=\n"));
        Object objA = a(ju0Var, str);
        if (objA == null) {
            objA = "";
        }
        String string = objA.toString();
        try {
            if (string.length() > 0) {
                return Long.parseLong(string);
            }
            return -1L;
        } catch (Exception e) {
            e.printStackTrace();
            return -1L;
        }
    }

    public static final String f(ju0 ju0Var, String str, String str2) throws NumberFormatException {
        rt0.f(ju0Var, n72.a("tgtiAXVK\n", "in8KaAZ0CHE=\n"));
        rt0.f(str, n72.a("uco8ViZqmVCz3A==\n", "3LJMJEMZ6jk=\n"));
        rt0.f(str2, n72.a("37wd\n", "u9l7dPfhsVY=\n"));
        String strH = h(ju0Var, str);
        return strH == null ? str2 : strH;
    }

    public static /* synthetic */ String g(ju0 ju0Var, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return f(ju0Var, str, str2);
    }

    public static final String h(ju0 ju0Var, String str) throws NumberFormatException {
        rt0.f(ju0Var, n72.a("bikPCCvK\n", "Ul1nYVj0wNk=\n"));
        rt0.f(str, n72.a("aBZVdVvzPdBiAA==\n", "DW4lBz6ATrk=\n"));
        Object objA = a(ju0Var, str);
        if (objA != null) {
            return objA.toString();
        }
        return null;
    }

    public static final su0 i(String str) {
        rt0.f(str, n72.a("ia4+AiKX\n", "tdpWa1GpJ9g=\n"));
        try {
            su0 su0VarL = ju0.l(str);
            rt0.c(su0VarL);
            return su0VarL;
        } catch (Exception unused) {
            return new su0();
        }
    }
}

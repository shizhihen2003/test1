package defpackage;

import defpackage.bx2;
import java.io.File;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class ox2 {
    public static int a(nx2 nx2Var) {
        bx2 bx2Var = null;
        try {
            try {
                if (nx2Var.f.e()) {
                    nx2Var.f.b(true);
                    bx2 bx2VarB = bx2.b(new File(nx2Var.a), nx2Var.b);
                    try {
                        ArrayList arrayList = new ArrayList();
                        byte[] bArrE = e(bx2VarB, nx2Var, arrayList);
                        if (bArrE != null && bArrE.length != 0) {
                            lw2 lw2Var = new lw2(bArrE, nx2Var.c);
                            ex2.b();
                            JSONObject jSONObject = new JSONObject(new String(ex2.h(lw2Var).a));
                            if (jSONObject.has("code") && jSONObject.getInt("code") == 1) {
                                gy2 gy2Var = nx2Var.f;
                                if (gy2Var != null) {
                                    gy2Var.a(bArrE.length);
                                }
                                if (nx2Var.f.d() < Integer.MAX_VALUE) {
                                    b(bx2VarB, arrayList);
                                } else {
                                    try {
                                        bx2VarB.u();
                                    } catch (Throwable th) {
                                        mw2.o(th, "ofm", "dlo");
                                    }
                                }
                                return bArrE.length;
                            }
                            bx2Var = bx2VarB;
                        }
                        try {
                            bx2VarB.close();
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                        return -1;
                    } catch (Throwable th3) {
                        th = th3;
                        bx2Var = bx2VarB;
                        try {
                            mw2.o(th, "leg", "uts");
                            if (bx2Var != null) {
                                bx2Var.close();
                            }
                            return -1;
                        } catch (Throwable th4) {
                            if (bx2Var != null) {
                                try {
                                    bx2Var.close();
                                } catch (Throwable th5) {
                                    th5.printStackTrace();
                                }
                            }
                            throw th4;
                        }
                    }
                }
            } catch (Throwable th6) {
                th = th6;
            }
            if (bx2Var != null) {
                bx2Var.close();
            }
        } catch (Throwable th7) {
            th7.printStackTrace();
        }
        return -1;
    }

    public static void b(bx2 bx2Var, List list) {
        if (bx2Var != null) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    bx2Var.s((String) it.next());
                }
                bx2Var.close();
            } catch (Throwable th) {
                mw2.o(th, "ofm", "dlo");
            }
        }
    }

    public static void c(String str, byte[] bArr, nx2 nx2Var) throws Throwable {
        bx2 bx2VarB;
        OutputStream outputStreamB = null;
        try {
            if (d(nx2Var.a, str)) {
                return;
            }
            File file = new File(nx2Var.a);
            if (!file.exists()) {
                file.mkdirs();
            }
            bx2VarB = bx2.b(file, nx2Var.b);
            try {
                bx2VarB.f(nx2Var.d);
                byte[] bArrB = nx2Var.e.b(bArr);
                bx2.d dVarM = bx2VarB.m(str);
                outputStreamB = dVarM.b();
                outputStreamB.write(bArrB);
                dVarM.c();
                bx2VarB.q();
                try {
                    outputStreamB.close();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                try {
                    bx2VarB.close();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            } catch (Throwable th3) {
                th = th3;
                if (outputStreamB != null) {
                    try {
                        outputStreamB.close();
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                    }
                }
                if (bx2VarB == null) {
                    throw th;
                }
                try {
                    bx2VarB.close();
                    throw th;
                } catch (Throwable th5) {
                    th5.printStackTrace();
                    throw th;
                }
            }
        } catch (Throwable th6) {
            th = th6;
            bx2VarB = null;
        }
    }

    public static boolean d(String str, String str2) {
        try {
            return new File(str, str2 + ".0").exists();
        } catch (Throwable th) {
            mw2.o(th, "leg", "fet");
            return false;
        }
    }

    public static byte[] e(bx2 bx2Var, nx2 nx2Var, List list) {
        try {
            File fileN = bx2Var.n();
            if (fileN != null && fileN.exists()) {
                int length = 0;
                for (String str : fileN.list()) {
                    if (str.contains(".0")) {
                        String str2 = str.split("\\.")[0];
                        byte[] bArrF = tx2.f(bx2Var, str2);
                        length += bArrF.length;
                        list.add(str2);
                        if (length > nx2Var.f.d()) {
                            break;
                        }
                        nx2Var.g.c(bArrF);
                    }
                }
                if (length <= 0) {
                    return null;
                }
                return nx2Var.g.a();
            }
        } catch (Throwable th) {
            mw2.o(th, "leg", "gCo");
        }
        return new byte[0];
    }
}

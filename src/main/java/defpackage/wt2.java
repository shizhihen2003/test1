package defpackage;

import android.content.Context;
import cn.leancloud.websocket.OKWebSocketClient;
import defpackage.lx2;
import defpackage.mu2;
import org.json.JSONException;

/* loaded from: classes.dex */
public abstract class wt2 extends ev2 {
    public Object m;
    public Context p;
    public boolean l = true;
    public int n = 1;
    public String o = "";
    public int q = 1;
    public String r = "";

    public wt2(Context context, Object obj) {
        L(context, obj);
    }

    private Object O(byte[] bArr) {
        return K(bArr);
    }

    private String Q() {
        return this.r;
    }

    public abstract Object J(String str);

    public Object K(byte[] bArr) throws b, JSONException {
        String str;
        try {
            str = new String(bArr, "utf-8");
        } catch (Exception e) {
            au2.d(e, "ProtocalHandler", "loadData");
            str = null;
        }
        if (str == null || str.equals("")) {
            return null;
        }
        au2.f(str);
        return J(str);
    }

    public final void L(Context context, Object obj) {
        this.p = context;
        this.m = obj;
        this.n = 1;
        l(h22.b().e());
        e(h22.b().a());
    }

    public final byte[] M(int i, kx2 kx2Var, ev2 ev2Var) {
        h(i == 1 ? lx2.c.HTTP : lx2.c.HTTPS);
        mx2 mx2VarH = this.l ? ex2.h(ev2Var) : kx2.s(ev2Var);
        if (mx2VarH == null) {
            return null;
        }
        byte[] bArr = mx2VarH.a;
        this.r = mx2VarH.d;
        return bArr;
    }

    public final Object N() throws b {
        if (this.m == null) {
            return null;
        }
        try {
            return S();
        } catch (b e) {
            ru2.f(R(), Q(), e);
            throw e;
        }
    }

    public mu2.b P() {
        return null;
    }

    public final String R() {
        String strM = m();
        if (strM == null) {
            return null;
        }
        try {
            int iIndexOf = strM.indexOf(".com/");
            int iIndexOf2 = strM.indexOf("?");
            return iIndexOf2 == -1 ? strM.substring(iIndexOf + 5) : strM.substring(iIndexOf + 5, iIndexOf2);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final Object S() throws b {
        Object obj;
        mu2 mu2VarB;
        mu2.c cVarA;
        Object obj2;
        try {
            mu2.b bVarP = P();
            boolean zH = mu2.b().h(bVarP);
            boolean z = false;
            int i = 0;
            boolean z2 = false;
            Object objO = null;
            while (i < this.n) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                } catch (Throwable th) {
                    th = th;
                    obj = null;
                }
                try {
                    try {
                        int iD = h22.b().d();
                        dv2.a().c(this.p);
                        kx2 kx2VarM = kx2.m();
                        if (zH && (cVarA = mu2.b().a(bVarP)) != null && (obj2 = cVarA.a) != null) {
                            try {
                                ru2.e(this.p, bVarP.a, cVarA.b);
                                z2 = true;
                                objO = obj2;
                            } catch (b e) {
                                e = e;
                                z2 = true;
                                objO = obj2;
                                ru2.d(this.p, R(), System.currentTimeMillis() - jCurrentTimeMillis, z);
                                i++;
                                if (i >= this.n) {
                                    throw e;
                                }
                                if (!zH || z2) {
                                    z = false;
                                } else {
                                    mu2VarB = mu2.b();
                                    mu2VarB.e(bVarP, objO);
                                }
                            } catch (xu2 e2) {
                                e = e2;
                                z2 = true;
                                objO = obj2;
                                ru2.d(this.p, R(), System.currentTimeMillis() - jCurrentTimeMillis, z);
                                i++;
                                if (i >= this.n) {
                                    if (!"http连接失败 - ConnectionException".equals(e.getMessage()) && !"socket 连接异常 - SocketException".equals(e.getMessage()) && !"未知的错误".equals(e.a()) && !"服务器连接失败 - UnknownServiceException".equals(e.getMessage())) {
                                        throw new b(e.a(), 1, e.e());
                                    }
                                    throw new b("http或socket连接失败 - ConnectionException", 1, e.e());
                                }
                                try {
                                    Thread.sleep(this.q * OKWebSocketClient.CODE.NORMAL_CLOSE);
                                    if (zH && !z2) {
                                        mu2.b().e(bVarP, objO);
                                    }
                                    z = false;
                                } catch (InterruptedException unused) {
                                    if (!"http连接失败 - ConnectionException".equals(e.getMessage()) && !"socket 连接异常 - SocketException".equals(e.getMessage()) && !"服务器连接失败 - UnknownServiceException".equals(e.getMessage())) {
                                        throw new b(e.a(), 1, e.e());
                                    }
                                    throw new b("http或socket连接失败 - ConnectionException", 1, e.e());
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                z2 = true;
                                obj = obj2;
                                if (zH) {
                                    mu2.b().e(bVarP, obj);
                                }
                                throw th;
                            }
                        }
                        if (objO == null) {
                            byte[] bArrM = M(iD, kx2VarM, this);
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            objO = O(bArrM);
                            ru2.d(this.p, R(), jCurrentTimeMillis2 - jCurrentTimeMillis, true);
                        }
                        i = this.n;
                    } catch (b e3) {
                        e = e3;
                    } catch (xu2 e4) {
                        e = e4;
                    }
                    if (!zH || z2) {
                        z = false;
                    } else {
                        mu2VarB = mu2.b();
                        mu2VarB.e(bVarP, objO);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    obj = objO;
                    if (zH && !z2) {
                        mu2.b().e(bVarP, obj);
                    }
                    throw th;
                }
            }
            return objO;
        } catch (b e5) {
            throw e5;
        } catch (Throwable th4) {
            th4.printStackTrace();
            throw new b("未知错误");
        }
    }

    @Override // defpackage.lx2
    public final String n() {
        return "sea";
    }
}

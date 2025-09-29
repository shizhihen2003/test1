package defpackage;

import java.util.concurrent.Callable;
import okhttp3.Headers;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes.dex */
public final class xb2 implements Callable {
    public final su0 a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String i;
    public String j;

    public xb2(su0 su0Var) {
        rt0.f(su0Var, n72.a("yGo1Cw==\n", "vRlQeS56/yk=\n"));
        this.a = su0Var;
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.i = "";
        this.j = "";
    }

    public final Response a(String str) {
        pd1 pd1Var = pd1.a;
        return (Response) pd1Var.j(pd1Var.a(str, this.j)).getData();
    }

    public final void b(String str) {
        String strF0;
        String strX0;
        if (str == null || (strX0 = a82.x0(str, n72.a("XMwkIgss6S8=\n", "P6NARzYLwgg=\n"), null, 2, null)) == null || (strF0 = a82.F0(strX0, n72.a("7w==\n", "yJqUSUVRQd0=\n"), null, 2, null)) == null) {
            strF0 = "";
        }
        g(di2.a.d(strF0));
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public ny1 call() {
        r();
        return p();
    }

    public final void d() {
        g(di2.a.a(this.d, this.g));
    }

    public final String e(String str) {
        return a82.F0(a82.x0(str, n72.a("hDZL1Q==\n", "0X8P6NSe/kg=\n"), null, 2, null), n72.a("Cg==\n", "MUDy6p0fV6M=\n"), null, 2, null);
    }

    public final void f() {
        g(a82.F0(this.i, n72.a("HYjmGA==\n", "aOGCJSJbk8w=\n"), null, 2, null) + n72.a("DWMawQ==\n", "eAp+/E/j/4Q=\n") + e(this.j));
    }

    public final Response g(String str) {
        pd1 pd1Var = pd1.a;
        return (Response) pd1Var.j(pd1Var.a(str, this.j)).getData();
    }

    public final Response h(String str) {
        pd1 pd1Var = pd1.a;
        return (Response) pd1Var.j(pd1Var.d(str)).getData();
    }

    public final void i(String str) {
        rt0.f(str, n72.a("804LdNjM/w==\n", "zz1uAPXzwUU=\n"));
        this.d = str;
    }

    public final void j(String str) {
        rt0.f(str, n72.a("jsuXyHP7DQ==\n", "srjyvF7EM9g=\n"));
        this.f = str;
    }

    public final void k(String str) {
        rt0.f(str, n72.a("Q3e81hXIxA==\n", "fwTZojj3+ns=\n"));
        this.g = str;
    }

    public final void l(String str) {
        rt0.f(str, n72.a("GEwGpNCMSQ==\n", "JD9j0P2zdwc=\n"));
        this.e = str;
    }

    public final void m(String str) {
        rt0.f(str, n72.a("kUrZO2W94Q==\n", "rTm8T0iC3xM=\n"));
        this.b = str;
    }

    public final void n(String str) {
        rt0.f(str, n72.a("bJIcBI0sxg==\n", "UOF5cKAT+CQ=\n"));
        this.i = str;
    }

    public final void o(String str) {
        rt0.f(str, n72.a("CmRh3rvZ9Q==\n", "NhcEqpbmywI=\n"));
        this.c = str;
    }

    public final ny1 p() throws InterruptedException {
        ResponseBody responseBodyBody;
        Response responseA = a(di2.a.e(this.d));
        if (responseA == null || responseA.code() != 200) {
            af2.g(String.valueOf(responseA != null ? responseA.message() : null));
            return null;
        }
        ResponseBody responseBodyBody2 = responseA.body();
        b(responseBodyBody2 != null ? responseBodyBody2.string() : null);
        Thread.sleep(200L);
        f();
        d();
        Response responseQ = q();
        return new ny1((responseQ == null || (responseBodyBody = responseQ.body()) == null) ? null : responseBodyBody.string(), this.j, bb0.g(this.a, n72.a("1WOprz4E\n", "pwbEzkxvxjk=\n"), null, 2, null));
    }

    public final Response q() {
        if (this.c.length() <= 0) {
            return g(di2.a.r(this.e, this.f, this.d, this.g));
        }
        return g(di2.a.w(this.c, this.b) + n72.a("gpOgQek=\n", "pObJJdR/hHI=\n") + e(this.j));
    }

    public final void r() {
        String strG;
        String strG2 = bb0.g(this.a, n72.a("twCs52DbG9Y=\n", "wnPJlQ66drM=\n"), null, 2, null);
        String strG3 = bb0.g(this.a, n72.a("q6pcKRNbB9M=\n", "28svWmQ0dbc=\n"), null, 2, null);
        if (strG2.length() <= 0 || strG3.length() <= 0) {
            strG = bb0.g(this.a, n72.a("/E58pk75LQ==\n", "nyETzSecXiA=\n"), null, 2, null);
        } else {
            Response responseH = h(di2.a.p(strG2, strG3));
            Headers headers = responseH != null ? responseH.headers() : null;
            strG = String.valueOf(headers != null ? headers.values(n72.a("5/3P+TEI6Gbd/Q==\n", "tJi71HJnhw0=\n")) : null);
        }
        this.j = strG;
    }
}

package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.location.AMapLocationClientOption;
import defpackage.gv2;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d {
    public Context a;
    public xt2 b;

    public d(Context context) throws Exception {
        a(context);
        try {
            if (context == null) {
                throw new IllegalArgumentException("Context参数不能为null");
            }
            Context applicationContext = context.getApplicationContext();
            this.a = applicationContext;
            f23.b(applicationContext);
            this.b = new xt2(context, null, null);
        } catch (Throwable th) {
            d23.h(th, "AMClt", "ne1");
        }
    }

    public static void a(Context context) throws Exception {
        jv2 jv2VarA = gv2.a(context, d23.m());
        if (jv2VarA.a != gv2.e.SuccessCode) {
            throw new Exception(jv2VarA.b);
        }
    }

    public static void g(Context context, boolean z) {
        gv2.i(context, z, d23.m());
    }

    public static void h(Context context, boolean z, boolean z2) {
        gv2.j(context, z, z2, d23.m());
    }

    public void b() {
        try {
            xt2 xt2Var = this.b;
            if (xt2Var != null) {
                xt2Var.S();
            }
        } catch (Throwable th) {
            d23.h(th, "AMClt", "onDy");
        }
    }

    public void c(e eVar) {
        try {
            if (eVar == null) {
                throw new IllegalArgumentException("listener参数不能为null");
            }
            xt2 xt2Var = this.b;
            if (xt2Var != null) {
                xt2Var.g(eVar);
            }
        } catch (Throwable th) {
            d23.h(th, "AMClt", "sLocL");
        }
    }

    public void d(AMapLocationClientOption aMapLocationClientOption) {
        try {
            if (aMapLocationClientOption == null) {
                throw new IllegalArgumentException("LocationManagerOption参数不能为null");
            }
            xt2 xt2Var = this.b;
            if (xt2Var != null) {
                xt2Var.p(aMapLocationClientOption);
            }
            if (aMapLocationClientOption.D) {
                aMapLocationClientOption.D = false;
                JSONObject jSONObject = new JSONObject();
                if (!TextUtils.isEmpty(aMapLocationClientOption.E)) {
                    jSONObject.put("amap_loc_scenes_type", aMapLocationClientOption.E);
                }
                j23.n(this.a, "O019", jSONObject);
            }
        } catch (Throwable th) {
            d23.h(th, "AMClt", "sLocnO");
        }
    }

    public void e() {
        try {
            xt2 xt2Var = this.b;
            if (xt2Var != null) {
                xt2Var.D();
            }
        } catch (Throwable th) {
            d23.h(th, "AMClt", "stl");
        }
    }

    public void f() {
        try {
            xt2 xt2Var = this.b;
            if (xt2Var != null) {
                xt2Var.N();
            }
        } catch (Throwable th) {
            d23.h(th, "AMClt", "stl");
        }
    }
}

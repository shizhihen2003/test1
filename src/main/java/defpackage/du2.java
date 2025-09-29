package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.cofbro.hymvvmutils.base.RetrofitCreator;
import defpackage.mu2;
import defpackage.zu2;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class du2 {
    public static du2 c;
    public static Context d;
    public static lv2 e;
    public b a;
    public HandlerThread b = new a("manifestThread");

    public class a extends HandlerThread {

        /* renamed from: du2$a$a, reason: collision with other inner class name */
        public class C0091a implements zu2.b {
            public C0091a() {
            }

            @Override // zu2.b
            public final void a(zu2.c cVar) {
                b bVar;
                JSONObject jSONObject;
                JSONObject jSONObjectOptJSONObject;
                JSONObject jSONObject2;
                JSONObject jSONObjectOptJSONObject2;
                Message message = new Message();
                if (cVar != null) {
                    try {
                        zu2.c.a aVar = cVar.g;
                        if (aVar != null) {
                            message.obj = new eu2(aVar.b, aVar.a);
                        }
                    } catch (Throwable th) {
                        try {
                            au2.d(th, "ManifestConfig", "run");
                            if (bVar == null) {
                                return;
                            }
                        } finally {
                            message.what = 3;
                            if (du2.this.a != null) {
                                du2.this.a.sendMessage(message);
                            }
                        }
                    }
                }
                if (cVar != null && (jSONObject2 = cVar.f) != null && (jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("184")) != null) {
                    du2.l(jSONObjectOptJSONObject2);
                    qu2.a(du2.d, "amap_search", "cache_control", jSONObjectOptJSONObject2.toString());
                }
                if (cVar != null && (jSONObject = cVar.f) != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("185")) != null) {
                    du2.k(jSONObjectOptJSONObject);
                    qu2.a(du2.d, "amap_search", "parm_control", jSONObjectOptJSONObject.toString());
                }
                message.what = 3;
                if (du2.this.a == null) {
                }
            }
        }

        public a(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() throws InterruptedException {
            Thread.currentThread().setName("ManifestConfigThread");
            lv2 lv2VarA = zt2.a(false);
            du2.j(du2.d);
            zu2.g(du2.d, lv2VarA, "11K;001;184;185", new C0091a());
            try {
                Thread.sleep(RetrofitCreator.Config.DEFAULT_TIMEOUT);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public class b extends Handler {
        public String a;

        public b(Looper looper) {
            super(looper);
            this.a = "handleMessage";
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message != null && message.what == 3) {
                try {
                    eu2 eu2Var = (eu2) message.obj;
                    if (eu2Var == null) {
                        eu2Var = new eu2(false, false);
                    }
                    mw2.g(du2.d, zt2.a(eu2Var.a()));
                    du2.e = zt2.a(eu2Var.a());
                } catch (Throwable th) {
                    au2.d(th, "ManifestConfig", this.a);
                }
            }
        }
    }

    public du2(Context context) {
        d = context;
        e = zt2.a(false);
        try {
            g();
            this.a = new b(Looper.getMainLooper());
            this.b.start();
        } catch (Throwable th) {
            au2.d(th, "ManifestConfig", "ManifestConfig");
        }
    }

    public static du2 c(Context context) {
        if (c == null) {
            c = new du2(context);
        }
        return c;
    }

    public static mu2.a d(JSONObject jSONObject, boolean z, mu2.a aVar) {
        boolean zOptBoolean;
        mu2.a aVar2 = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            mu2.a aVar3 = new mu2.a();
            boolean z2 = true;
            try {
                if (z) {
                    String strOptString = jSONObject.optString("able");
                    if (aVar != null && !aVar.e()) {
                        z2 = false;
                    }
                    zOptBoolean = zu2.v(strOptString, z2);
                } else {
                    if (aVar != null && !aVar.e()) {
                        z2 = false;
                    }
                    zOptBoolean = jSONObject.optBoolean("able", z2);
                }
                int iOptInt = jSONObject.optInt("timeoffset", aVar != null ? (int) aVar.f() : 86400);
                int iOptInt2 = jSONObject.optInt("num", aVar != null ? aVar.g() : 10);
                double dOptDouble = jSONObject.optDouble("limitDistance", aVar != null ? aVar.h() : 0.0d);
                aVar3.d(zOptBoolean);
                aVar3.c(iOptInt);
                aVar3.b(iOptInt2);
                aVar3.a(dOptDouble);
                return aVar3;
            } catch (Throwable th) {
                th = th;
                aVar2 = aVar3;
                th.printStackTrace();
                return aVar2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void e(String str, JSONObject jSONObject, mu2.a aVar) {
        if (jSONObject != null && jSONObject.has(str)) {
            mu2.b().f(str, d(jSONObject.optJSONObject(str), false, aVar));
        }
    }

    public static void g() {
        lu2.a();
    }

    public static void j(Context context) {
        try {
            String str = (String) qu2.b(context, "amap_search", "cache_control", "");
            if (!TextUtils.isEmpty(str)) {
                l(new JSONObject(str));
            }
            String str2 = (String) qu2.b(context, "amap_search", "parm_control", "");
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            k(new JSONObject(str2));
        } catch (Throwable th) {
            au2.d(th, "ManifestConfig", "ManifestConfig-readAuthFromCache");
        }
    }

    public static void k(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                boolean zV = zu2.v(jSONObject.optString("passAreaAble"), true);
                boolean zV2 = zu2.v(jSONObject.optString("truckAble"), true);
                boolean zV3 = zu2.v(jSONObject.optString("poiPageAble"), true);
                boolean zV4 = zu2.v(jSONObject.optString("rideAble"), true);
                boolean zV5 = zu2.v(jSONObject.optString("walkAble"), true);
                boolean zV6 = zu2.v(jSONObject.optString("passPointAble"), true);
                boolean zV7 = zu2.v(jSONObject.optString("keyWordLenAble"), true);
                int iOptInt = jSONObject.optInt("poiPageMaxSize", 25);
                int iOptInt2 = jSONObject.optInt("passAreaMaxCount", 100);
                int iOptInt3 = jSONObject.optInt("walkMaxLength", 100);
                int iOptInt4 = jSONObject.optInt("passPointMaxCount", 6);
                int iOptInt5 = jSONObject.optInt("poiPageMaxNum", 100);
                int iOptInt6 = jSONObject.optInt("truckMaxLength", 5000);
                int iOptInt7 = jSONObject.optInt("rideMaxLength", 1200);
                int iOptInt8 = jSONObject.optInt("passAreaMaxArea", 100000000);
                int iOptInt9 = jSONObject.optInt("passAreaPointCount", 16);
                int iOptInt10 = jSONObject.optInt("keyWordLenMaxNum", 100);
                pu2.a().d(zV);
                pu2.a().g(iOptInt2);
                pu2.a().r(iOptInt8);
                pu2.a().s(iOptInt9);
                pu2.a().f(zV2);
                pu2.a().o(iOptInt6);
                pu2.a().h(zV3);
                pu2.a().m(iOptInt5);
                pu2.a().b(iOptInt);
                pu2.a().e(iOptInt10);
                pu2.a().p(zV7);
                pu2.a().j(zV4);
                pu2.a().q(iOptInt7);
                pu2.a().l(zV5);
                pu2.a().i(iOptInt3);
                pu2.a().n(zV6);
                pu2.a().k(iOptInt4);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public static void l(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has("able")) {
                    mu2.a aVarD = d(jSONObject, true, null);
                    mu2.b().d(aVarD);
                    if (aVarD.e()) {
                        e("regeo", jSONObject, aVarD);
                        e("geo", jSONObject, aVarD);
                        e("placeText", jSONObject, aVarD);
                        e("placeAround", jSONObject, aVarD);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}

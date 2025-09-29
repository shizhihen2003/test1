package com.cofbro.qian.mapsetting.viewmodel;

import android.app.Dialog;
import androidx.lifecycle.ViewModelKt;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.maps2d.model.LatLng;
import com.cofbro.hymvvmutils.base.BaseViewModel;
import com.cofbro.hymvvmutils.base.ResponseMutableLiveData;
import com.cofbro.qian.mapsetting.repository.MapRepository;
import defpackage.eg;
import defpackage.en1;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fx;
import defpackage.mm0;
import defpackage.n72;
import defpackage.nm1;
import defpackage.om1;
import defpackage.oy1;
import defpackage.pd1;
import defpackage.pi2;
import defpackage.q40;
import defpackage.q81;
import defpackage.rt0;
import defpackage.u01;
import defpackage.ut0;
import defpackage.x3;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.Response;

/* loaded from: classes.dex */
public final class MapViewModel extends BaseViewModel<MapRepository> {
    private String Tip_City;
    private String Tip_address;
    private String Tip_name;
    private String courseName;
    private x3.a default_My_Lating;
    private String default_My_Location;
    private x3.a default_Sign_Lating;
    private String default_Sign_Location;
    private q81 default_mark;
    private defpackage.d mLocationClient;
    private AMapLocationClientOption mLocationOption;
    private q81 mPoiMarker;
    private nm1 poiResult;
    private om1 poiSearch;
    private Dialog progressDialog;
    private om1.c query;
    private final ResponseMutableLiveData<Response> preSignLiveData = new ResponseMutableLiveData<>();
    private final ResponseMutableLiveData<Response> signLiveData = new ResponseMutableLiveData<>();
    private final ResponseMutableLiveData<Response> signTogetherLiveData = new ResponseMutableLiveData<>();
    private final ResponseMutableLiveData<Response> loginLiveData = new ResponseMutableLiveData<>();
    private final ResponseMutableLiveData<Response> analysisLiveData = new ResponseMutableLiveData<>();
    private int currentPage = 1;
    private LatLng currentTipPoint = new LatLng(0.0d, 0.0d);
    private String preUrl = "";
    private String signUrl = "";
    private String uid = "";
    private String aid = "";
    private String statuscontent = "";
    private String useAddress = "";
    private String uselatitude = "";
    private String uselongtude = "";

    public static final class a extends fa2 implements Function1 {
        public int a;
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, fx fxVar) {
            super(1, fxVar);
            this.b = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(fx fxVar) {
            return ((a) create(fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final fx create(fx fxVar) {
            return new a(this.b, fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("IAlKeGxl1N9kGkNnOXze2GMKQ3IjY97fZAFIYiN63thjH09gJDHYkDEHU2Alf94=\n", "Q2gmFEwRu/8=\n"));
            }
            oy1.b(obj);
            pd1 pd1Var = pd1.a;
            return pd1Var.j(pd1.b(pd1Var, this.b, null, 2, null));
        }
    }

    public static final class b extends fa2 implements Function1 {
        public int a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, fx fxVar) {
            super(1, fxVar);
            this.b = str;
            this.c = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(fx fxVar) {
            return ((b) create(fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final fx create(fx fxVar) {
            return new b(this.b, this.c, fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("YMFS6+Y+K9sk0lv0sych3CPCW+GpOCHbJMlQ8akhIdwj11fzrmonlHHPS/OvJCE=\n", "A6A+h8ZKRPs=\n"));
            }
            oy1.b(obj);
            return pd1.a.j(this.b.length() == 0 ? pd1.b(pd1.a, this.c, null, 2, null) : pd1.a.a(this.c, this.b));
        }
    }

    public static final class c extends u01 implements Function1 {
        public static final c a = new c();

        public c() {
            super(1);
        }

        public final void a(Response response) {
            rt0.f(response, n72.a("gzY=\n", "6kICTwoxFro=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Response) obj);
            return pi2.a;
        }
    }

    public static final class d extends u01 implements Function1 {
        public static final d a = new d();

        public d() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("Xas=\n", "NN958SeNXdQ=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class e extends fa2 implements Function1 {
        public int a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, String str2, fx fxVar) {
            super(1, fxVar);
            this.b = str;
            this.c = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(fx fxVar) {
            return ((e) create(fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final fx create(fx fxVar) {
            return new e(this.b, this.c, fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("CPz/rzthO2VM7/awbngxYkv/9qV0ZzFlTPT9tXR+MWJL6vq3czU3Khny5rdyezE=\n", "a52TwxsVVEU=\n"));
            }
            oy1.b(obj);
            return pd1.a.j(this.b.length() == 0 ? pd1.b(pd1.a, this.c, null, 2, null) : pd1.a.a(this.c, this.b));
        }
    }

    public static final class f extends u01 implements Function1 {
        public static final f a = new f();

        public f() {
            super(1);
        }

        public final void a(en1 en1Var) {
            rt0.f(en1Var, n72.a("Xwg=\n", "NnxVU5WA6GY=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((en1) obj);
            return pi2.a;
        }
    }

    public static final class g extends fa2 implements Function1 {
        public int a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, String str2, fx fxVar) {
            super(1, fxVar);
            this.b = str;
            this.c = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(fx fxVar) {
            return ((g) create(fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final fx create(fx fxVar) {
            return new g(this.b, this.c, fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("0CbnteKSCBCUNe6qt4sCF5Ml7r+tlAIQlC7lr62NAheTMOKtqsYEX8Eo/q2riAI=\n", "s0eL2cLmZzA=\n"));
            }
            oy1.b(obj);
            return pd1.a.j(this.b.length() == 0 ? pd1.b(pd1.a, this.c, null, 2, null) : pd1.a.a(this.c, this.b));
        }
    }

    public static final class h extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;

        public static final class a extends fa2 implements Function1 {
            public int a;
            public final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, fx fxVar) {
                super(1, fxVar);
                this.b = str;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(fx fxVar) {
                return ((a) create(fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final fx create(fx fxVar) {
                return new a(this.b, fxVar);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("rSgaiu1SPJjpOxOVuEs2n+4rE4CiVDaY6SAYkKJNNp/uPh+SpQYw17wmA5KkSDY=\n", "zkl25s0mU7g=\n"));
                }
                oy1.b(obj);
                pd1 pd1Var = pd1.a;
                return pd1Var.j(pd1.b(pd1Var, this.b, null, 2, null));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return MapViewModel.this.new h(this.c, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((h) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                MapRepository mapRepositoryAccess$getRepository = MapViewModel.access$getRepository(MapViewModel.this);
                ResponseMutableLiveData<Response> signLiveData = MapViewModel.this.getSignLiveData();
                a aVar = new a(this.c, null);
                this.a = 1;
                if (MapRepository.request$default(mapRepositoryAccess$getRepository, signLiveData, false, null, aVar, this, 6, null) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("6alAzC2d/1etuknTeIT1UKqqScZim/VXraFC1mKC9VCqv0XUZcnzGPinWdRkh/U=\n", "isgsoA3pkHc=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final class i extends fa2 implements Function1 {
        public int a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, String str2, fx fxVar) {
            super(1, fxVar);
            this.b = str;
            this.c = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(fx fxVar) {
            return ((i) create(fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final fx create(fx fxVar) {
            return new i(this.b, this.c, fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("68zRn9BY3bWv39iAhUHXsqjP2JWfXte1r8TThZ9H17Ko2tSHmAzR+vrCyIeZQtc=\n", "iK298/AsspU=\n"));
            }
            oy1.b(obj);
            pd1 pd1Var = pd1.a;
            return pd1Var.j(pd1Var.a(this.b, this.c));
        }
    }

    public static final class j extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;

        public static final class a extends fa2 implements Function1 {
            public int a;
            public final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, fx fxVar) {
                super(1, fxVar);
                this.b = str;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(fx fxVar) {
                return ((a) create(fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final fx create(fx fxVar) {
                return new a(this.b, fxVar);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("x5RHNOxiYyyDh04ruXtpK4SXTj6jZGksg5xFLqN9aSuEgkIspDZvY9aaXiyleGk=\n", "pPUrWMwWDAw=\n"));
                }
                oy1.b(obj);
                pd1 pd1Var = pd1.a;
                return pd1Var.j(pd1Var.d(this.b));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return MapViewModel.this.new j(this.c, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((j) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                MapRepository mapRepositoryAccess$getRepository = MapViewModel.access$getRepository(MapViewModel.this);
                ResponseMutableLiveData<Response> loginLiveData = MapViewModel.this.getLoginLiveData();
                a aVar = new a(this.c, null);
                this.a = 1;
                if (MapRepository.request$default(mapRepositoryAccess$getRepository, loginLiveData, false, null, aVar, this, 4, null) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("xO9RpBbqmWiA/Fi7Q/OTb4fsWK5Z7JNogOdTvln1k2+H+VS8Xr6VJ9XhSLxf8JM=\n", "p449yDae9kg=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final /* synthetic */ MapRepository access$getRepository(MapViewModel mapViewModel) {
        return mapViewModel.getRepository();
    }

    public static /* synthetic */ Object analysis2$default(MapViewModel mapViewModel, String str, String str2, fx fxVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = "";
        }
        return mapViewModel.analysis2(str, str2, fxVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void analysisForSignTogether$default(MapViewModel mapViewModel, String str, String str2, Function1 function1, Function1 function12, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            function1 = c.a;
        }
        if ((i2 & 8) != 0) {
            function12 = d.a;
        }
        mapViewModel.analysisForSignTogether(str, str2, function1, function12);
    }

    public static /* synthetic */ Object preSign$default(MapViewModel mapViewModel, String str, String str2, fx fxVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = "";
        }
        return mapViewModel.preSign(str, str2, fxVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void preSignWebGet$default(MapViewModel mapViewModel, String str, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function1 = f.a;
        }
        mapViewModel.preSignWebGet(str, function1);
    }

    public static /* synthetic */ Object request$default(MapViewModel mapViewModel, String str, String str2, fx fxVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = "";
        }
        return mapViewModel.request(str, str2, fxVar);
    }

    public final Object analysis(String str, fx fxVar) {
        Object objRequest$default = MapRepository.request$default(getRepository(), this.analysisLiveData, false, null, new a(str, null), fxVar, 4, null);
        return objRequest$default == ut0.c() ? objRequest$default : pi2.a;
    }

    public final Object analysis2(String str, String str2, fx fxVar) {
        Object objRequest$default = MapRepository.request$default(getRepository(), new ResponseMutableLiveData(), false, null, new b(str2, str, null), fxVar, 4, null);
        return objRequest$default == ut0.c() ? objRequest$default : pi2.a;
    }

    public final void analysisForSignTogether(String str, String str2, Function1<? super Response, pi2> function1, Function1<? super String, pi2> function12) {
        rt0.f(str, n72.a("OiMc\n", "T1FwYhrlK5E=\n"));
        rt0.f(str2, n72.a("t1et1HeWEg==\n", "1DjCvx7zYdY=\n"));
        rt0.f(function1, n72.a("QJRlIe02Oytc\n", "L/o2VI5VXlg=\n"));
        rt0.f(function12, n72.a("lHdyUPPeUKqe\n", "+xk0MZqyJdg=\n"));
        pd1 pd1Var = pd1.a;
        pd1Var.k(pd1Var.a(str, str2), function1, function12);
    }

    public final String getAid() {
        return this.aid;
    }

    public final ResponseMutableLiveData<Response> getAnalysisLiveData() {
        return this.analysisLiveData;
    }

    public final String getCourseName() {
        return this.courseName;
    }

    public final int getCurrentPage() {
        return this.currentPage;
    }

    public final LatLng getCurrentTipPoint() {
        return this.currentTipPoint;
    }

    public final x3.a getDefault_My_Lating() {
        return this.default_My_Lating;
    }

    public final String getDefault_My_Location() {
        return this.default_My_Location;
    }

    public final x3.a getDefault_Sign_Lating() {
        return this.default_Sign_Lating;
    }

    public final String getDefault_Sign_Location() {
        return this.default_Sign_Location;
    }

    public final q81 getDefault_mark() {
        return this.default_mark;
    }

    public final ResponseMutableLiveData<Response> getLoginLiveData() {
        return this.loginLiveData;
    }

    public final defpackage.d getMLocationClient() {
        return this.mLocationClient;
    }

    public final AMapLocationClientOption getMLocationOption() {
        return this.mLocationOption;
    }

    public final q81 getMPoiMarker() {
        return this.mPoiMarker;
    }

    public final nm1 getPoiResult() {
        return this.poiResult;
    }

    public final om1 getPoiSearch() {
        return this.poiSearch;
    }

    public final ResponseMutableLiveData<Response> getPreSignLiveData() {
        return this.preSignLiveData;
    }

    public final String getPreUrl() {
        return this.preUrl;
    }

    public final Dialog getProgressDialog() {
        return this.progressDialog;
    }

    public final om1.c getQuery() {
        return this.query;
    }

    public final ResponseMutableLiveData<Response> getSignLiveData() {
        return this.signLiveData;
    }

    public final ResponseMutableLiveData<Response> getSignTogetherLiveData() {
        return this.signTogetherLiveData;
    }

    public final String getSignUrl() {
        return this.signUrl;
    }

    public final String getStatuscontent() {
        return this.statuscontent;
    }

    public final String getTip_City() {
        return this.Tip_City;
    }

    public final String getTip_address() {
        return this.Tip_address;
    }

    public final String getTip_name() {
        return this.Tip_name;
    }

    public final String getUid() {
        return this.uid;
    }

    public final String getUseAddress() {
        return this.useAddress;
    }

    public final String getUselatitude() {
        return this.uselatitude;
    }

    public final String getUselongtude() {
        return this.uselongtude;
    }

    public final Object preSign(String str, String str2, fx fxVar) {
        Object objRequest$default = MapRepository.request$default(getRepository(), this.preSignLiveData, false, null, new e(str2, str, null), fxVar, 4, null);
        return objRequest$default == ut0.c() ? objRequest$default : pi2.a;
    }

    public final void preSignWebGet(String str, Function1<? super en1, pi2> function1) {
        rt0.f(str, n72.a("GEw=\n", "cTh3XgF30bs=\n"));
        rt0.f(function1, n72.a("45NDfpizWyb/\n", "jP0QC/vQPlU=\n"));
        function1.invoke(mm0.a.f(str));
    }

    public final Object request(String str, String str2, fx fxVar) {
        Object objRequest$default = MapRepository.request$default(getRepository(), new ResponseMutableLiveData(), false, null, new g(str2, str, null), fxVar, 4, null);
        return objRequest$default == ut0.c() ? objRequest$default : pi2.a;
    }

    public final void setAid(String str) {
        rt0.f(str, n72.a("i58EGhL69A==\n", "t+xhbj/Fyuo=\n"));
        this.aid = str;
    }

    public final void setCourseName(String str) {
        this.courseName = str;
    }

    public final void setCurrentPage(int i2) {
        this.currentPage = i2;
    }

    public final void setCurrentTipPoint(LatLng latLng) {
        rt0.f(latLng, n72.a("LkjBUtwd6w==\n", "EjukJvEi1cw=\n"));
        this.currentTipPoint = latLng;
    }

    public final void setDefault_My_Lating(x3.a aVar) {
        this.default_My_Lating = aVar;
    }

    public final void setDefault_My_Location(String str) {
        this.default_My_Location = str;
    }

    public final void setDefault_Sign_Lating(x3.a aVar) {
        this.default_Sign_Lating = aVar;
    }

    public final void setDefault_Sign_Location(String str) {
        this.default_Sign_Location = str;
    }

    public final void setDefault_mark(q81 q81Var) {
        this.default_mark = q81Var;
    }

    public final void setMLocationClient(defpackage.d dVar) {
        this.mLocationClient = dVar;
    }

    public final void setMLocationOption(AMapLocationClientOption aMapLocationClientOption) {
        this.mLocationOption = aMapLocationClientOption;
    }

    public final void setMPoiMarker(q81 q81Var) {
        this.mPoiMarker = q81Var;
    }

    public final void setPoiResult(nm1 nm1Var) {
        this.poiResult = nm1Var;
    }

    public final void setPoiSearch(om1 om1Var) {
        this.poiSearch = om1Var;
    }

    public final void setPreUrl(String str) {
        rt0.f(str, n72.a("jdyCp/r8kw==\n", "sa/n09fDrVg=\n"));
        this.preUrl = str;
    }

    public final void setProgressDialog(Dialog dialog) {
        this.progressDialog = dialog;
    }

    public final void setQuery(om1.c cVar) {
        this.query = cVar;
    }

    public final void setSignUrl(String str) {
        rt0.f(str, n72.a("lHiFNbz1JA==\n", "qAvgQZHKGpY=\n"));
        this.signUrl = str;
    }

    public final void setStatuscontent(String str) {
        rt0.f(str, n72.a("WwDqo0jwsQ==\n", "Z3OP12XPj7Q=\n"));
        this.statuscontent = str;
    }

    public final void setTip_City(String str) {
        this.Tip_City = str;
    }

    public final void setTip_address(String str) {
        this.Tip_address = str;
    }

    public final void setTip_name(String str) {
        this.Tip_name = str;
    }

    public final void setUid(String str) {
        rt0.f(str, n72.a("jU2ypYjypw==\n", "sT7X0aXNmYk=\n"));
        this.uid = str;
    }

    public final void setUseAddress(String str) {
        rt0.f(str, n72.a("3yi7CM3qiQ==\n", "41vefODVt1E=\n"));
        this.useAddress = str;
    }

    public final void setUselatitude(String str) {
        rt0.f(str, n72.a("H04vbYa7Hg==\n", "Iz1KGauEIEU=\n"));
        this.uselatitude = str;
    }

    public final void setUselongtude(String str) {
        rt0.f(str, n72.a("mzuJWKzQow==\n", "p0jsLIHvnf0=\n"));
        this.uselongtude = str;
    }

    public final Object sign(String str, fx fxVar) {
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new h(str, null), 2, null);
        return pi2.a;
    }

    public final Object signTogether(String str, String str2, fx fxVar) {
        Object objRequest$default = MapRepository.request$default(getRepository(), this.signTogetherLiveData, false, null, new i(str, str2, null), fxVar, 4, null);
        return objRequest$default == ut0.c() ? objRequest$default : pi2.a;
    }

    public final void tryLogin(String str) {
        rt0.f(str, n72.a("kJ/0\n", "5e2YBl1rcNs=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new j(str, null), 2, null);
    }
}

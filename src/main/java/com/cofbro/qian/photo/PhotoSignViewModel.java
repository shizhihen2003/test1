package com.cofbro.qian.photo;

import android.content.Context;
import androidx.lifecycle.ViewModelKt;
import com.cofbro.hymvvmutils.base.BaseViewModel;
import com.cofbro.hymvvmutils.base.ResponseMutableLiveData;
import defpackage.eg;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fx;
import defpackage.n72;
import defpackage.oy1;
import defpackage.pd1;
import defpackage.pi2;
import defpackage.q40;
import defpackage.rt0;
import defpackage.ut0;
import java.io.File;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes.dex */
public final class PhotoSignViewModel extends BaseViewModel<PhotoSignRepository> {
    private final ResponseMutableLiveData<Response> tokenLiveData = new ResponseMutableLiveData<>();
    private final ResponseMutableLiveData<Response> uploadImageLiveData = new ResponseMutableLiveData<>();
    private final ResponseMutableLiveData<Response> signLiveData = new ResponseMutableLiveData<>();
    private final ResponseMutableLiveData<Response> analysisLiveData = new ResponseMutableLiveData<>();
    private final ResponseMutableLiveData<Response> attendanceLiveData = new ResponseMutableLiveData<>();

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
                throw new IllegalStateException(n72.a("qordZCHIxevumdR7dNHP7OmJ1G5uzs/r7oLffm7Xz+zpnNh8aZzJpLuExHxo0s8=\n", "yeuxCAG8qss=\n"));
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
                throw new IllegalStateException(n72.a("YW7D/DHh8C8lfcrjZPj6KCJtyvZ+5/ovJWbB5n7++igieMbkebX8YHBg2uR4+/o=\n", "Ag+vkBGVnw8=\n"));
            }
            oy1.b(obj);
            return pd1.a.j(this.b.length() == 0 ? pd1.b(pd1.a, this.c, null, 2, null) : pd1.a.a(this.c, this.b));
        }
    }

    public static final class c extends fa2 implements Function1 {
        public int a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, String str2, fx fxVar) {
            super(1, fxVar);
            this.b = str;
            this.c = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(fx fxVar) {
            return ((c) create(fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final fx create(fx fxVar) {
            return new c(this.b, this.c, fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("ivroYybm3A7O6eF8c//WCcn54Wlp4NYOzvLqeWn51gnJ7O17brLQQZv08Xtv/NY=\n", "6ZuEDwaSsy4=\n"));
            }
            oy1.b(obj);
            pd1 pd1Var = pd1.a;
            return pd1Var.j(pd1Var.a(this.b, this.c));
        }
    }

    public static final class d extends fa2 implements Function1 {
        public int a;
        public final /* synthetic */ Request b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Request request, fx fxVar) {
            super(1, fxVar);
            this.b = request;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(fx fxVar) {
            return ((d) create(fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final fx create(fx fxVar) {
            return new d(this.b, fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("8sQT69JtDgC21xr0h3QEB7HHGuGdawQAtswR8Z1yBAex0hbzmjkCT+PKCvObdwQ=\n", "kaV/h/IZYSA=\n"));
            }
            oy1.b(obj);
            return pd1.a.j(this.b);
        }
    }

    public static final class e extends fa2 implements Function2 {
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
                    throw new IllegalStateException(n72.a("pPXFypLp/6Dg5szVx/D1p+f2zMDd7/Wg4P3H0N329afn48DS2r3z77X73NLb8/U=\n", "x5SpprKdkIA=\n"));
                }
                oy1.b(obj);
                pd1 pd1Var = pd1.a;
                return pd1Var.j(pd1.b(pd1Var, this.b, null, 2, null));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return PhotoSignViewModel.this.new e(this.c, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((e) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                PhotoSignRepository photoSignRepositoryAccess$getRepository = PhotoSignViewModel.access$getRepository(PhotoSignViewModel.this);
                ResponseMutableLiveData<Response> signLiveData = PhotoSignViewModel.this.getSignLiveData();
                String strA = n72.a("5BCgYHG7nJq8WIs1\n", "Ar0Dhe0Tezc=\n");
                a aVar = new a(this.c, null);
                this.a = 1;
                if (PhotoSignRepository.request$default(photoSignRepositoryAccess$getRepository, signLiveData, false, strA, aVar, this, 2, null) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("iK5Zp9rybYnMvVC4j+tnjsutUK2V9GeJzKZbvZXtZ47LuFy/kqZhxpmgQL+T6Gc=\n", "6881y/qGAqk=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final class f extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;
        public final /* synthetic */ File d;

        public static final class a extends fa2 implements Function1 {
            public int a;
            public final /* synthetic */ String b;
            public final /* synthetic */ File c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, File file, fx fxVar) {
                super(1, fxVar);
                this.b = str;
                this.c = file;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(fx fxVar) {
                return ((a) create(fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final fx create(fx fxVar) {
                return new a(this.b, this.c, fxVar);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("UfRoXqCnmUwV52FB9b6TSxL3YVTvoZNMFfxqRO+4k0sS4m1G6POVA0D6cUbpvZM=\n", "MpUEMoDT9mw=\n"));
                }
                oy1.b(obj);
                return pd1.a.f(this.b, this.c);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, File file, fx fxVar) {
            super(2, fxVar);
            this.c = str;
            this.d = file;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return PhotoSignViewModel.this.new f(this.c, this.d, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((f) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                PhotoSignRepository photoSignRepositoryAccess$getRepository = PhotoSignViewModel.access$getRepository(PhotoSignViewModel.this);
                ResponseMutableLiveData<Response> uploadImageLiveData = PhotoSignViewModel.this.getUploadImageLiveData();
                a aVar = new a(this.c, this.d, null);
                this.a = 1;
                if (PhotoSignRepository.request$default(photoSignRepositoryAccess$getRepository, uploadImageLiveData, false, null, aVar, this, 6, null) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("Yn4b0Q4WjusmbRLOWw+E7CF9EttBEITrJnYZy0EJhOwhaB7JRkKCpHNwAslHDIQ=\n", "AR93vS5i4cs=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final /* synthetic */ PhotoSignRepository access$getRepository(PhotoSignViewModel photoSignViewModel) {
        return photoSignViewModel.getRepository();
    }

    public static /* synthetic */ Object analysis2$default(PhotoSignViewModel photoSignViewModel, String str, String str2, fx fxVar, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return photoSignViewModel.analysis2(str, str2, fxVar);
    }

    public final Object analysis(String str, fx fxVar) {
        Object objRequest$default = PhotoSignRepository.request$default(getRepository(), this.analysisLiveData, false, null, new a(str, null), fxVar, 4, null);
        return objRequest$default == ut0.c() ? objRequest$default : pi2.a;
    }

    public final Object analysis2(String str, String str2, fx fxVar) {
        Object objRequest$default = PhotoSignRepository.request$default(getRepository(), new ResponseMutableLiveData(), false, null, new b(str2, str, null), fxVar, 4, null);
        return objRequest$default == ut0.c() ? objRequest$default : pi2.a;
    }

    public final ResponseMutableLiveData<Response> getAnalysisLiveData() {
        return this.analysisLiveData;
    }

    public final Object getAttendanceList(String str, String str2, fx fxVar) {
        Object objRequest$default = PhotoSignRepository.request$default(getRepository(), this.attendanceLiveData, false, null, new c(str, str2, null), fxVar, 4, null);
        return objRequest$default == ut0.c() ? objRequest$default : pi2.a;
    }

    public final ResponseMutableLiveData<Response> getAttendanceLiveData() {
        return this.attendanceLiveData;
    }

    public final File getImageFile(Context context, String str) throws ExecutionException, InterruptedException {
        rt0.f(context, n72.a("4t2cedj5RA==\n", "gbLyDb2BMLY=\n"));
        rt0.f(str, n72.a("GccXghyuhVY=\n", "cKp25Xn79zo=\n"));
        Object obj = com.bumptech.glide.a.t(context).o().u0(str).x0(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
        rt0.e(obj, n72.a("BJd84v6/SdE=\n", "Y/IIytCRZ/g=\n"));
        return (File) obj;
    }

    public final ResponseMutableLiveData<Response> getSignLiveData() {
        return this.signLiveData;
    }

    public final ResponseMutableLiveData<Response> getTokenLiveData() {
        return this.tokenLiveData;
    }

    public final ResponseMutableLiveData<Response> getUploadImageLiveData() {
        return this.uploadImageLiveData;
    }

    public final Object requestToken(String str, fx fxVar) {
        Object objRequest$default = PhotoSignRepository.request$default(getRepository(), this.tokenLiveData, false, null, new d(pd1.b(pd1.a, str, null, 2, null), null), fxVar, 6, null);
        return objRequest$default == ut0.c() ? objRequest$default : pi2.a;
    }

    public final void sign(String str) {
        rt0.f(str, n72.a("/CPT\n", "iVG/PXk5eLI=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new e(str, null), 2, null);
    }

    public final void uploadImage(String str, File file) {
        rt0.f(str, n72.a("3kKi\n", "qzDO2jG9aCU=\n"));
        rt0.f(file, n72.a("9tu4Dg==\n", "kLLUa/RhrRk=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new f(str, file, null), 2, null);
    }
}

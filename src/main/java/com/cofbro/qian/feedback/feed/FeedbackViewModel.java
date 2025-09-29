package com.cofbro.qian.feedback.feed;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.cofbro.hymvvmutils.base.BaseViewModel;
import defpackage.ee0;
import defpackage.fw1;
import defpackage.j50;
import defpackage.ji0;
import defpackage.ke0;
import defpackage.ki0;
import defpackage.n72;
import defpackage.pi2;
import defpackage.rt0;
import defpackage.u01;
import defpackage.wq2;
import defpackage.xq2;
import defpackage.yq2;
import java.io.File;
import java.io.IOException;
import java.util.Stack;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class FeedbackViewModel extends BaseViewModel<FeedbackRepository> {
    private String zipCompressFilePath = "";
    private String zipImageFilePath = "";
    private String zipFileBase = "";
    private String externalCache = "";
    private String logFilePath = "";
    private MutableLiveData<Stack<wq2>> CompressQueue = new MutableLiveData<>();

    public static final class a extends u01 implements Function1 {
        public final /* synthetic */ xq2 a;

        /* renamed from: com.cofbro.qian.feedback.feed.FeedbackViewModel$a$a, reason: collision with other inner class name */
        public static final class C0055a implements xq2 {
            public final /* synthetic */ wq2 a;

            public C0055a(wq2 wq2Var) {
                this.a = wq2Var;
            }

            @Override // defpackage.xq2
            public void a(int i) {
            }

            @Override // defpackage.xq2
            public void b(int i) {
            }

            @Override // defpackage.xq2
            public void c(int i) {
            }

            @Override // defpackage.xq2
            public void onProgress(int i) {
            }

            @Override // defpackage.xq2
            public void onStart() {
            }

            @Override // defpackage.xq2
            public void onSuccess() {
                this.a.i(3);
            }
        }

        public static final class b implements xq2 {
            public final /* synthetic */ wq2 a;

            public b(wq2 wq2Var) {
                this.a = wq2Var;
            }

            @Override // defpackage.xq2
            public void a(int i) {
            }

            @Override // defpackage.xq2
            public void b(int i) {
            }

            @Override // defpackage.xq2
            public void c(int i) {
            }

            @Override // defpackage.xq2
            public void onProgress(int i) {
            }

            @Override // defpackage.xq2
            public void onStart() {
            }

            @Override // defpackage.xq2
            public void onSuccess() {
                this.a.i(3);
            }
        }

        public static final class c implements xq2 {
            public final /* synthetic */ wq2 a;

            public c(wq2 wq2Var) {
                this.a = wq2Var;
            }

            @Override // defpackage.xq2
            public void a(int i) {
            }

            @Override // defpackage.xq2
            public void b(int i) {
            }

            @Override // defpackage.xq2
            public void c(int i) {
            }

            @Override // defpackage.xq2
            public void onProgress(int i) {
            }

            @Override // defpackage.xq2
            public void onStart() {
            }

            @Override // defpackage.xq2
            public void onSuccess() {
                this.a.i(3);
            }
        }

        public /* synthetic */ class d {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[yq2.values().length];
                try {
                    iArr[yq2.a.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[yq2.b.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[yq2.c.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[yq2.d.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(xq2 xq2Var) {
            super(1);
            this.a = xq2Var;
        }

        public final void a(Stack stack) throws IOException {
            if (stack.isEmpty()) {
                return;
            }
            this.a.onStart();
            while (true) {
                if (stack.isEmpty()) {
                    break;
                }
                wq2 wq2Var = (wq2) stack.peek();
                int iC = wq2Var.c();
                if (iC == 0) {
                    j50.a(n72.a("HSgPXZbBKYp4QyMxBhipU5NCPwHP4m3QWC4=\n", "+KaEuipozDY=\n") + wq2Var.g(), wq2Var.g(), new Object[0]);
                    int i = d.a[wq2Var.h().ordinal()];
                    if (i == 1) {
                        ee0.a.l(wq2Var.b(), wq2Var.a(), new C0055a(wq2Var));
                    } else if (i == 2) {
                        ee0.a.m(wq2Var.f(), wq2Var.a(), new b(wq2Var));
                    } else if (i != 3 && i == 4) {
                        ee0.a.i(wq2Var.d(), wq2Var.a(), new c(wq2Var));
                    }
                } else if (iC == 3) {
                    stack.pop();
                    j50.a(n72.a("c5vyro9TxhQqjJvPvSdRSnO/366nSw==\n", "ljV+SAfD6vE=\n"), wq2Var.g(), new Object[0]);
                    this.a.c(wq2Var.e());
                } else if (iC == 4) {
                    j50.a(n72.a("gvQdboddp2HWkiIsFxD5foLwN2+bfA==\n", "Z3qWiTv0QsU=\n"), wq2Var.g(), new Object[0]);
                    this.a.a(wq2Var.e());
                } else if (iC == 5) {
                    j50.a(n72.a("Hdwjsb6WX0pE6lDQsvrIFB3ZFLGolg==\n", "+FO1Vwgec68=\n"), wq2Var.g(), new Object[0]);
                    this.a.b(wq2Var.e());
                    break;
                }
            }
            this.a.onSuccess();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws IOException {
            a((Stack) obj);
            return pi2.a;
        }
    }

    public static final class b implements Observer, ki0 {
        public final /* synthetic */ Function1 a;

        public b(Function1 function1) {
            rt0.f(function1, n72.a("rfn0pj6mrZg=\n", "y4yaxUrPwvY=\n"));
            this.a = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof ki0)) {
                return rt0.a(getFunctionDelegate(), ((ki0) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // defpackage.ki0
        public final ji0 getFunctionDelegate() {
            return this.a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    private final Boolean isValidEmail(String str) {
        fw1 fw1Var = new fw1(n72.a("1zxkiTKiHpu5ShyPN+0evKInfuVFmVLM81cInUbubsqt\n", "iWclpGjDM+E=\n"));
        if (str != null) {
            return Boolean.valueOf(fw1Var.a(str));
        }
        return null;
    }

    private final Boolean isValidPhoneNumber(String str) {
        fw1 fw1Var = new fw1(n72.a("XTXMYuBOw8M=\n", "A2moGdF/vuc=\n"));
        if (str != null) {
            return Boolean.valueOf(fw1Var.a(str));
        }
        return null;
    }

    public final void clearAllFiles() {
        if (rt0.a(this.zipCompressFilePath, "") || rt0.a(this.zipImageFilePath, "") || rt0.a(this.zipFileBase, "")) {
            return;
        }
        File file = new File(this.zipCompressFilePath);
        File file2 = new File(this.zipImageFilePath);
        File file3 = new File(this.zipFileBase);
        File file4 = new File(this.logFilePath);
        if (file.exists()) {
            ke0.e(file);
        }
        if (file2.exists()) {
            ke0.e(file2);
        }
        if (file3.exists()) {
            ke0.e(file3);
        }
        if (file4.exists()) {
            ke0.e(file4);
            file4.mkdirs();
        }
    }

    public final MutableLiveData<Stack<wq2>> getCompressQueue() {
        return this.CompressQueue;
    }

    public final String getExternalCache() {
        return this.externalCache;
    }

    public final void getExternalFilesName(Context context) {
        rt0.f(context, n72.a("H0hp2Ees4w==\n", "fCcHrCLUl60=\n"));
        ee0 ee0Var = ee0.a;
        this.logFilePath = ee0Var.h(context);
        this.zipCompressFilePath = ee0Var.f(context) + n72.a("8OqH43LqdtO0\n", "36zihhaIF7A=\n");
        this.zipImageFilePath = ee0Var.f(context) + n72.a("7biyKokM/i2rp6wXiwPCIac=\n", "wtTHSOhioUk=\n");
        this.zipFileBase = ee0Var.f(context) + n72.a("P75U0bl/peJ79kvdrQ==\n", "ENgxtN0dxIE=\n");
        this.externalCache = ee0Var.f(context);
    }

    public final String getLogFilePath() {
        return this.logFilePath;
    }

    public final String getZipCompressFilePath() {
        return this.zipCompressFilePath;
    }

    public final String getZipFileBase() {
        return this.zipFileBase;
    }

    public final String getZipImageFilePath() {
        return this.zipImageFilePath;
    }

    public final void initCompressObserver(AppCompatActivity appCompatActivity, xq2 xq2Var) {
        rt0.f(appCompatActivity, n72.a("5Qhwsq+3gA==\n", "hmcexsrP9EU=\n"));
        rt0.f(xq2Var, n72.a("958VGZeoqnE=\n", "m/ZmbfLGzwM=\n"));
        this.CompressQueue.observe(appCompatActivity, new b(new a(xq2Var)));
    }

    public final boolean isValidPhoneOrEmail(String str) {
        Boolean boolIsValidEmail = isValidEmail(str);
        Boolean bool = Boolean.TRUE;
        return rt0.a(boolIsValidEmail, bool) || rt0.a(isValidPhoneNumber(str), bool);
    }

    public final void setCompressQueue(MutableLiveData<Stack<wq2>> mutableLiveData) {
        rt0.f(mutableLiveData, n72.a("EwvGLi+5QA==\n", "L3ijWgKGfms=\n"));
        this.CompressQueue = mutableLiveData;
    }

    public final void setExternalCache(String str) {
        rt0.f(str, n72.a("EJ7N91kiaA==\n", "LO2og3QdVo8=\n"));
        this.externalCache = str;
    }

    public final void setLogFilePath(String str) {
        rt0.f(str, n72.a("wQ+n7vskww==\n", "/XzCmtYb/bQ=\n"));
        this.logFilePath = str;
    }

    public final void setZipCompressFilePath(String str) {
        rt0.f(str, n72.a("egzKL8Y55Q==\n", "Rn+vW+sG20A=\n"));
        this.zipCompressFilePath = str;
    }

    public final void setZipFileBase(String str) {
        rt0.f(str, n72.a("IwxaF3GqCw==\n", "H38/Y1yVNRE=\n"));
        this.zipFileBase = str;
    }

    public final void setZipImageFilePath(String str) {
        rt0.f(str, n72.a("zBumNd/KFg==\n", "8GjDQfL1KJk=\n"));
        this.zipImageFilePath = str;
    }
}

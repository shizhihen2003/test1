package defpackage;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation$Callback;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import cn.leancloud.utils.NotificationCompat;
import defpackage.vo2;
import java.util.List;

/* loaded from: classes.dex */
public final class g01 {
    public static final g01 a = new g01();
    public static int b;
    public static ViewTreeObserver.OnGlobalLayoutListener c;
    public static int d;
    public static int e;
    public static int f;

    public interface a {
        void a(int i);
    }

    public interface b {
        void a(int i, boolean z);
    }

    public static final class c implements View.OnAttachStateChangeListener {
        public final /* synthetic */ b a;

        public c(b bVar) {
            this.a = bVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            rt0.f(view, n72.a("nA==\n", "6gyHIIktVn0=\n"));
            vo2 vo2VarI = tl2.I(view);
            rt0.c(vo2VarI);
            int i = vo2VarI.f(vo2.m.d()).d;
            boolean z = vo2VarI.r(vo2.m.d()) && vo2VarI.f(vo2.m.d()).d > 0;
            if (i > 0) {
                this.a.a(i, z);
            } else {
                this.a.a(g01.a.h(), z);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            rt0.f(view, n72.a("bA==\n", "Gu1o7wDzWJM=\n"));
        }
    }

    public static final class d extends WindowInsetsAnimation$Callback {
        public final /* synthetic */ a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(a aVar) {
            super(0);
            this.a = aVar;
        }

        public WindowInsets onProgress(WindowInsets windowInsets, List list) {
            rt0.f(windowInsets, n72.a("5VOEVzVmts3hX55A\n", "kjrqM1oR/6M=\n"));
            rt0.f(list, n72.a("mH/jmg==\n", "9BaQ7lSgnnU=\n"));
            int iMax = windowInsets.getInsets(vo2.m.a()).bottom;
            int i = windowInsets.getInsets(vo2.m.d()).bottom;
            g01.a.o(i);
            if (windowInsets.isVisible(vo2.m.d()) && windowInsets.getInsets(vo2.m.d()).bottom > 0) {
                iMax = Math.max(iMax - i, 0);
            }
            this.a.a(iMax);
            g01.f = iMax;
            return windowInsets;
        }
    }

    public static final class e implements b {
        public final /* synthetic */ FrameLayout a;

        public e(FrameLayout frameLayout) {
            this.a = frameLayout;
        }

        @Override // g01.b
        public void a(int i, boolean z) {
            g01.a.o(i);
            this.a.getViewTreeObserver().addOnGlobalLayoutListener(g01.c);
        }
    }

    public static final void m(Activity activity, a aVar) {
        rt0.f(activity, n72.a("eloaL/dzvGsn\n", "Xjt5W54F1R8=\n"));
        rt0.f(aVar, n72.a("7MDc5CvNJ/+6\n", "yKy1l1+oSZo=\n"));
        int iF = a.f(activity);
        if (b != iF) {
            aVar.a(iF);
            f = iF;
            b = iF;
        }
    }

    public final void e(Context context, View view) {
        rt0.f(context, n72.a("SvHMxCX7tA==\n", "KZ6isECDwNw=\n"));
        rt0.f(view, n72.a("uPI8zw==\n", "zptZuH5lKms=\n"));
        Object systemService = context.getSystemService(n72.a("otmXVnYlZFi/34hH\n", "y7fnIwJ6CT0=\n"));
        rt0.d(systemService, n72.a("+oxKT1eiRk76llIDFaQHQ/WKUgMDrgdO+5cLTQKtSwDggFZGV6BJROaWT0dZt05F49dPTQe0U03x\njU5ME+9uTuSMUm4StU9P8LRHTRamQlI=\n", "lPkmI3fBJyA=\n"));
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public final int f(Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        if (decorView == null) {
            return b;
        }
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int iAbs = Math.abs(decorView.getBottom() - rect.bottom);
        if (iAbs > d) {
            return iAbs - e;
        }
        e = iAbs;
        return 0;
    }

    public final int g() {
        return d;
    }

    public final int h() {
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier(n72.a("MU1NUFFsbjowQmRbV39FOzpFXFFC\n", "Xyw7OTYNGlM=\n"), n72.a("L90R/Kc=\n", "S7R8mclsbSc=\n"), n72.a("XtkxHW1Jlg==\n", "P7dVbwIg8kI=\n"));
        if (identifier != 0) {
            return system.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public final void i(Activity activity, b bVar) {
        View decorView = activity.getWindow().getDecorView();
        rt0.e(decorView, n72.a("QGEmN6IVCJpxbTcE71hJxg4=\n", "JwRSc8d2Z+g=\n"));
        if (!decorView.isAttachedToWindow()) {
            decorView.addOnAttachStateChangeListener(new c(bVar));
            return;
        }
        vo2 vo2VarI = tl2.I(decorView);
        rt0.c(vo2VarI);
        int i = vo2VarI.f(vo2.m.d()).d;
        boolean z = vo2VarI.r(vo2.m.d()) && vo2VarI.f(vo2.m.d()).d > 0;
        if (i > 0) {
            bVar.a(i, z);
        } else {
            bVar.a(h(), z);
        }
    }

    public final void j(Context context, View view) {
        rt0.f(context, n72.a("lZcsjDRlPg==\n", "9vhC+FEdSnA=\n"));
        rt0.f(view, n72.a("4ccW0g==\n", "l65zpd4QAXY=\n"));
        if (f != 0) {
            Object systemService = context.getSystemService(n72.a("AccV30bWvPscwQrO\n", "aKllqjKJ0Z4=\n"));
            rt0.d(systemService, n72.a("YRG+DgRxWgthC6ZCRncbBm4XpkJQfRsLYAr/DFF+V0V7HaIHBHNVAX0LuwYKZFIAeEq7DFRnTwhq\nELoNQDxyC38Rpi9BZlMKaymzDEV1Xhc=\n", "D2TSYiQSO2U=\n"));
            ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public final void k(Activity activity, a aVar) {
        activity.getWindow().getDecorView().setWindowInsetsAnimationCallback(d01.a(new d(aVar)));
    }

    public final void l(final Activity activity, final a aVar) {
        if ((activity.getWindow().getAttributes().flags & NotificationCompat.FLAG_GROUP_SUMMARY) != 0) {
            activity.getWindow().clearFlags(NotificationCompat.FLAG_GROUP_SUMMARY);
        }
        FrameLayout frameLayout = (FrameLayout) activity.findViewById(R.id.content);
        b = f(activity);
        c = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: f01
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                g01.m(activity, aVar);
            }
        };
        d = h();
        i(activity, new e(frameLayout));
    }

    public final void n(Activity activity, a aVar) {
        rt0.f(activity, n72.a("xxE0jcW8lgM=\n", "pnJA5LPV4no=\n"));
        rt0.f(aVar, n72.a("MlDm5qmNWW8=\n", "XjmVkszjPB0=\n"));
        if (Build.VERSION.SDK_INT >= 30) {
            k(activity, aVar);
        } else {
            l(activity, aVar);
        }
    }

    public final void o(int i) {
        d = i;
    }

    public final void p(Context context, EditText editText) {
        rt0.f(context, n72.a("/62+xvQkew==\n", "nMLQspFcD+A=\n"));
        rt0.f(editText, n72.a("XtL7kNwPO4s=\n", "O7aS5IhqQ/8=\n"));
        Object systemService = context.getSystemService(n72.a("EmcTvYSKyxEPYQys\n", "ewljyPDVpnQ=\n"));
        rt0.d(systemService, n72.a("2s53QwMo1ira1G8PQS6XJ9XIbw9XJJcq29U2QVYn22TAwmtKAyrZIMbUcksNPd4hw5VyQVM+wynR\nz3NAR2X+KsTOb2JGP98r0PZ6QUIs0jY=\n", "tLsbLyNLt0Q=\n"));
        ((InputMethodManager) systemService).showSoftInput(editText, 1);
    }

    public final void q(Activity activity) {
        rt0.f(activity, n72.a("jBBrx7NEelg=\n", "7XMfrsUtDiE=\n"));
        c = null;
        View viewFindViewById = activity.getWindow().getDecorView().findViewById(R.id.content);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.getViewTreeObserver().removeGlobalOnLayoutListener(c);
    }
}

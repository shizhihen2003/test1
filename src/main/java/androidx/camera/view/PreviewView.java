package androidx.camera.view;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Rational;
import android.util.Size;
import android.view.Display;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.core.m;
import androidx.camera.core.q;
import androidx.camera.view.c;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.react.uimanager.ViewProps;
import defpackage.b41;
import defpackage.cj1;
import defpackage.cm;
import defpackage.da2;
import defpackage.ea2;
import defpackage.eb1;
import defpackage.jo1;
import defpackage.no1;
import defpackage.p30;
import defpackage.pm2;
import defpackage.tl2;
import defpackage.vm;
import defpackage.wm;
import defpackage.yw;
import defpackage.zd2;
import defpackage.zf2;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class PreviewView extends FrameLayout {
    public static final d r = d.PERFORMANCE;
    public d a;
    public androidx.camera.view.c b;
    public final androidx.camera.view.b c;
    public boolean d;
    public final MutableLiveData e;
    public final AtomicReference f;
    public no1 g;
    public final ScaleGestureDetector i;
    public vm j;
    public MotionEvent m;
    public final c n;
    public final View.OnLayoutChangeListener p;
    public final m.c q;

    public class a implements m.c {
        public a() {
        }

        @Override // androidx.camera.core.m.c
        public void a(final q qVar) {
            androidx.camera.view.c dVar;
            if (!zd2.b()) {
                yw.g(PreviewView.this.getContext()).execute(new Runnable() { // from class: ko1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.e(qVar);
                    }
                });
                return;
            }
            b41.a("PreviewView", "Surface requested by Preview.");
            final wm wmVarJ = qVar.j();
            PreviewView.this.j = wmVarJ.m();
            qVar.w(yw.g(PreviewView.this.getContext()), new q.h() { // from class: lo1
                @Override // androidx.camera.core.q.h
                public final void a(q.g gVar) {
                    this.a.f(wmVarJ, qVar, gVar);
                }
            });
            PreviewView previewView = PreviewView.this;
            if (PreviewView.f(qVar, previewView.a)) {
                PreviewView previewView2 = PreviewView.this;
                dVar = new androidx.camera.view.e(previewView2, previewView2.c);
            } else {
                PreviewView previewView3 = PreviewView.this;
                dVar = new androidx.camera.view.d(previewView3, previewView3.c);
            }
            previewView.b = dVar;
            vm vmVarM = wmVarJ.m();
            PreviewView previewView4 = PreviewView.this;
            final androidx.camera.view.a aVar = new androidx.camera.view.a(vmVarM, previewView4.e, previewView4.b);
            PreviewView.this.f.set(aVar);
            wmVarJ.g().a(yw.g(PreviewView.this.getContext()), aVar);
            PreviewView.this.b.g(qVar, new c.a() { // from class: mo1
                @Override // androidx.camera.view.c.a
                public final void a() {
                    this.a.g(aVar, wmVarJ);
                }
            });
            PreviewView.this.getClass();
        }

        public final /* synthetic */ void e(q qVar) {
            PreviewView.this.q.a(qVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final /* synthetic */ void f(defpackage.wm r4, androidx.camera.core.q r5, androidx.camera.core.q.g r6) {
            /*
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "Preview transformation info updated. "
                r0.append(r1)
                r0.append(r6)
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "PreviewView"
                defpackage.b41.a(r1, r0)
                vm r4 = r4.m()
                java.lang.Integer r4 = r4.c()
                r0 = 0
                r2 = 1
                if (r4 != 0) goto L29
                java.lang.String r4 = "The lens facing is null, probably an external."
                defpackage.b41.k(r1, r4)
            L27:
                r4 = r2
                goto L31
            L29:
                int r4 = r4.intValue()
                if (r4 != 0) goto L30
                goto L27
            L30:
                r4 = r0
            L31:
                androidx.camera.view.PreviewView r1 = androidx.camera.view.PreviewView.this
                androidx.camera.view.b r1 = r1.c
                android.util.Size r5 = r5.l()
                r1.p(r6, r5, r4)
                int r4 = r6.c()
                r5 = -1
                if (r4 == r5) goto L51
                androidx.camera.view.PreviewView r4 = androidx.camera.view.PreviewView.this
                androidx.camera.view.c r5 = r4.b
                if (r5 == 0) goto L4e
                boolean r5 = r5 instanceof androidx.camera.view.d
                if (r5 == 0) goto L4e
                goto L51
            L4e:
                r4.d = r0
                goto L55
            L51:
                androidx.camera.view.PreviewView r4 = androidx.camera.view.PreviewView.this
                r4.d = r2
            L55:
                androidx.camera.view.PreviewView r4 = androidx.camera.view.PreviewView.this
                r4.i()
                androidx.camera.view.PreviewView r4 = androidx.camera.view.PreviewView.this
                r4.e()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.view.PreviewView.a.f(wm, androidx.camera.core.q, androidx.camera.core.q$g):void");
        }

        public final /* synthetic */ void g(androidx.camera.view.a aVar, wm wmVar) {
            if (jo1.a(PreviewView.this.f, aVar, null)) {
                aVar.l(g.IDLE);
            }
            aVar.f();
            wmVar.g().b(aVar);
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[d.values().length];
            b = iArr;
            try {
                iArr[d.COMPATIBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[d.PERFORMANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[f.values().length];
            a = iArr2;
            try {
                iArr2[f.FILL_END.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[f.FILL_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[f.FILL_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[f.FIT_END.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[f.FIT_CENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[f.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public class c implements DisplayManager.DisplayListener {
        public c() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            Display display = PreviewView.this.getDisplay();
            if (display == null || display.getDisplayId() != i) {
                return;
            }
            PreviewView.this.i();
            PreviewView.this.e();
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }
    }

    public enum d {
        PERFORMANCE(0),
        COMPATIBLE(1);

        public final int a;

        d(int i) {
            this.a = i;
        }

        public static d a(int i) {
            for (d dVar : values()) {
                if (dVar.a == i) {
                    return dVar;
                }
            }
            throw new IllegalArgumentException("Unknown implementation mode id " + i);
        }

        public int b() {
            return this.a;
        }
    }

    public class e extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public e() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            PreviewView.this.getClass();
            return true;
        }
    }

    public enum f {
        FILL_START(0),
        FILL_CENTER(1),
        FILL_END(2),
        FIT_START(3),
        FIT_CENTER(4),
        FIT_END(5);

        public final int a;

        f(int i2) {
            this.a = i2;
        }

        public static f a(int i2) {
            for (f fVar : values()) {
                if (fVar.a == i2) {
                    return fVar;
                }
            }
            throw new IllegalArgumentException("Unknown scale type id " + i2);
        }

        public int b() {
            return this.a;
        }
    }

    public enum g {
        IDLE,
        STREAMING
    }

    public PreviewView(Context context) {
        this(context, null);
    }

    public static boolean f(q qVar, d dVar) {
        int i;
        boolean zEquals = qVar.j().m().e().equals("androidx.camera.camera2.legacy");
        boolean z = (p30.a(ea2.class) == null && p30.a(da2.class) == null) ? false : true;
        if (qVar.m() || Build.VERSION.SDK_INT <= 24 || zEquals || z || (i = b.b[dVar.ordinal()]) == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        throw new IllegalArgumentException("Invalid implementation mode: " + dVar);
    }

    private DisplayManager getDisplayManager() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return (DisplayManager) context.getApplicationContext().getSystemService(ViewProps.DISPLAY);
    }

    private int getViewPortScaleType() {
        switch (b.a[getScaleType().ordinal()]) {
            case 1:
                return 2;
            case 2:
                return 1;
            case 3:
                return 0;
            case 4:
            case 5:
            case 6:
                return 3;
            default:
                throw new IllegalStateException("Unexpected scale type: " + getScaleType());
        }
    }

    public final void b(boolean z) {
        zd2.a();
        getDisplay();
        getViewPort();
    }

    public pm2 c(int i) {
        zd2.a();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        return new pm2.a(new Rational(getWidth(), getHeight()), i).c(getViewPortScaleType()).b(getLayoutDirection()).a();
    }

    public final /* synthetic */ void d(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i3 - i == i7 - i5 && i4 - i2 == i8 - i6) {
            return;
        }
        e();
        b(true);
    }

    public void e() {
        zd2.a();
        androidx.camera.view.c cVar = this.b;
        if (cVar != null) {
            cVar.h();
        }
        this.g.e(new Size(getWidth(), getHeight()), getLayoutDirection());
    }

    public final void g() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.registerDisplayListener(this.n, new Handler(Looper.getMainLooper()));
    }

    public Bitmap getBitmap() {
        zd2.a();
        androidx.camera.view.c cVar = this.b;
        if (cVar == null) {
            return null;
        }
        return cVar.a();
    }

    public cm getController() {
        zd2.a();
        return null;
    }

    public d getImplementationMode() {
        zd2.a();
        return this.a;
    }

    public eb1 getMeteringPointFactory() {
        zd2.a();
        return this.g;
    }

    public cj1 getOutputTransform() {
        Matrix matrixH;
        zd2.a();
        try {
            matrixH = this.c.h(new Size(getWidth(), getHeight()), getLayoutDirection());
        } catch (IllegalStateException unused) {
            matrixH = null;
        }
        Rect rectG = this.c.g();
        if (matrixH == null || rectG == null) {
            b41.a("PreviewView", "Transform info is not ready");
            return null;
        }
        matrixH.preConcat(zf2.a(rectG));
        if (this.b instanceof androidx.camera.view.e) {
            matrixH.postConcat(getMatrix());
        } else {
            b41.k("PreviewView", "PreviewView needs to be in COMPATIBLE mode for the transform to work correctly.");
        }
        return new cj1(matrixH, new Size(rectG.width(), rectG.height()));
    }

    public LiveData<g> getPreviewStreamState() {
        return this.e;
    }

    public f getScaleType() {
        zd2.a();
        return this.c.f();
    }

    public m.c getSurfaceProvider() {
        zd2.a();
        return this.q;
    }

    public pm2 getViewPort() {
        zd2.a();
        if (getDisplay() == null) {
            return null;
        }
        return c(getDisplay().getRotation());
    }

    public final void h() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.unregisterDisplayListener(this.n);
    }

    public void i() {
        Display display;
        vm vmVar;
        if (!this.d || (display = getDisplay()) == null || (vmVar = this.j) == null) {
            return;
        }
        this.c.m(vmVar.f(display.getRotation()), display.getRotation());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        i();
        g();
        addOnLayoutChangeListener(this.p);
        androidx.camera.view.c cVar = this.b;
        if (cVar != null) {
            cVar.d();
        }
        b(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.p);
        androidx.camera.view.c cVar = this.b;
        if (cVar != null) {
            cVar.e();
        }
        h();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean performClick() {
        this.m = null;
        return super.performClick();
    }

    public void setController(cm cmVar) {
        zd2.a();
        b(false);
    }

    public void setImplementationMode(d dVar) {
        zd2.a();
        this.a = dVar;
        d dVar2 = d.PERFORMANCE;
    }

    public void setScaleType(f fVar) {
        zd2.a();
        this.c.o(fVar);
        e();
        b(false);
    }

    public PreviewView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PreviewView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public PreviewView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        d dVar = r;
        this.a = dVar;
        androidx.camera.view.b bVar = new androidx.camera.view.b();
        this.c = bVar;
        this.d = true;
        this.e = new MutableLiveData(g.IDLE);
        this.f = new AtomicReference();
        this.g = new no1(bVar);
        this.n = new c();
        this.p = new View.OnLayoutChangeListener() { // from class: io1
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                this.a.d(view, i3, i4, i5, i6, i7, i8, i9, i10);
            }
        };
        this.q = new a();
        zd2.a();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.PreviewView, i, i2);
        tl2.p0(this, context, R$styleable.PreviewView, attributeSet, typedArrayObtainStyledAttributes, i, i2);
        try {
            setScaleType(f.a(typedArrayObtainStyledAttributes.getInteger(R$styleable.PreviewView_scaleType, bVar.f().b())));
            setImplementationMode(d.a(typedArrayObtainStyledAttributes.getInteger(R$styleable.PreviewView_implementationMode, dVar.b())));
            typedArrayObtainStyledAttributes.recycle();
            this.i = new ScaleGestureDetector(context, new e());
            if (getBackground() == null) {
                setBackgroundColor(yw.b(getContext(), R.color.black));
            }
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}

package com.luck.lib.camerax;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.display.DisplayManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Display;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.camera.core.f;
import androidx.camera.core.i;
import androidx.camera.core.m;
import androidx.camera.core.s;
import androidx.camera.view.PreviewView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.facebook.react.uimanager.ViewProps;
import com.google.common.util.concurrent.ListenableFuture;
import com.luck.lib.camerax.widget.CaptureLayout;
import com.luck.lib.camerax.widget.FocusImageView;
import defpackage.am;
import defpackage.ce0;
import defpackage.er2;
import defpackage.fp;
import defpackage.gf0;
import defpackage.h42;
import defpackage.ho;
import defpackage.i20;
import defpackage.ij;
import defpackage.io;
import defpackage.k42;
import defpackage.lk;
import defpackage.lk1;
import defpackage.ln;
import defpackage.mp0;
import defpackage.ms;
import defpackage.qk1;
import defpackage.rj2;
import defpackage.sf0;
import defpackage.so0;
import defpackage.um;
import defpackage.xm;
import defpackage.yn;
import defpackage.yw;
import defpackage.zg2;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class CustomCameraView extends RelativeLayout implements ho.a {
    public boolean A;
    public long B;
    public xm C;
    public ms D;
    public so0 E;
    public ImageView F;
    public View G;
    public ImageView H;
    public ImageView I;
    public TextView J;
    public CaptureLayout K;
    public MediaPlayer L;
    public TextureView M;
    public DisplayManager N;
    public l O;
    public ho P;
    public um Q;
    public am R;
    public FocusImageView S;
    public Executor T;
    public Activity U;
    public final TextureView.SurfaceTextureListener V;
    public int a;
    public PreviewView b;
    public androidx.camera.lifecycle.b c;
    public androidx.camera.core.i d;
    public androidx.camera.core.f e;
    public s f;
    public int g;
    public int i;
    public String j;
    public String m;
    public int n;
    public int p;
    public int q;
    public boolean r;
    public String s;
    public String t;
    public String u;
    public String v;
    public int w;
    public int x;
    public boolean y;
    public boolean z;

    public class a implements MediaPlayer.OnVideoSizeChangedListener {
        public a() {
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            CustomCameraView.this.x0(r1.L.getVideoWidth(), CustomCameraView.this.L.getVideoHeight());
        }
    }

    public class b implements MediaPlayer.OnPreparedListener {
        public b() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
            CustomCameraView.this.L.start();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Display display;
            if (CustomCameraView.this.b == null || (display = CustomCameraView.this.b.getDisplay()) == null) {
                return;
            }
            CustomCameraView.this.g = display.getDisplayId();
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CustomCameraView.this.w0();
        }
    }

    public class e implements fp {

        public class a implements s.g {
            public a() {
            }

            @Override // androidx.camera.core.s.g
            public void a(int i, String str, Throwable th) {
                if (CustomCameraView.this.C != null) {
                    if (i == 6 || i == 2) {
                        e.this.c(0L);
                    } else {
                        CustomCameraView.this.C.a(i, str, th);
                    }
                }
            }

            @Override // androidx.camera.core.s.g
            public void b(s.i iVar) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
                if (CustomCameraView.this.B < (CustomCameraView.this.q <= 0 ? 1500L : CustomCameraView.this.q) || iVar.a() == null) {
                    return;
                }
                Uri uriA = iVar.a();
                h42.b(CustomCameraView.this.U.getIntent(), uriA);
                String string = ce0.i(uriA.toString()) ? uriA.toString() : uriA.getPath();
                CustomCameraView.this.M.setVisibility(0);
                CustomCameraView.this.J.setVisibility(8);
                if (CustomCameraView.this.M.isAvailable()) {
                    CustomCameraView.this.t0(string);
                } else {
                    CustomCameraView.this.M.setSurfaceTextureListener(CustomCameraView.this.V);
                }
            }
        }

        public e() {
        }

        @Override // defpackage.fp
        public void a(long j) {
            if (CustomCameraView.this.r && CustomCameraView.this.J.getVisibility() == 0) {
                Locale locale = Locale.getDefault();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                String str = String.format(locale, "%02d:%02d", Long.valueOf(timeUnit.toMinutes(j)), Long.valueOf(timeUnit.toSeconds(j) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(j))));
                if (!TextUtils.equals(str, CustomCameraView.this.J.getText())) {
                    CustomCameraView.this.J.setText(str);
                }
                if (TextUtils.equals("00:00", CustomCameraView.this.J.getText())) {
                    CustomCameraView.this.J.setVisibility(8);
                }
            }
        }

        @Override // defpackage.fp
        public void b(float f) {
        }

        @Override // defpackage.fp
        public void c(long j) {
            CustomCameraView.this.B = j;
            CustomCameraView.this.H.setVisibility(0);
            CustomCameraView.this.I.setVisibility(0);
            CustomCameraView.this.J.setVisibility(8);
            CustomCameraView.this.K.k();
            CustomCameraView.this.K.setTextWithAnimation(CustomCameraView.this.getContext().getString(R$string.picture_recording_time_is_short));
            CustomCameraView.this.f.i0();
        }

        @Override // defpackage.fp
        public void d() throws IllegalStateException {
            if (!CustomCameraView.this.c.j(CustomCameraView.this.f)) {
                CustomCameraView.this.b0();
            }
            CustomCameraView.this.w = 4;
            CustomCameraView.this.H.setVisibility(4);
            CustomCameraView.this.I.setVisibility(4);
            CustomCameraView.this.J.setVisibility(CustomCameraView.this.r ? 0 : 8);
            CustomCameraView.this.f.d0(new s.h.a(CustomCameraView.this.m0() ? ce0.f(CustomCameraView.this.getContext(), true) : ce0.c(CustomCameraView.this.getContext(), 2, CustomCameraView.this.m, CustomCameraView.this.u, CustomCameraView.this.j)).a(), CustomCameraView.this.T, new a());
        }

        @Override // defpackage.fp
        public void e(long j) {
            CustomCameraView.this.B = j;
            try {
                CustomCameraView.this.f.i0();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // defpackage.fp
        public void f() {
            if (!CustomCameraView.this.c.j(CustomCameraView.this.d)) {
                CustomCameraView.this.Z();
            }
            CustomCameraView.this.w = 1;
            CustomCameraView.this.K.setButtonCaptureEnabled(false);
            CustomCameraView.this.H.setVisibility(4);
            CustomCameraView.this.I.setVisibility(4);
            CustomCameraView.this.J.setVisibility(8);
            i.k kVar = new i.k();
            kVar.d(CustomCameraView.this.l0());
            i.n nVarA = new i.n.a(CustomCameraView.this.m0() ? ce0.f(CustomCameraView.this.getContext(), false) : ce0.c(CustomCameraView.this.getContext(), 1, CustomCameraView.this.m, CustomCameraView.this.s, CustomCameraView.this.j)).b(kVar).a();
            androidx.camera.core.i iVar = CustomCameraView.this.d;
            Executor executor = CustomCameraView.this.T;
            CustomCameraView customCameraView = CustomCameraView.this;
            iVar.B0(nVarA, executor, new m(customCameraView, customCameraView.F, CustomCameraView.this.G, CustomCameraView.this.K, CustomCameraView.this.E, CustomCameraView.this.C));
        }
    }

    public class f implements zg2 {
        public f() {
        }

        @Override // defpackage.zg2
        public void a() throws IllegalStateException, FileNotFoundException {
            String strA = h42.a(CustomCameraView.this.U.getIntent());
            if (CustomCameraView.this.m0()) {
                CustomCameraView customCameraView = CustomCameraView.this;
                strA = customCameraView.k0(customCameraView.U, strA);
            } else if (CustomCameraView.this.j0() && CustomCameraView.this.l0()) {
                File fileC = ce0.c(CustomCameraView.this.getContext(), 1, CustomCameraView.this.m, CustomCameraView.this.s, CustomCameraView.this.j);
                if (ce0.b(CustomCameraView.this.U, strA, fileC.getAbsolutePath())) {
                    strA = fileC.getAbsolutePath();
                    h42.b(CustomCameraView.this.U.getIntent(), Uri.fromFile(fileC));
                }
            }
            if (!CustomCameraView.this.j0()) {
                CustomCameraView.this.v0();
                if (CustomCameraView.this.C != null) {
                    CustomCameraView.this.C.c(strA);
                    return;
                }
                return;
            }
            CustomCameraView.this.F.setVisibility(4);
            CustomCameraView.this.G.setAlpha(0.0f);
            if (CustomCameraView.this.C != null) {
                CustomCameraView.this.C.b(strA);
            }
        }

        @Override // defpackage.zg2
        public void cancel() {
            CustomCameraView.this.o0();
        }
    }

    public class g implements ms {
        public g() {
        }

        @Override // defpackage.ms
        public void onClick() {
            if (CustomCameraView.this.D != null) {
                CustomCameraView.this.D.onClick();
            }
        }
    }

    public class h implements qk1 {
        public h() {
        }

        @Override // defpackage.qk1
        public void a() {
            CustomCameraView.this.e0();
        }

        @Override // defpackage.qk1
        public void b() {
            k42.a(CustomCameraView.this.U, 1102);
        }
    }

    public class i implements Runnable {
        public final /* synthetic */ ListenableFuture a;

        public i(ListenableFuture listenableFuture) {
            this.a = listenableFuture;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                CustomCameraView.this.c = (androidx.camera.lifecycle.b) this.a.get();
                CustomCameraView.this.a0();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public class j implements io.c {
        public final /* synthetic */ LiveData a;

        public class a implements Runnable {
            public final /* synthetic */ ListenableFuture a;

            public a(ListenableFuture listenableFuture) {
                this.a = listenableFuture;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    sf0 sf0Var = (sf0) this.a.get();
                    CustomCameraView.this.S.setDisappear(true);
                    if (sf0Var.c()) {
                        CustomCameraView.this.S.g();
                    } else {
                        CustomCameraView.this.S.f();
                    }
                } catch (Exception unused) {
                }
            }
        }

        public j(LiveData liveData) {
            this.a = liveData;
        }

        @Override // io.c
        public void a(float f) {
            if (!CustomCameraView.this.z || this.a.getValue() == null) {
                return;
            }
            CustomCameraView.this.R.g(((er2) this.a.getValue()).c() * f);
        }

        @Override // io.c
        public void b(float f, float f2) {
            if (!CustomCameraView.this.z || this.a.getValue() == null) {
                return;
            }
            if (((er2) this.a.getValue()).c() > ((er2) this.a.getValue()).b()) {
                CustomCameraView.this.R.c(0.0f);
            } else {
                CustomCameraView.this.R.c(0.5f);
            }
        }

        @Override // io.c
        public void c(float f, float f2) {
            if (CustomCameraView.this.y) {
                gf0 gf0VarB = new gf0.a(CustomCameraView.this.b.getMeteringPointFactory().b(f, f2), 1).c(3L, TimeUnit.SECONDS).b();
                if (CustomCameraView.this.Q.j(gf0VarB)) {
                    CustomCameraView.this.R.f();
                    CustomCameraView.this.S.setDisappear(false);
                    CustomCameraView.this.S.i(new Point((int) f, (int) f2));
                    ListenableFuture listenableFutureK = CustomCameraView.this.R.k(gf0VarB);
                    listenableFutureK.addListener(new a(listenableFutureK), CustomCameraView.this.T);
                }
            }
        }
    }

    public class k implements TextureView.SurfaceTextureListener {
        public k() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
            CustomCameraView.this.t0(h42.a(CustomCameraView.this.U.getIntent()));
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    public class l implements DisplayManager.DisplayListener {
        public l() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            if (i == CustomCameraView.this.g) {
                if (CustomCameraView.this.d != null) {
                    CustomCameraView.this.d.K0(CustomCameraView.this.b.getDisplay().getRotation());
                }
                if (CustomCameraView.this.e != null) {
                    CustomCameraView.this.e.b0(CustomCameraView.this.b.getDisplay().getRotation());
                }
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }

        public /* synthetic */ l(CustomCameraView customCameraView, c cVar) {
            this();
        }
    }

    public static class m implements i.m {
        public final WeakReference a;
        public final WeakReference b;
        public final WeakReference c;
        public final WeakReference d;
        public final WeakReference e;
        public final WeakReference f;

        public m(CustomCameraView customCameraView, ImageView imageView, View view, CaptureLayout captureLayout, so0 so0Var, xm xmVar) {
            this.f = new WeakReference(customCameraView);
            this.a = new WeakReference(imageView);
            this.b = new WeakReference(view);
            this.c = new WeakReference(captureLayout);
            this.d = new WeakReference(so0Var);
            this.e = new WeakReference(xmVar);
        }

        @Override // androidx.camera.core.i.m
        public void a(i.o oVar) {
            Uri uriA = oVar.a();
            if (uriA != null) {
                CustomCameraView customCameraView = (CustomCameraView) this.f.get();
                if (customCameraView != null) {
                    customCameraView.u0();
                }
                ImageView imageView = (ImageView) this.a.get();
                if (imageView != null) {
                    h42.b(((Activity) imageView.getContext()).getIntent(), uriA);
                    imageView.setVisibility(0);
                    if (customCameraView != null && customCameraView.A) {
                        int targetRotation = customCameraView.getTargetRotation();
                        if (targetRotation == 1 || targetRotation == 3) {
                            imageView.setAdjustViewBounds(true);
                        } else {
                            imageView.setAdjustViewBounds(false);
                            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        }
                        View view = (View) this.b.get();
                        if (view != null) {
                            view.animate().alpha(1.0f).setDuration(220L).start();
                        }
                    }
                    so0 so0Var = (so0) this.d.get();
                    if (so0Var != null) {
                        so0Var.a(ce0.i(uriA.toString()) ? uriA.toString() : uriA.getPath(), imageView);
                    }
                }
                CaptureLayout captureLayout = (CaptureLayout) this.c.get();
                if (captureLayout != null) {
                    captureLayout.setButtonCaptureEnabled(true);
                    captureLayout.m();
                }
            }
        }

        @Override // androidx.camera.core.i.m
        public void b(mp0 mp0Var) {
            if (this.c.get() != null) {
                ((CaptureLayout) this.c.get()).setButtonCaptureEnabled(true);
            }
            if (this.e.get() != null) {
                ((xm) this.e.get()).a(mp0Var.a(), mp0Var.getMessage(), mp0Var.getCause());
            }
        }
    }

    public CustomCameraView(Context context) {
        super(context);
        this.a = 35;
        this.g = -1;
        this.w = 1;
        this.x = 1;
        this.B = 0L;
        this.V = new k();
        h0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTargetRotation() {
        return this.d.o0();
    }

    public final int Y(int i2, int i3) {
        double dMax = Math.max(i2, i3) / Math.min(i2, i3);
        return Math.abs(dMax - 1.3333333333333333d) <= Math.abs(dMax - 1.7777777777777777d) ? 0 : 1;
    }

    public final void Z() {
        try {
            int iY = Y(i20.b(getContext()), i20.a(getContext()));
            int rotation = this.b.getDisplay().getRotation();
            ln lnVarB = new ln.a().d(this.x).b();
            androidx.camera.core.m mVarE = new m.a().i(iY).d(rotation).e();
            d0();
            this.e = new f.c().l(iY).d(rotation).e();
            this.c.p();
            lk lkVarF = this.c.f((LifecycleOwner) getContext(), lnVarB, mVarE, this.d, this.e);
            mVarE.Y(this.b.getSurfaceProvider());
            r0();
            this.Q = lkVarF.b();
            this.R = lkVarF.a();
            g0();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // ho.a
    public void a(int i2) {
        androidx.camera.core.i iVar = this.d;
        if (iVar != null) {
            iVar.K0(i2);
        }
        androidx.camera.core.f fVar = this.e;
        if (fVar != null) {
            fVar.b0(i2);
        }
    }

    public final void a0() {
        androidx.camera.lifecycle.b bVar = this.c;
        if (bVar != null && i0(bVar)) {
            if (2 == this.i) {
                b0();
                return;
            } else {
                Z();
                return;
            }
        }
        int i2 = this.i;
        if (i2 == 1) {
            Z();
        } else if (i2 != 2) {
            c0();
        } else {
            b0();
        }
    }

    public final void b0() {
        try {
            ln lnVarB = new ln.a().d(this.x).b();
            androidx.camera.core.m mVarE = new m.a().d(this.b.getDisplay().getRotation()).e();
            f0();
            this.c.p();
            lk lkVarF = this.c.f((LifecycleOwner) getContext(), lnVarB, mVarE, this.f);
            mVarE.Y(this.b.getSurfaceProvider());
            this.Q = lkVarF.b();
            this.R = lkVarF.a();
            g0();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void c0() {
        try {
            ln lnVarB = new ln.a().d(this.x).b();
            androidx.camera.core.m mVarE = new m.a().d(this.b.getDisplay().getRotation()).e();
            d0();
            f0();
            rj2.a aVar = new rj2.a();
            aVar.a(mVarE);
            aVar.a(this.d);
            aVar.a(this.f);
            rj2 rj2VarB = aVar.b();
            this.c.p();
            lk lkVarD = this.c.d((LifecycleOwner) getContext(), lnVarB, rj2VarB);
            mVarE.Y(this.b.getSurfaceProvider());
            r0();
            this.Q = lkVarD.b();
            this.R = lkVarD.a();
            g0();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void d0() {
        this.d = new i.g().h(1).j(Y(i20.b(getContext()), i20.a(getContext()))).d(this.b.getDisplay().getRotation()).e();
    }

    public void e0() {
        ListenableFuture listenableFutureH = androidx.camera.lifecycle.b.h(getContext());
        listenableFutureH.addListener(new i(listenableFutureH), this.T);
    }

    public final void f0() {
        s.d dVar = new s.d();
        dVar.d(this.b.getDisplay().getRotation());
        int i2 = this.n;
        if (i2 > 0) {
            dVar.u(i2);
        }
        int i3 = this.p;
        if (i3 > 0) {
            dVar.l(i3);
        }
        this.f = dVar.e();
    }

    public final void g0() {
        LiveData liveDataI = this.Q.i();
        io ioVar = new io(getContext());
        ioVar.b(new j(liveDataI));
        this.b.setOnTouchListener(ioVar);
    }

    public final void h0() {
        View.inflate(getContext(), R$layout.picture_camera_view, this);
        this.U = (Activity) getContext();
        setBackgroundColor(yw.b(getContext(), R$color.picture_color_black));
        this.b = (PreviewView) findViewById(R$id.cameraPreviewView);
        this.M = (TextureView) findViewById(R$id.video_play_preview);
        this.S = (FocusImageView) findViewById(R$id.focus_view);
        this.F = (ImageView) findViewById(R$id.cover_preview);
        this.G = findViewById(R$id.cover_preview_bg);
        this.H = (ImageView) findViewById(R$id.image_switch);
        this.I = (ImageView) findViewById(R$id.image_flash);
        this.K = (CaptureLayout) findViewById(R$id.capture_layout);
        this.J = (TextView) findViewById(R$id.tv_current_time);
        this.H.setImageResource(R$drawable.picture_ic_camera);
        this.N = (DisplayManager) getContext().getSystemService(ViewProps.DISPLAY);
        l lVar = new l(this, null);
        this.O = lVar;
        this.N.registerDisplayListener(lVar, null);
        this.T = yw.g(getContext());
        this.b.post(new c());
        this.I.setOnClickListener(new View.OnClickListener() { // from class: xy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.n0(view);
            }
        });
        this.H.setOnClickListener(new d());
        this.K.setCaptureListener(new e());
        this.K.setTypeListener(new f());
        this.K.setLeftClickListener(new g());
    }

    public final boolean i0(androidx.camera.lifecycle.b bVar) {
        List listB = ln.c.b(bVar.g());
        if (listB.isEmpty()) {
            return false;
        }
        return Objects.equals(ij.a((um) listB.get(0)).b(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL), 2);
    }

    public final boolean j0() {
        return this.w == 1;
    }

    public final String k0(Activity activity, String str) throws FileNotFoundException {
        Uri uriInsert;
        try {
            if (j0() && l0()) {
                File fileF = ce0.f(activity, false);
                if (ce0.b(activity, str, fileF.getAbsolutePath())) {
                    str = fileF.getAbsolutePath();
                }
            }
            if (j0()) {
                uriInsert = getContext().getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, yn.a(this.m, this.t));
            } else {
                uriInsert = getContext().getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, yn.b(this.m, this.v));
            }
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
        }
        if (uriInsert == null) {
            return str;
        }
        if (ce0.j(new FileInputStream(str), getContext().getContentResolver().openOutputStream(uriInsert))) {
            ce0.g(getContext(), str);
            h42.b(activity.getIntent(), uriInsert);
            return uriInsert.toString();
        }
        return str;
    }

    public final boolean l0() {
        return this.x == 0;
    }

    public final boolean m0() {
        return Build.VERSION.SDK_INT >= 29 && TextUtils.isEmpty(this.j);
    }

    public final /* synthetic */ void n0(View view) {
        int i2 = this.a + 1;
        this.a = i2;
        if (i2 > 35) {
            this.a = 33;
        }
        r0();
    }

    public void o0() {
        ce0.g(getContext(), h42.a(this.U.getIntent()));
        v0();
        q0();
        s0();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        e0();
    }

    public void p0() {
        this.N.unregisterDisplayListener(this.O);
        u0();
        this.S.d();
    }

    public final void q0() {
        if (j0()) {
            this.F.setVisibility(4);
            this.G.setAlpha(0.0f);
        } else {
            try {
                this.f.i0();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        this.H.setVisibility(0);
        this.I.setVisibility(0);
        this.K.k();
    }

    public final void r0() {
        if (this.d == null) {
        }
        switch (this.a) {
            case 33:
                this.I.setImageResource(R$drawable.picture_ic_flash_auto);
                this.d.J0(0);
                break;
            case 34:
                this.I.setImageResource(R$drawable.picture_ic_flash_on);
                this.d.J0(1);
                break;
            case 35:
                this.I.setImageResource(R$drawable.picture_ic_flash_off);
                this.d.J0(2);
                break;
        }
    }

    public final void s0() {
        ho hoVar = this.P;
        if (hoVar != null) {
            hoVar.a();
        }
    }

    public void setCameraConfig(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return;
        }
        boolean z = extras.getBoolean("com.luck.lib.camerax.CameraAroundState", false);
        this.i = extras.getInt("com.luck.lib.camerax.CameraMode", 0);
        this.x = !z ? 1 : 0;
        this.j = extras.getString("com.luck.lib.camerax.OutputPathDir");
        this.m = extras.getString("com.luck.lib.camerax.CameraFileName");
        this.n = extras.getInt("com.luck.lib.camerax.VideoFrameRate");
        this.p = extras.getInt("com.luck.lib.camerax.VideoBitRate");
        this.y = extras.getBoolean("com.luck.lib.camerax.isManualFocus");
        this.z = extras.getBoolean("com.luck.lib.camerax.isZoomPreview");
        this.A = extras.getBoolean("com.luck.lib.camerax.isAutoRotation");
        int i2 = extras.getInt("com.luck.lib.camerax.RecordVideoMaxSecond", 60500);
        this.q = extras.getInt("com.luck.lib.camerax.RecordVideoMinSecond", 1500);
        this.s = extras.getString("com.luck.lib.camerax.CameraImageFormat", ".jpeg");
        this.t = extras.getString("com.luck.lib.camerax.CameraImageFormatForQ", "image/jpeg");
        this.u = extras.getString("com.luck.lib.camerax.CameraVideoFormat", ".mp4");
        this.v = extras.getString("com.luck.lib.camerax.CameraVideoFormatForQ", "video/mp4");
        int i3 = extras.getInt("com.luck.lib.camerax.CaptureLoadingColor", -8552961);
        this.r = extras.getBoolean("com.luck.lib.camerax.DisplayRecordChangeTime", false);
        this.K.setButtonFeatures(this.i);
        if (i2 > 0) {
            setRecordVideoMaxTime(i2);
        }
        int i4 = this.q;
        if (i4 > 0) {
            setRecordVideoMinTime(i4);
        }
        Locale locale = Locale.getDefault();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long j2 = i2;
        this.J.setText(String.format(locale, "%02d:%02d", Long.valueOf(timeUnit.toMinutes(j2)), Long.valueOf(timeUnit.toSeconds(j2) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(j2)))));
        if (this.A && this.i != 2) {
            this.P = new ho(getContext(), this);
            s0();
        }
        setCaptureLoadingColor(i3);
        setProgressColor(i3);
        if (lk1.a(getContext(), new String[]{"android.permission.CAMERA"})) {
            e0();
        } else {
            lk1.b().e(this.U, new String[]{"android.permission.CAMERA"}, new h());
        }
    }

    public void setCameraListener(xm xmVar) {
        this.C = xmVar;
    }

    public void setCaptureLoadingColor(int i2) {
        this.K.setCaptureLoadingColor(i2);
    }

    public void setImageCallbackListener(so0 so0Var) {
        this.E = so0Var;
    }

    public void setOnCancelClickListener(ms msVar) {
        this.D = msVar;
    }

    public void setProgressColor(int i2) {
        this.K.setProgressColor(i2);
    }

    public void setRecordVideoMaxTime(int i2) {
        this.K.setDuration(i2);
    }

    public void setRecordVideoMinTime(int i2) {
        this.K.setMinDuration(i2);
    }

    public final void t0(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        try {
            MediaPlayer mediaPlayer = this.L;
            if (mediaPlayer == null) {
                this.L = new MediaPlayer();
            } else {
                mediaPlayer.reset();
            }
            if (ce0.i(str)) {
                this.L.setDataSource(getContext(), Uri.parse(str));
            } else {
                this.L.setDataSource(str);
            }
            this.L.setSurface(new Surface(this.M.getSurfaceTexture()));
            this.L.setVideoScalingMode(1);
            this.L.setAudioStreamType(3);
            this.L.setOnVideoSizeChangedListener(new a());
            this.L.setOnPreparedListener(new b());
            this.L.setLooping(true);
            this.L.prepareAsync();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void u0() {
        ho hoVar = this.P;
        if (hoVar != null) {
            hoVar.b();
        }
    }

    public final void v0() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.L;
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            this.L.stop();
            this.L.release();
            this.L = null;
        }
        this.M.setVisibility(8);
    }

    public void w0() {
        this.x = this.x == 0 ? 1 : 0;
        a0();
    }

    public final void x0(float f2, float f3) {
        if (f2 > f3) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, (int) ((f3 / f2) * getWidth()));
            layoutParams.addRule(13, -1);
            this.M.setLayoutParams(layoutParams);
        }
    }

    public CustomCameraView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 35;
        this.g = -1;
        this.w = 1;
        this.x = 1;
        this.B = 0L;
        this.V = new k();
        h0();
    }

    public CustomCameraView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = 35;
        this.g = -1;
        this.w = 1;
        this.x = 1;
        this.B = 0L;
        this.V = new k();
        h0();
    }
}

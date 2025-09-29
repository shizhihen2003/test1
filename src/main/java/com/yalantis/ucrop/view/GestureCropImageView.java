package com.yalantis.ucrop.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.facebook.imageutils.JfifUtil;
import defpackage.vy1;

/* loaded from: classes2.dex */
public class GestureCropImageView extends CropImageView {
    public ScaleGestureDetector H;
    public vy1 I;
    public GestureDetector J;
    public float K;
    public float L;
    public boolean M;
    public boolean N;
    public boolean O;
    public int P;

    public class b extends GestureDetector.SimpleOnGestureListener {
        public b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            GestureCropImageView gestureCropImageView = GestureCropImageView.this;
            gestureCropImageView.A(gestureCropImageView.getDoubleTapTargetScale(), motionEvent.getX(), motionEvent.getY(), 200L);
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            GestureCropImageView.this.j(-f, -f2);
            return true;
        }
    }

    public class c extends vy1.b {
        public c() {
        }

        @Override // vy1.a
        public boolean a(vy1 vy1Var) {
            GestureCropImageView.this.h(vy1Var.c(), GestureCropImageView.this.K, GestureCropImageView.this.L);
            return true;
        }
    }

    public class d extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public d() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            GestureCropImageView.this.i(scaleGestureDetector.getScaleFactor(), GestureCropImageView.this.K, GestureCropImageView.this.L);
            return true;
        }
    }

    public GestureCropImageView(Context context) {
        super(context);
        this.M = true;
        this.N = true;
        this.O = true;
        this.P = 5;
    }

    public final void H() {
        this.J = new GestureDetector(getContext(), new b(), null, true);
        this.H = new ScaleGestureDetector(getContext(), new d());
        this.I = new vy1(new c());
    }

    @Override // com.yalantis.ucrop.view.TransformImageView
    public void f() {
        super.f();
        H();
    }

    public int getDoubleTapScaleSteps() {
        return this.P;
    }

    public float getDoubleTapTargetScale() {
        return getCurrentScale() * ((float) Math.pow(getMaxScale() / getMinScale(), 1.0f / this.P));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() & JfifUtil.MARKER_FIRST_BYTE) == 0) {
            s();
        }
        if (motionEvent.getPointerCount() > 1) {
            this.K = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
            this.L = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
        }
        if (this.O) {
            this.J.onTouchEvent(motionEvent);
        }
        if (this.N) {
            this.H.onTouchEvent(motionEvent);
        }
        if (this.M) {
            this.I.d(motionEvent);
        }
        if ((motionEvent.getAction() & JfifUtil.MARKER_FIRST_BYTE) == 1) {
            y();
        }
        return true;
    }

    public void setDoubleTapScaleSteps(int i) {
        this.P = i;
    }

    public void setGestureEnabled(boolean z) {
        this.O = z;
    }

    public void setRotateEnabled(boolean z) {
        this.M = z;
    }

    public void setScaleEnabled(boolean z) {
        this.N = z;
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.M = true;
        this.N = true;
        this.O = true;
        this.P = 5;
    }
}

package com.luck.lib.camerax.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.luck.lib.camerax.R$anim;
import com.luck.lib.camerax.R$drawable;
import com.luck.lib.camerax.R$styleable;

/* loaded from: classes2.dex */
public class FocusImageView extends AppCompatImageView {
    public int a;
    public int b;
    public int c;
    public Animation d;
    public Handler e;
    public volatile boolean f;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FocusImageView.this.h();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FocusImageView.this.h();
        }
    }

    public FocusImageView(Context context) {
        super(context);
        e();
    }

    private void e() {
        setVisibility(8);
        this.d = AnimationUtils.loadAnimation(getContext(), R$anim.focusview_show);
        this.e = new Handler(Looper.getMainLooper());
    }

    private void setFocusResource(int i) {
        setImageResource(i);
    }

    public void d() {
        this.e.removeCallbacks(null, null);
        setVisibility(8);
    }

    public void f() {
        if (this.f) {
            setFocusResource(this.c);
        }
        this.e.removeCallbacks(null, null);
        this.e.postDelayed(new b(), 1000L);
    }

    public void g() {
        if (this.f) {
            setFocusResource(this.b);
        }
        this.e.removeCallbacks(null, null);
        this.e.postDelayed(new a(), 1000L);
    }

    public final void h() {
        if (this.f) {
            setVisibility(8);
        }
    }

    public void i(Point point) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
        layoutParams.topMargin = point.y - (getMeasuredHeight() / 2);
        layoutParams.leftMargin = point.x - (getMeasuredWidth() / 2);
        setLayoutParams(layoutParams);
        setVisibility(0);
        setFocusResource(this.a);
        startAnimation(this.d);
    }

    public void setDisappear(boolean z) {
        this.f = z;
    }

    public FocusImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FocusImageView);
        this.a = typedArrayObtainStyledAttributes.getResourceId(R$styleable.FocusImageView_focus_focusing, R$drawable.focus_focusing);
        this.b = typedArrayObtainStyledAttributes.getResourceId(R$styleable.FocusImageView_focus_success, R$drawable.focus_focused);
        this.c = typedArrayObtainStyledAttributes.getResourceId(R$styleable.FocusImageView_focus_error, R$drawable.focus_failed);
        typedArrayObtainStyledAttributes.recycle();
    }
}

package com.cofbro.qian.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.View;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.rt0;

/* loaded from: classes.dex */
public final class TicketView extends View {
    public float a;
    public float b;
    public final Paint c;
    public final Paint d;
    public final Paint e;

    public TicketView(Context context) {
        super(context);
        this.a = 80.0f;
        this.b = 50.0f;
        Paint paint = new Paint();
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setAntiAlias(true);
        paint.setDither(true);
        this.c = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(style);
        paint2.setStrokeJoin(join);
        paint2.setStrokeCap(cap);
        paint2.setAntiAlias(true);
        paint2.setDither(true);
        this.d = paint2;
        Paint paint3 = new Paint();
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(20.0f);
        paint3.setPathEffect(new DashPathEffect(new float[]{5.0f, 37.0f}, 10.0f));
        paint3.setStrokeJoin(join);
        paint3.setStrokeCap(Paint.Cap.SQUARE);
        paint3.setAntiAlias(true);
        paint3.setDither(true);
        this.e = paint3;
    }

    public final void a(Canvas canvas) {
        Path path = new Path();
        float f = 2;
        float f2 = this.b;
        Path.Direction direction = Path.Direction.CCW;
        path.addCircle((getWidth() / 3.0f) * f, -60.0f, f2, direction);
        path.addCircle((getWidth() / 3.0f) * f, getHeight() + 60.0f, this.b, direction);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    public final void b(Canvas canvas) {
        Path path = new Path();
        float width = getWidth();
        float height = getHeight();
        float f = this.a;
        path.addRoundRect(0.0f, 0.0f, width, height, f, f, Path.Direction.CCW);
        canvas.clipPath(path);
    }

    public final void c(Canvas canvas) {
        float f = 2;
        canvas.drawLine((getWidth() / 3.0f) * f, 0.0f, (getWidth() / 3.0f) * f, getHeight(), this.e);
    }

    public final void d(Canvas canvas) {
        float f = 2;
        canvas.drawRect(0.0f, 0.0f, (getWidth() / 3.0f) * f, getHeight(), this.c);
        canvas.drawRect((getWidth() / 3.0f) * f, 0.0f, getWidth(), getHeight(), this.d);
    }

    public final void e(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.TicketView);
        rt0.e(typedArrayObtainStyledAttributes, n72.a("/ObsiHOR3+jq6P2NW4v47vrm7Z1/jKSyvaqx\n", "k4SY6Rr/jJw=\n"));
        this.a = typedArrayObtainStyledAttributes.getDimension(R.styleable.TicketView_ticketRadius, 80.0f);
        this.b = typedArrayObtainStyledAttributes.getDimension(R.styleable.TicketView_crannyRadius, 70.0f);
        this.c.setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.TicketView_leftBackground, Color.parseColor(n72.a("uGTeyrS7Lw==\n", "m1fv/YTdSZ0=\n"))));
        this.e.setColor(this.c.getColor());
        this.d.setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.TicketView_rightBackground, Color.parseColor(n72.a("sVMFFZFUfw==\n", "kjVjc/cyGeg=\n"))));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        rt0.c(canvas);
        b(canvas);
        a(canvas);
        d(canvas);
        c(canvas);
    }

    public final void setTopicColor(int i) {
        this.c.setColor(i);
        this.e.setColor(this.c.getColor());
        invalidate();
    }

    public TicketView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 80.0f;
        this.b = 50.0f;
        Paint paint = new Paint();
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setAntiAlias(true);
        paint.setDither(true);
        this.c = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(style);
        paint2.setStrokeJoin(join);
        paint2.setStrokeCap(cap);
        paint2.setAntiAlias(true);
        paint2.setDither(true);
        this.d = paint2;
        Paint paint3 = new Paint();
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(20.0f);
        paint3.setPathEffect(new DashPathEffect(new float[]{5.0f, 37.0f}, 10.0f));
        paint3.setStrokeJoin(join);
        paint3.setStrokeCap(Paint.Cap.SQUARE);
        paint3.setAntiAlias(true);
        paint3.setDither(true);
        this.e = paint3;
        e(attributeSet);
    }

    public TicketView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 80.0f;
        this.b = 50.0f;
        Paint paint = new Paint();
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setAntiAlias(true);
        paint.setDither(true);
        this.c = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(style);
        paint2.setStrokeJoin(join);
        paint2.setStrokeCap(cap);
        paint2.setAntiAlias(true);
        paint2.setDither(true);
        this.d = paint2;
        Paint paint3 = new Paint();
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(20.0f);
        paint3.setPathEffect(new DashPathEffect(new float[]{5.0f, 37.0f}, 10.0f));
        paint3.setStrokeJoin(join);
        paint3.setStrokeCap(Paint.Cap.SQUARE);
        paint3.setAntiAlias(true);
        paint3.setDither(true);
        this.e = paint3;
    }
}

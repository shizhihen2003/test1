package androidx.constraintlayout.utils.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.R$attr;
import androidx.constraintlayout.widget.R$styleable;
import defpackage.sz;
import defpackage.ve0;

/* loaded from: classes.dex */
public class MotionLabel extends View implements ve0 {
    public Layout A;
    public int B;
    public int C;
    public boolean D;
    public float E;
    public float F;
    public float G;
    public Drawable H;
    public Matrix I;
    public Bitmap J;
    public BitmapShader K;
    public Matrix L;
    public float M;
    public float N;
    public float O;
    public float P;
    public Paint Q;
    public int R;
    public Rect S;
    public Paint T;
    public float U;
    public float V;
    public float W;
    public TextPaint a;
    public float a0;
    public Path b;
    public float b0;
    public int c;
    public int d;
    public boolean e;
    public float f;
    public float g;
    public ViewOutlineProvider i;
    public RectF j;
    public float m;
    public float n;
    public int p;
    public int q;
    public float r;
    public String s;
    public boolean t;
    public Rect u;
    public int v;
    public int w;
    public int x;
    public int y;
    public String z;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionLabel.this.getWidth(), MotionLabel.this.getHeight(), (Math.min(r3, r4) * MotionLabel.this.f) / 2.0f);
        }
    }

    public class b extends ViewOutlineProvider {
        public b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionLabel.this.getWidth(), MotionLabel.this.getHeight(), MotionLabel.this.g);
        }
    }

    public MotionLabel(Context context) {
        super(context);
        this.a = new TextPaint();
        this.b = new Path();
        this.c = 65535;
        this.d = 65535;
        this.e = false;
        this.f = 0.0f;
        this.g = Float.NaN;
        this.m = 48.0f;
        this.n = Float.NaN;
        this.r = 0.0f;
        this.s = "Hello World";
        this.t = true;
        this.u = new Rect();
        this.v = 1;
        this.w = 1;
        this.x = 1;
        this.y = 1;
        this.B = 8388659;
        this.C = 0;
        this.D = false;
        this.M = Float.NaN;
        this.N = Float.NaN;
        this.O = 0.0f;
        this.P = 0.0f;
        this.Q = new Paint();
        this.R = 0;
        this.V = Float.NaN;
        this.W = Float.NaN;
        this.a0 = Float.NaN;
        this.b0 = Float.NaN;
        g(context, null);
    }

    private float getHorizontalOffset() {
        float f = Float.isNaN(this.n) ? 1.0f : this.m / this.n;
        TextPaint textPaint = this.a;
        String str = this.s;
        return (((((Float.isNaN(this.F) ? getMeasuredWidth() : this.F) - getPaddingLeft()) - getPaddingRight()) - (f * textPaint.measureText(str, 0, str.length()))) * (this.O + 1.0f)) / 2.0f;
    }

    private float getVerticalOffset() {
        float f = Float.isNaN(this.n) ? 1.0f : this.m / this.n;
        Paint.FontMetrics fontMetrics = this.a.getFontMetrics();
        float measuredHeight = ((Float.isNaN(this.G) ? getMeasuredHeight() : this.G) - getPaddingTop()) - getPaddingBottom();
        float f2 = fontMetrics.descent;
        float f3 = fontMetrics.ascent;
        return (((measuredHeight - ((f2 - f3) * f)) * (1.0f - this.P)) / 2.0f) - (f * f3);
    }

    @Override // defpackage.ve0
    public void a(float f, float f2, float f3, float f4) {
        int i = (int) (f + 0.5f);
        this.E = f - i;
        int i2 = (int) (f3 + 0.5f);
        int i3 = i2 - i;
        int i4 = (int) (f4 + 0.5f);
        int i5 = (int) (0.5f + f2);
        int i6 = i4 - i5;
        float f5 = f3 - f;
        this.F = f5;
        float f6 = f4 - f2;
        this.G = f6;
        d(f, f2, f3, f4);
        if (getMeasuredHeight() == i6 && getMeasuredWidth() == i3) {
            super.layout(i, i5, i2, i4);
        } else {
            measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i6, 1073741824));
            super.layout(i, i5, i2, i4);
        }
        if (this.D) {
            if (this.S == null) {
                this.T = new Paint();
                this.S = new Rect();
                this.T.set(this.a);
                this.U = this.T.getTextSize();
            }
            this.F = f5;
            this.G = f6;
            Paint paint = this.T;
            String str = this.s;
            paint.getTextBounds(str, 0, str.length(), this.S);
            float fHeight = this.S.height() * 1.3f;
            float f7 = (f5 - this.w) - this.v;
            float f8 = (f6 - this.y) - this.x;
            float fWidth = this.S.width();
            if (fWidth * f8 > fHeight * f7) {
                this.a.setTextSize((this.U * f7) / fWidth);
            } else {
                this.a.setTextSize((this.U * f8) / fHeight);
            }
            if (this.e || !Float.isNaN(this.n)) {
                f(Float.isNaN(this.n) ? 1.0f : this.m / this.n);
            }
        }
    }

    public final void d(float f, float f2, float f3, float f4) {
        if (this.L == null) {
            return;
        }
        this.F = f3 - f;
        this.G = f4 - f2;
        l();
    }

    public Bitmap e(Bitmap bitmap, int i) {
        System.nanoTime();
        int width = bitmap.getWidth() / 2;
        int height = bitmap.getHeight() / 2;
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
        for (int i2 = 0; i2 < i && width >= 32 && height >= 32; i2++) {
            width /= 2;
            height /= 2;
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap, width, height, true);
        }
        return bitmapCreateScaledBitmap;
    }

    public void f(float f) {
        if (this.e || f != 1.0f) {
            this.b.reset();
            String str = this.s;
            int length = str.length();
            this.a.getTextBounds(str, 0, length, this.u);
            this.a.getTextPath(str, 0, length, 0.0f, 0.0f, this.b);
            if (f != 1.0f) {
                StringBuilder sb = new StringBuilder();
                sb.append(sz.a());
                sb.append(" scale ");
                sb.append(f);
                Matrix matrix = new Matrix();
                matrix.postScale(f, f);
                this.b.transform(matrix);
            }
            Rect rect = this.u;
            rect.right--;
            rect.left++;
            rect.bottom++;
            rect.top--;
            RectF rectF = new RectF();
            rectF.bottom = getHeight();
            rectF.right = getWidth();
            this.t = false;
        }
    }

    public final void g(Context context, AttributeSet attributeSet) {
        i(context, attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.MotionLabel);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R$styleable.MotionLabel_android_text) {
                    setText(typedArrayObtainStyledAttributes.getText(index));
                } else if (index == R$styleable.MotionLabel_android_fontFamily) {
                    this.z = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == R$styleable.MotionLabel_scaleFromTextSize) {
                    this.n = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, (int) this.n);
                } else if (index == R$styleable.MotionLabel_android_textSize) {
                    this.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, (int) this.m);
                } else if (index == R$styleable.MotionLabel_android_textStyle) {
                    this.p = typedArrayObtainStyledAttributes.getInt(index, this.p);
                } else if (index == R$styleable.MotionLabel_android_typeface) {
                    this.q = typedArrayObtainStyledAttributes.getInt(index, this.q);
                } else if (index == R$styleable.MotionLabel_android_textColor) {
                    this.c = typedArrayObtainStyledAttributes.getColor(index, this.c);
                } else if (index == R$styleable.MotionLabel_borderRound) {
                    float dimension = typedArrayObtainStyledAttributes.getDimension(index, this.g);
                    this.g = dimension;
                    setRound(dimension);
                } else if (index == R$styleable.MotionLabel_borderRoundPercent) {
                    float f = typedArrayObtainStyledAttributes.getFloat(index, this.f);
                    this.f = f;
                    setRoundPercent(f);
                } else if (index == R$styleable.MotionLabel_android_gravity) {
                    setGravity(typedArrayObtainStyledAttributes.getInt(index, -1));
                } else if (index == R$styleable.MotionLabel_android_autoSizeTextType) {
                    this.C = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == R$styleable.MotionLabel_textOutlineColor) {
                    this.d = typedArrayObtainStyledAttributes.getInt(index, this.d);
                    this.e = true;
                } else if (index == R$styleable.MotionLabel_textOutlineThickness) {
                    this.r = typedArrayObtainStyledAttributes.getDimension(index, this.r);
                    this.e = true;
                } else if (index == R$styleable.MotionLabel_textBackground) {
                    this.H = typedArrayObtainStyledAttributes.getDrawable(index);
                    this.e = true;
                } else if (index == R$styleable.MotionLabel_textBackgroundPanX) {
                    this.V = typedArrayObtainStyledAttributes.getFloat(index, this.V);
                } else if (index == R$styleable.MotionLabel_textBackgroundPanY) {
                    this.W = typedArrayObtainStyledAttributes.getFloat(index, this.W);
                } else if (index == R$styleable.MotionLabel_textPanX) {
                    this.O = typedArrayObtainStyledAttributes.getFloat(index, this.O);
                } else if (index == R$styleable.MotionLabel_textPanY) {
                    this.P = typedArrayObtainStyledAttributes.getFloat(index, this.P);
                } else if (index == R$styleable.MotionLabel_textBackgroundRotate) {
                    this.b0 = typedArrayObtainStyledAttributes.getFloat(index, this.b0);
                } else if (index == R$styleable.MotionLabel_textBackgroundZoom) {
                    this.a0 = typedArrayObtainStyledAttributes.getFloat(index, this.a0);
                } else if (index == R$styleable.MotionLabel_textureHeight) {
                    this.M = typedArrayObtainStyledAttributes.getDimension(index, this.M);
                } else if (index == R$styleable.MotionLabel_textureWidth) {
                    this.N = typedArrayObtainStyledAttributes.getDimension(index, this.N);
                } else if (index == R$styleable.MotionLabel_textureEffect) {
                    this.R = typedArrayObtainStyledAttributes.getInt(index, this.R);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        k();
        j();
    }

    public float getRound() {
        return this.g;
    }

    public float getRoundPercent() {
        return this.f;
    }

    public float getScaleFromTextSize() {
        return this.n;
    }

    public float getTextBackgroundPanX() {
        return this.V;
    }

    public float getTextBackgroundPanY() {
        return this.W;
    }

    public float getTextBackgroundRotate() {
        return this.b0;
    }

    public float getTextBackgroundZoom() {
        return this.a0;
    }

    public int getTextOutlineColor() {
        return this.d;
    }

    public float getTextPanX() {
        return this.O;
    }

    public float getTextPanY() {
        return this.P;
    }

    public float getTextureHeight() {
        return this.M;
    }

    public float getTextureWidth() {
        return this.N;
    }

    public Typeface getTypeface() {
        return this.a.getTypeface();
    }

    public final void h(String str, int i, int i2) {
        Typeface typefaceCreate;
        if (str != null) {
            typefaceCreate = Typeface.create(str, i2);
            if (typefaceCreate != null) {
                setTypeface(typefaceCreate);
                return;
            }
        } else {
            typefaceCreate = null;
        }
        if (i == 1) {
            typefaceCreate = Typeface.SANS_SERIF;
        } else if (i == 2) {
            typefaceCreate = Typeface.SERIF;
        } else if (i == 3) {
            typefaceCreate = Typeface.MONOSPACE;
        }
        if (i2 <= 0) {
            this.a.setFakeBoldText(false);
            this.a.setTextSkewX(0.0f);
            setTypeface(typefaceCreate);
        } else {
            Typeface typefaceDefaultFromStyle = typefaceCreate == null ? Typeface.defaultFromStyle(i2) : Typeface.create(typefaceCreate, i2);
            setTypeface(typefaceDefaultFromStyle);
            int i3 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i2;
            this.a.setFakeBoldText((i3 & 1) != 0);
            this.a.setTextSkewX((i3 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    public final void i(Context context, AttributeSet attributeSet) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.colorPrimary, typedValue, true);
        TextPaint textPaint = this.a;
        int i = typedValue.data;
        this.c = i;
        textPaint.setColor(i);
    }

    public void j() {
        this.v = getPaddingLeft();
        this.w = getPaddingRight();
        this.x = getPaddingTop();
        this.y = getPaddingBottom();
        h(this.z, this.q, this.p);
        this.a.setColor(this.c);
        this.a.setStrokeWidth(this.r);
        this.a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.a.setFlags(128);
        setTextSize(this.m);
        this.a.setAntiAlias(true);
    }

    public final void k() {
        if (this.H != null) {
            this.L = new Matrix();
            int intrinsicWidth = this.H.getIntrinsicWidth();
            int intrinsicHeight = this.H.getIntrinsicHeight();
            if (intrinsicWidth <= 0 && (intrinsicWidth = getWidth()) == 0) {
                intrinsicWidth = Float.isNaN(this.N) ? 128 : (int) this.N;
            }
            if (intrinsicHeight <= 0 && (intrinsicHeight = getHeight()) == 0) {
                intrinsicHeight = Float.isNaN(this.M) ? 128 : (int) this.M;
            }
            if (this.R != 0) {
                intrinsicWidth /= 2;
                intrinsicHeight /= 2;
            }
            this.J = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.J);
            this.H.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            this.H.setFilterBitmap(true);
            this.H.draw(canvas);
            if (this.R != 0) {
                this.J = e(this.J, 4);
            }
            Bitmap bitmap = this.J;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.K = new BitmapShader(bitmap, tileMode, tileMode);
        }
    }

    public final void l() {
        float f = Float.isNaN(this.V) ? 0.0f : this.V;
        float f2 = Float.isNaN(this.W) ? 0.0f : this.W;
        float f3 = Float.isNaN(this.a0) ? 1.0f : this.a0;
        float f4 = Float.isNaN(this.b0) ? 0.0f : this.b0;
        this.L.reset();
        float width = this.J.getWidth();
        float height = this.J.getHeight();
        float f5 = Float.isNaN(this.N) ? this.F : this.N;
        float f6 = Float.isNaN(this.M) ? this.G : this.M;
        float f7 = f3 * (width * f6 < height * f5 ? f5 / width : f6 / height);
        this.L.postScale(f7, f7);
        float f8 = width * f7;
        float f9 = f5 - f8;
        float f10 = f7 * height;
        float f11 = f6 - f10;
        if (!Float.isNaN(this.M)) {
            f11 = this.M / 2.0f;
        }
        if (!Float.isNaN(this.N)) {
            f9 = this.N / 2.0f;
        }
        this.L.postTranslate((((f * f9) + f5) - f8) * 0.5f, (((f2 * f11) + f6) - f10) * 0.5f);
        this.L.postRotate(f4, f5 / 2.0f, f6 / 2.0f);
        this.K.setLocalMatrix(this.L);
    }

    @Override // android.view.View
    public void layout(int i, int i2, int i3, int i4) {
        super.layout(i, i2, i3, i4);
        boolean zIsNaN = Float.isNaN(this.n);
        float f = zIsNaN ? 1.0f : this.m / this.n;
        this.F = i3 - i;
        this.G = i4 - i2;
        if (this.D) {
            if (this.S == null) {
                this.T = new Paint();
                this.S = new Rect();
                this.T.set(this.a);
                this.U = this.T.getTextSize();
            }
            Paint paint = this.T;
            String str = this.s;
            paint.getTextBounds(str, 0, str.length(), this.S);
            int iWidth = this.S.width();
            int iHeight = (int) (this.S.height() * 1.3f);
            float f2 = (this.F - this.w) - this.v;
            float f3 = (this.G - this.y) - this.x;
            if (zIsNaN) {
                float f4 = iWidth;
                float f5 = iHeight;
                if (f4 * f3 > f5 * f2) {
                    this.a.setTextSize((this.U * f2) / f4);
                } else {
                    this.a.setTextSize((this.U * f3) / f5);
                }
            } else {
                float f6 = iWidth;
                float f7 = iHeight;
                f = f6 * f3 > f7 * f2 ? f2 / f6 : f3 / f7;
            }
        }
        if (this.e || !zIsNaN) {
            d(i, i2, i3, i4);
            f(f);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f = Float.isNaN(this.n) ? 1.0f : this.m / this.n;
        super.onDraw(canvas);
        if (!this.e && f == 1.0f) {
            canvas.drawText(this.s, this.E + this.v + getHorizontalOffset(), this.x + getVerticalOffset(), this.a);
            return;
        }
        if (this.t) {
            f(f);
        }
        if (this.I == null) {
            this.I = new Matrix();
        }
        if (!this.e) {
            float horizontalOffset = this.v + getHorizontalOffset();
            float verticalOffset = this.x + getVerticalOffset();
            this.I.reset();
            this.I.preTranslate(horizontalOffset, verticalOffset);
            this.b.transform(this.I);
            this.a.setColor(this.c);
            this.a.setStyle(Paint.Style.FILL_AND_STROKE);
            this.a.setStrokeWidth(this.r);
            canvas.drawPath(this.b, this.a);
            this.I.reset();
            this.I.preTranslate(-horizontalOffset, -verticalOffset);
            this.b.transform(this.I);
            return;
        }
        this.Q.set(this.a);
        this.I.reset();
        float horizontalOffset2 = this.v + getHorizontalOffset();
        float verticalOffset2 = this.x + getVerticalOffset();
        this.I.postTranslate(horizontalOffset2, verticalOffset2);
        this.I.preScale(f, f);
        this.b.transform(this.I);
        if (this.K != null) {
            this.a.setFilterBitmap(true);
            this.a.setShader(this.K);
        } else {
            this.a.setColor(this.c);
        }
        this.a.setStyle(Paint.Style.FILL);
        this.a.setStrokeWidth(this.r);
        canvas.drawPath(this.b, this.a);
        if (this.K != null) {
            this.a.setShader(null);
        }
        this.a.setColor(this.d);
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setStrokeWidth(this.r);
        canvas.drawPath(this.b, this.a);
        this.I.reset();
        this.I.postTranslate(-horizontalOffset2, -verticalOffset2);
        this.b.transform(this.I);
        this.a.set(this.Q);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.D = false;
        this.v = getPaddingLeft();
        this.w = getPaddingRight();
        this.x = getPaddingTop();
        this.y = getPaddingBottom();
        if (mode != 1073741824 || mode2 != 1073741824) {
            TextPaint textPaint = this.a;
            String str = this.s;
            textPaint.getTextBounds(str, 0, str.length(), this.u);
            if (mode != 1073741824) {
                size = (int) (this.u.width() + 0.99999f);
            }
            size += this.v + this.w;
            if (mode2 != 1073741824) {
                int fontMetricsInt = (int) (this.a.getFontMetricsInt(null) + 0.99999f);
                if (mode2 == Integer.MIN_VALUE) {
                    fontMetricsInt = Math.min(size2, fontMetricsInt);
                }
                size2 = this.x + this.y + fontMetricsInt;
            }
        } else if (this.C != 0) {
            this.D = true;
        }
        setMeasuredDimension(size, size2);
    }

    @SuppressLint({"RtlHardcoded"})
    public void setGravity(int i) {
        if ((i & 8388615) == 0) {
            i |= 8388611;
        }
        if ((i & 112) == 0) {
            i |= 48;
        }
        if (i != this.B) {
            invalidate();
        }
        this.B = i;
        int i2 = i & 112;
        if (i2 == 48) {
            this.P = -1.0f;
        } else if (i2 != 80) {
            this.P = 0.0f;
        } else {
            this.P = 1.0f;
        }
        int i3 = i & 8388615;
        if (i3 != 3) {
            if (i3 != 5) {
                if (i3 != 8388611) {
                    if (i3 != 8388613) {
                        this.O = 0.0f;
                        return;
                    }
                }
            }
            this.O = 1.0f;
            return;
        }
        this.O = -1.0f;
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.g = f;
            float f2 = this.f;
            this.f = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.g != f;
        this.g = f;
        if (f != 0.0f) {
            if (this.b == null) {
                this.b = new Path();
            }
            if (this.j == null) {
                this.j = new RectF();
            }
            if (this.i == null) {
                b bVar = new b();
                this.i = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.j.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.reset();
            Path path = this.b;
            RectF rectF = this.j;
            float f3 = this.g;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f) {
        boolean z = this.f != f;
        this.f = f;
        if (f != 0.0f) {
            if (this.b == null) {
                this.b = new Path();
            }
            if (this.j == null) {
                this.j = new RectF();
            }
            if (this.i == null) {
                a aVar = new a();
                this.i = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f) / 2.0f;
            this.j.set(0.0f, 0.0f, width, height);
            this.b.reset();
            this.b.addRoundRect(this.j, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setScaleFromTextSize(float f) {
        this.n = f;
    }

    public void setText(CharSequence charSequence) {
        this.s = charSequence.toString();
        invalidate();
    }

    public void setTextBackgroundPanX(float f) {
        this.V = f;
        l();
        invalidate();
    }

    public void setTextBackgroundPanY(float f) {
        this.W = f;
        l();
        invalidate();
    }

    public void setTextBackgroundRotate(float f) {
        this.b0 = f;
        l();
        invalidate();
    }

    public void setTextBackgroundZoom(float f) {
        this.a0 = f;
        l();
        invalidate();
    }

    public void setTextFillColor(int i) {
        this.c = i;
        invalidate();
    }

    public void setTextOutlineColor(int i) {
        this.d = i;
        this.e = true;
        invalidate();
    }

    public void setTextOutlineThickness(float f) {
        this.r = f;
        this.e = true;
        if (Float.isNaN(f)) {
            this.r = 1.0f;
            this.e = false;
        }
        invalidate();
    }

    public void setTextPanX(float f) {
        this.O = f;
        invalidate();
    }

    public void setTextPanY(float f) {
        this.P = f;
        invalidate();
    }

    public void setTextSize(float f) {
        this.m = f;
        StringBuilder sb = new StringBuilder();
        sb.append(sz.a());
        sb.append("  ");
        sb.append(f);
        sb.append(" / ");
        sb.append(this.n);
        TextPaint textPaint = this.a;
        if (!Float.isNaN(this.n)) {
            f = this.n;
        }
        textPaint.setTextSize(f);
        f(Float.isNaN(this.n) ? 1.0f : this.m / this.n);
        requestLayout();
        invalidate();
    }

    public void setTextureHeight(float f) {
        this.M = f;
        l();
        invalidate();
    }

    public void setTextureWidth(float f) {
        this.N = f;
        l();
        invalidate();
    }

    public void setTypeface(Typeface typeface) {
        if (this.a.getTypeface() != typeface) {
            this.a.setTypeface(typeface);
            if (this.A != null) {
                this.A = null;
                requestLayout();
                invalidate();
            }
        }
    }

    public MotionLabel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new TextPaint();
        this.b = new Path();
        this.c = 65535;
        this.d = 65535;
        this.e = false;
        this.f = 0.0f;
        this.g = Float.NaN;
        this.m = 48.0f;
        this.n = Float.NaN;
        this.r = 0.0f;
        this.s = "Hello World";
        this.t = true;
        this.u = new Rect();
        this.v = 1;
        this.w = 1;
        this.x = 1;
        this.y = 1;
        this.B = 8388659;
        this.C = 0;
        this.D = false;
        this.M = Float.NaN;
        this.N = Float.NaN;
        this.O = 0.0f;
        this.P = 0.0f;
        this.Q = new Paint();
        this.R = 0;
        this.V = Float.NaN;
        this.W = Float.NaN;
        this.a0 = Float.NaN;
        this.b0 = Float.NaN;
        g(context, attributeSet);
    }

    public MotionLabel(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new TextPaint();
        this.b = new Path();
        this.c = 65535;
        this.d = 65535;
        this.e = false;
        this.f = 0.0f;
        this.g = Float.NaN;
        this.m = 48.0f;
        this.n = Float.NaN;
        this.r = 0.0f;
        this.s = "Hello World";
        this.t = true;
        this.u = new Rect();
        this.v = 1;
        this.w = 1;
        this.x = 1;
        this.y = 1;
        this.B = 8388659;
        this.C = 0;
        this.D = false;
        this.M = Float.NaN;
        this.N = Float.NaN;
        this.O = 0.0f;
        this.P = 0.0f;
        this.Q = new Paint();
        this.R = 0;
        this.V = Float.NaN;
        this.W = Float.NaN;
        this.a0 = Float.NaN;
        this.b0 = Float.NaN;
        g(context, attributeSet);
    }
}

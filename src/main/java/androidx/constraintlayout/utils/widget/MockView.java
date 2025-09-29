package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.R$styleable;
import com.facebook.imageutils.JfifUtil;

/* loaded from: classes.dex */
public class MockView extends View {
    public Paint a;
    public Paint b;
    public Paint c;
    public boolean d;
    public boolean e;
    public String f;
    public Rect g;
    public int i;
    public int j;
    public int m;
    public int n;

    public MockView(Context context) {
        super(context);
        this.a = new Paint();
        this.b = new Paint();
        this.c = new Paint();
        this.d = true;
        this.e = true;
        this.f = null;
        this.g = new Rect();
        this.i = Color.argb(JfifUtil.MARKER_FIRST_BYTE, 0, 0, 0);
        this.j = Color.argb(JfifUtil.MARKER_FIRST_BYTE, 200, 200, 200);
        this.m = Color.argb(JfifUtil.MARKER_FIRST_BYTE, 50, 50, 50);
        this.n = 4;
        a(context, null);
    }

    private void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MockView);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R$styleable.MockView_mock_label) {
                    this.f = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == R$styleable.MockView_mock_showDiagonals) {
                    this.d = typedArrayObtainStyledAttributes.getBoolean(index, this.d);
                } else if (index == R$styleable.MockView_mock_diagonalsColor) {
                    this.i = typedArrayObtainStyledAttributes.getColor(index, this.i);
                } else if (index == R$styleable.MockView_mock_labelBackgroundColor) {
                    this.m = typedArrayObtainStyledAttributes.getColor(index, this.m);
                } else if (index == R$styleable.MockView_mock_labelColor) {
                    this.j = typedArrayObtainStyledAttributes.getColor(index, this.j);
                } else if (index == R$styleable.MockView_mock_showLabel) {
                    this.e = typedArrayObtainStyledAttributes.getBoolean(index, this.e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.f == null) {
            try {
                this.f = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        this.a.setColor(this.i);
        this.a.setAntiAlias(true);
        this.b.setColor(this.j);
        this.b.setAntiAlias(true);
        this.c.setColor(this.m);
        this.n = Math.round(this.n * (getResources().getDisplayMetrics().xdpi / 160.0f));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.d) {
            width--;
            height--;
            float f = width;
            float f2 = height;
            canvas.drawLine(0.0f, 0.0f, f, f2, this.a);
            canvas.drawLine(0.0f, f2, f, 0.0f, this.a);
            canvas.drawLine(0.0f, 0.0f, f, 0.0f, this.a);
            canvas.drawLine(f, 0.0f, f, f2, this.a);
            canvas.drawLine(f, f2, 0.0f, f2, this.a);
            canvas.drawLine(0.0f, f2, 0.0f, 0.0f, this.a);
        }
        String str = this.f;
        if (str == null || !this.e) {
            return;
        }
        this.b.getTextBounds(str, 0, str.length(), this.g);
        float fWidth = (width - this.g.width()) / 2.0f;
        float fHeight = ((height - this.g.height()) / 2.0f) + this.g.height();
        this.g.offset((int) fWidth, (int) fHeight);
        Rect rect = this.g;
        int i = rect.left;
        int i2 = this.n;
        rect.set(i - i2, rect.top - i2, rect.right + i2, rect.bottom + i2);
        canvas.drawRect(this.g, this.c);
        canvas.drawText(this.f, fWidth, fHeight, this.b);
    }

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Paint();
        this.b = new Paint();
        this.c = new Paint();
        this.d = true;
        this.e = true;
        this.f = null;
        this.g = new Rect();
        this.i = Color.argb(JfifUtil.MARKER_FIRST_BYTE, 0, 0, 0);
        this.j = Color.argb(JfifUtil.MARKER_FIRST_BYTE, 200, 200, 200);
        this.m = Color.argb(JfifUtil.MARKER_FIRST_BYTE, 50, 50, 50);
        this.n = 4;
        a(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new Paint();
        this.b = new Paint();
        this.c = new Paint();
        this.d = true;
        this.e = true;
        this.f = null;
        this.g = new Rect();
        this.i = Color.argb(JfifUtil.MARKER_FIRST_BYTE, 0, 0, 0);
        this.j = Color.argb(JfifUtil.MARKER_FIRST_BYTE, 200, 200, 200);
        this.m = Color.argb(JfifUtil.MARKER_FIRST_BYTE, 50, 50, 50);
        this.n = 4;
        a(context, attributeSet);
    }
}

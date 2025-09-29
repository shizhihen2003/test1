package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import androidx.emoji2.text.c;

/* loaded from: classes.dex */
public final class lh2 extends f80 {
    public static Paint f;

    public lh2(e80 e80Var) {
        super(e80Var);
    }

    public static Paint c() {
        if (f == null) {
            TextPaint textPaint = new TextPaint();
            f = textPaint;
            textPaint.setColor(c.b().c());
            f.setStyle(Paint.Style.FILL);
        }
        return f;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f2, int i3, int i4, int i5, Paint paint) {
        if (c.b().i()) {
            canvas.drawRect(f2, i3, f2 + b(), i5, c());
        }
        a().a(canvas, f2, i4, paint);
    }
}

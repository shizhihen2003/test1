package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;

/* loaded from: classes.dex */
public final class at2 extends View {
    public String a;
    public int b;
    public m03 c;
    public Paint d;
    public Paint e;
    public Rect f;

    public at2(Context context, m03 m03Var) {
        super(context);
        this.a = "";
        this.b = 0;
        this.c = m03Var;
        this.d = new Paint();
        this.f = new Rect();
        this.d.setAntiAlias(true);
        this.d.setColor(-16777216);
        this.d.setStrokeWidth(z33.a * 2.0f);
        this.d.setStyle(Paint.Style.STROKE);
        Paint paint = new Paint();
        this.e = paint;
        paint.setAntiAlias(true);
        this.e.setColor(-16777216);
        this.e.setTextSize(z33.a * 20.0f);
    }

    public final void a() {
        this.d = null;
        this.e = null;
        this.f = null;
        this.a = null;
    }

    public final void b(int i) {
        this.b = i;
    }

    public final void c(String str) {
        this.a = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        r2 = r15.b;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onDraw(android.graphics.Canvas r16) {
        /*
            Method dump skipped, instructions count: 205
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at2.onDraw(android.graphics.Canvas):void");
    }
}

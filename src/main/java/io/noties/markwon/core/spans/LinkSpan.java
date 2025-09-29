package io.noties.markwon.core.spans;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import defpackage.b91;
import defpackage.d21;

/* loaded from: classes2.dex */
public class LinkSpan extends URLSpan {
    public final b91 a;
    public final String b;
    public final d21 c;

    public LinkSpan(b91 b91Var, String str, d21 d21Var) {
        super(str);
        this.a = b91Var;
        this.b = str;
        this.c = d21Var;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        this.c.a(view, this.b);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        this.a.f(textPaint);
    }
}

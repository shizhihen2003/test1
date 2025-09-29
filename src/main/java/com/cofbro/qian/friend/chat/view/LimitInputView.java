package com.cofbro.qian.friend.chat.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextPaint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatEditText;
import com.cofbro.qian.R;
import com.google.android.material.internal.ViewUtils;
import defpackage.n72;
import defpackage.rt0;

@SuppressLint({"UseCompatLoadingForDrawables"})
/* loaded from: classes.dex */
public final class LimitInputView extends AppCompatEditText {
    public int a;
    public final float b;
    public final float c;
    public int d;
    public final TextPaint e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LimitInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        rt0.f(context, n72.a("BfQ/SK+hag==\n", "ZptRPMrZHn8=\n"));
        setBackground(getResources().getDrawable(R.drawable.inputview_bg));
        setTextCursorDrawable(getResources().getDrawable(R.drawable.inputview_cursor));
        setMaxHeight((int) a(300));
        setTextSize(a(4));
        this.a = 300;
        this.b = a(15);
        this.c = a(3);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(8.0f);
        textPaint.setAntiAlias(true);
        textPaint.setDither(true);
        this.e = textPaint;
    }

    public final float a(int i) {
        return ViewUtils.dpToPx(getContext(), i);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.e.setTextSize(getWidth() / 25.0f);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i4 == 0 || this.d != 0) {
            return;
        }
        this.d = i2 - i4;
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        if (String.valueOf(getText()).length() > this.a) {
            Editable text = getText();
            rt0.c(text);
            setText(text.subSequence(0, this.a).toString());
            Editable text2 = getText();
            rt0.c(text2);
            setSelection(text2.length());
        }
    }

    public final void setMaxTextLength(int i) {
        this.a = i;
    }
}

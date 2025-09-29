package com.cofbro.qian.view;

import android.content.Context;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.cofbro.qian.R;
import com.cofbro.qian.view.VerifyCodeView;
import defpackage.e60;
import defpackage.n72;
import defpackage.pi2;
import defpackage.rt0;
import defpackage.vt;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class VerifyCodeView extends ViewGroup {
    public Function1 a;
    public int b;
    public int c;
    public final int d;
    public int e;
    public final ArrayList f;

    public static final class a implements TextWatcher {
        public final /* synthetic */ EditText a;
        public final /* synthetic */ VerifyCodeView b;

        public a(EditText editText, VerifyCodeView verifyCodeView) {
            this.a = editText;
            this.b = verifyCodeView;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            Function1 function1;
            if (editable == null || this.a.getText().length() != 1) {
                return;
            }
            if (this.b.e == 3 && (function1 = this.b.a) != null) {
                function1.invoke(this.b.getSMSCode());
            }
            this.b.i();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerifyCodeView(Context context) {
        super(context);
        rt0.f(context, n72.a("rBzCVJ/xqA==\n", "z3OsIPqJ3Nw=\n"));
        Context context2 = getContext();
        rt0.e(context2, n72.a("AIDlrlqZMHMfkbnDG9lt\n", "Z+WR7TX3RBY=\n"));
        this.d = e60.a(context2, 10);
        this.f = new ArrayList();
    }

    private final EditText getCurrentEditText() {
        Object obj = this.f.get(this.e);
        rt0.e(obj, n72.a("MT4e/OcmGSo=\n", "Vltq1MkINwM=\n"));
        return (EditText) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSMSCode() {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            sb.append((CharSequence) ((EditText) it.next()).getText());
        }
        String string = sb.toString();
        rt0.e(string, n72.a("Kbb8A0XM6NN194FZHg==\n", "XdmvdzelhrQ=\n"));
        return string;
    }

    public static final boolean h(VerifyCodeView verifyCodeView, View view, int i, KeyEvent keyEvent) {
        Editable text;
        rt0.f(verifyCodeView, n72.a("82+US6B6\n", "hwf9OIRKC34=\n"));
        if (i != 67 || keyEvent.getAction() != 0) {
            return false;
        }
        EditText editText = view instanceof EditText ? (EditText) view : null;
        if (editText == null || (text = editText.getText()) == null || text.length() != 0) {
            return false;
        }
        verifyCodeView.k();
        verifyCodeView.getCurrentEditText().getText().clear();
        return false;
    }

    public static final void j(VerifyCodeView verifyCodeView) {
        rt0.f(verifyCodeView, n72.a("SGi5LhCY\n", "PADQXTSo/Yo=\n"));
        ((EditText) vt.B(verifyCodeView.f)).requestFocus();
        Object systemService = verifyCodeView.getContext().getSystemService(n72.a("iwpHe7P+Lr2WDFhq\n", "4mQ3DsehQ9g=\n"));
        rt0.d(systemService, n72.a("QTgWbjFauYZBIg4ic1z4i04+DiJlVviGQCNXbGRVtMhbNApnMVi2jF0iE2Y/T7GNWGMTbGFMrIVK\nORJtdReRhl84Dk90TbCHSwAbbHBevZo=\n", "L016AhE52Og=\n"));
        ((InputMethodManager) systemService).showSoftInput((View) vt.B(verifyCodeView.f), 0);
    }

    public final void g() {
        for (int i = 0; i < 4; i++) {
            EditText editText = new EditText(getContext());
            if (Build.VERSION.SDK_INT >= 29) {
                editText.setTextCursorDrawable(R.drawable.cursor_color_shape);
            }
            editText.setGravity(17);
            editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(1)});
            editText.setInputType(3);
            editText.setTextSize(35.0f);
            editText.addTextChangedListener(new a(editText, this));
            editText.setOnKeyListener(new View.OnKeyListener() { // from class: sk2
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                    return VerifyCodeView.h(this.a, view, i2, keyEvent);
                }
            });
            addView(editText);
            this.f.add(editText);
        }
    }

    public final void i() {
        int i = this.e + 1;
        this.e = i;
        if (i < 4) {
            ((EditText) this.f.get(i)).requestFocus();
        } else {
            this.e = 3;
        }
    }

    public final void k() {
        int i = this.e - 1;
        this.e = i;
        if (i >= 0) {
            ((EditText) this.f.get(i)).requestFocus();
        } else {
            this.e = 0;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        postDelayed(new Runnable() { // from class: tk2
            @Override // java.lang.Runnable
            public final void run() {
                VerifyCodeView.j(this.a);
            }
        }, 200L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < 4; i5++) {
            View childAt = getChildAt(i5);
            int i6 = this.b;
            int i7 = this.c;
            int i8 = i6 + ((this.d + i7) * i5);
            childAt.layout(i8, 0, i8 + i7, i7 + 10);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        this.c = (getWidth() - (this.d * 3)) / 6;
        this.b = ((getWidth() - (this.c * 4)) - (this.d * 3)) / 2;
    }

    public final void setCodeCallback(Function1<? super String, pi2> function1) {
        rt0.f(function1, n72.a("cOxRU98HFj8=\n", "E409P71mdVQ=\n"));
        this.a = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerifyCodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        rt0.f(context, n72.a("W40IT4tZUw==\n", "OOJmO+4hJwU=\n"));
        rt0.f(attributeSet, n72.a("kZi9kTM5YB+Vv6yX\n", "8OzJ41pbFWs=\n"));
        Context context2 = getContext();
        rt0.e(context2, n72.a("Rr+3vSPch4xZruvQYpza\n", "IdrD/kyy8+k=\n"));
        this.d = e60.a(context2, 10);
        this.f = new ArrayList();
        g();
    }
}

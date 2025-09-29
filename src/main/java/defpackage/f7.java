package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R$attr;
import androidx.appcompat.app.a;
import androidx.appcompat.app.c;
import defpackage.f2;
import defpackage.uz0;

/* loaded from: classes.dex */
public class f7 extends cv implements s6 {
    private c mDelegate;
    private final uz0.a mKeyDispatcher;

    public f7(Context context, int i) {
        super(context, getThemeResId(context, i));
        this.mKeyDispatcher = new uz0.a() { // from class: e7
            @Override // uz0.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.a.superDispatchKeyEvent(keyEvent);
            }
        };
        c delegate = getDelegate();
        delegate.P(getThemeResId(context, i));
        delegate.y(null);
    }

    public static int getThemeResId(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.dialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // defpackage.cv, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        getDelegate().c(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        getDelegate().z();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return uz0.e(this.mKeyDispatcher, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i) {
        return (T) getDelegate().j(i);
    }

    public c getDelegate() {
        if (this.mDelegate == null) {
            this.mDelegate = c.i(this, this);
        }
        return this.mDelegate;
    }

    public a getSupportActionBar() {
        return getDelegate().s();
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        getDelegate().u();
    }

    @Override // defpackage.cv, android.app.Dialog
    public void onCreate(Bundle bundle) {
        getDelegate().t();
        super.onCreate(bundle);
        getDelegate().y(bundle);
    }

    @Override // defpackage.cv, android.app.Dialog
    public void onStop() {
        super.onStop();
        getDelegate().E();
    }

    @Override // defpackage.s6
    public void onSupportActionModeFinished(f2 f2Var) {
    }

    @Override // defpackage.s6
    public void onSupportActionModeStarted(f2 f2Var) {
    }

    @Override // defpackage.s6
    public f2 onWindowStartingSupportActionMode(f2.a aVar) {
        return null;
    }

    @Override // defpackage.cv, android.app.Dialog
    public void setContentView(int i) {
        getDelegate().J(i);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        getDelegate().Q(charSequence);
    }

    public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean supportRequestWindowFeature(int i) {
        return getDelegate().H(i);
    }

    @Override // defpackage.cv, android.app.Dialog
    public void setContentView(View view) {
        getDelegate().K(view);
    }

    @Override // defpackage.cv, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        getDelegate().L(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        getDelegate().Q(getContext().getString(i));
    }

    public f7(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context);
        this.mKeyDispatcher = new uz0.a() { // from class: e7
            @Override // uz0.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.a.superDispatchKeyEvent(keyEvent);
            }
        };
        setCancelable(z);
        setOnCancelListener(onCancelListener);
    }
}

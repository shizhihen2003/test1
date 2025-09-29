package com.google.android.material.timepicker;

import android.content.Context;
import android.view.View;
import defpackage.k0;
import defpackage.p1;

/* loaded from: classes2.dex */
class ClickActionDelegate extends k0 {
    private final p1.a clickAction;

    public ClickActionDelegate(Context context, int i) {
        this.clickAction = new p1.a(16, context.getString(i));
    }

    @Override // defpackage.k0
    public void onInitializeAccessibilityNodeInfo(View view, p1 p1Var) {
        super.onInitializeAccessibilityNodeInfo(view, p1Var);
        p1Var.b(this.clickAction);
    }
}

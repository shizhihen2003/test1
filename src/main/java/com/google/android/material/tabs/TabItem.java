package com.google.android.material.tabs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.R;
import defpackage.me2;

/* loaded from: classes2.dex */
public class TabItem extends View {
    public final int customLayout;
    public final Drawable icon;
    public final CharSequence text;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        me2 me2VarU = me2.u(context, attributeSet, R.styleable.TabItem);
        this.text = me2VarU.p(R.styleable.TabItem_android_text);
        this.icon = me2VarU.g(R.styleable.TabItem_android_icon);
        this.customLayout = me2VarU.n(R.styleable.TabItem_android_layout, 0);
        me2VarU.w();
    }
}

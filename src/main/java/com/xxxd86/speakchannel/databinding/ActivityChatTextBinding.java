package com.xxxd86.speakchannel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.xxxd86.speakchannel.R$id;
import com.xxxd86.speakchannel.R$layout;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes2.dex */
public final class ActivityChatTextBinding implements ql2 {
    public final Button button;
    public final EditText editTextText;
    public final ConstraintLayout main;
    private final ConstraintLayout rootView;

    private ActivityChatTextBinding(ConstraintLayout constraintLayout, Button button, EditText editText, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.button = button;
        this.editTextText = editText;
        this.main = constraintLayout2;
    }

    public static ActivityChatTextBinding bind(View view) {
        int i = R$id.button;
        Button button = (Button) rl2.a(view, i);
        if (button != null) {
            i = R$id.editTextText;
            EditText editText = (EditText) rl2.a(view, i);
            if (editText != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                return new ActivityChatTextBinding(constraintLayout, button, editText, constraintLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityChatTextBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityChatTextBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.activity_chat_text, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}

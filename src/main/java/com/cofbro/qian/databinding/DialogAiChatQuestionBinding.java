package com.cofbro.qian.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;

/* loaded from: classes.dex */
public final class DialogAiChatQuestionBinding implements ql2 {
    private final ConstraintLayout rootView;

    private DialogAiChatQuestionBinding(ConstraintLayout constraintLayout) {
        this.rootView = constraintLayout;
    }

    public static DialogAiChatQuestionBinding bind(View view) {
        if (view != null) {
            return new DialogAiChatQuestionBinding((ConstraintLayout) view);
        }
        throw new NullPointerException(n72.a("qLwjIDty8Kc=\n", "2tNMVG0bldA=\n"));
    }

    public static DialogAiChatQuestionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static DialogAiChatQuestionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_ai_chat_question, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}

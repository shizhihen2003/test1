package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.cofbro.qian.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class ActivityChatBinding implements ql2 {
    public final ConstraintLayout constraintLayout10;
    public final EditText etSendMsg;
    public final ImageView ivMoreOption;
    public final ImageView ivSend;
    public final SmartRefreshLayout refreshLayout;
    private final ConstraintLayout rootView;
    public final RecyclerView rvChat;
    public final ImageView topAvatar;
    public final ImageView topBack;
    public final ConstraintLayout topBar;
    public final TextView topName;

    private ActivityChatBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, EditText editText, ImageView imageView, ImageView imageView2, SmartRefreshLayout smartRefreshLayout, RecyclerView recyclerView, ImageView imageView3, ImageView imageView4, ConstraintLayout constraintLayout3, TextView textView) {
        this.rootView = constraintLayout;
        this.constraintLayout10 = constraintLayout2;
        this.etSendMsg = editText;
        this.ivMoreOption = imageView;
        this.ivSend = imageView2;
        this.refreshLayout = smartRefreshLayout;
        this.rvChat = recyclerView;
        this.topAvatar = imageView3;
        this.topBack = imageView4;
        this.topBar = constraintLayout3;
        this.topName = textView;
    }

    public static ActivityChatBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.constraintLayout10;
        ConstraintLayout constraintLayout = (ConstraintLayout) rl2.a(view, i);
        if (constraintLayout != null) {
            i = R.id.et_send_msg;
            EditText editText = (EditText) rl2.a(view, i);
            if (editText != null) {
                i = R.id.iv_more_option;
                ImageView imageView = (ImageView) rl2.a(view, i);
                if (imageView != null) {
                    i = R.id.iv_send;
                    ImageView imageView2 = (ImageView) rl2.a(view, i);
                    if (imageView2 != null) {
                        i = R.id.refreshLayout;
                        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) rl2.a(view, i);
                        if (smartRefreshLayout != null) {
                            i = R.id.rvChat;
                            RecyclerView recyclerView = (RecyclerView) rl2.a(view, i);
                            if (recyclerView != null) {
                                i = R.id.topAvatar;
                                ImageView imageView3 = (ImageView) rl2.a(view, i);
                                if (imageView3 != null) {
                                    i = R.id.topBack;
                                    ImageView imageView4 = (ImageView) rl2.a(view, i);
                                    if (imageView4 != null) {
                                        i = R.id.topBar;
                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) rl2.a(view, i);
                                        if (constraintLayout2 != null) {
                                            i = R.id.topName;
                                            TextView textView = (TextView) rl2.a(view, i);
                                            if (textView != null) {
                                                return new ActivityChatBinding((ConstraintLayout) view, constraintLayout, editText, imageView, imageView2, smartRefreshLayout, recyclerView, imageView3, imageView4, constraintLayout2, textView);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("mpLxn/SdyGilnvOZ9IHKLPeN64nq09gho5OipdnJjw==\n", "1/uC7J3zr0g=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ActivityChatBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityChatBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_chat, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}

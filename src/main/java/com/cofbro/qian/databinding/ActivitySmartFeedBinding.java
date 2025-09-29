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
public final class ActivitySmartFeedBinding implements ql2 {
    public final ConstraintLayout constraintLayout10;
    public final EditText etSendMsg;
    public final ImageView ivAiPhoneChat;
    public final ImageView ivAiSend;
    public final ImageView ivMoreOption;
    public final SmartRefreshLayout refreshLayout;
    private final ConstraintLayout rootView;
    public final RecyclerView rvChat;
    public final ImageView topBack;
    public final ConstraintLayout topBar;
    public final TextView topName;

    private ActivitySmartFeedBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, EditText editText, ImageView imageView, ImageView imageView2, ImageView imageView3, SmartRefreshLayout smartRefreshLayout, RecyclerView recyclerView, ImageView imageView4, ConstraintLayout constraintLayout3, TextView textView) {
        this.rootView = constraintLayout;
        this.constraintLayout10 = constraintLayout2;
        this.etSendMsg = editText;
        this.ivAiPhoneChat = imageView;
        this.ivAiSend = imageView2;
        this.ivMoreOption = imageView3;
        this.refreshLayout = smartRefreshLayout;
        this.rvChat = recyclerView;
        this.topBack = imageView4;
        this.topBar = constraintLayout3;
        this.topName = textView;
    }

    public static ActivitySmartFeedBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.constraintLayout10;
        ConstraintLayout constraintLayout = (ConstraintLayout) rl2.a(view, i);
        if (constraintLayout != null) {
            i = R.id.et_send_msg;
            EditText editText = (EditText) rl2.a(view, i);
            if (editText != null) {
                i = R.id.iv_ai_phone_chat;
                ImageView imageView = (ImageView) rl2.a(view, i);
                if (imageView != null) {
                    i = R.id.iv_ai_send;
                    ImageView imageView2 = (ImageView) rl2.a(view, i);
                    if (imageView2 != null) {
                        i = R.id.iv_more_option;
                        ImageView imageView3 = (ImageView) rl2.a(view, i);
                        if (imageView3 != null) {
                            i = R.id.refreshLayout;
                            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) rl2.a(view, i);
                            if (smartRefreshLayout != null) {
                                i = R.id.rvChat;
                                RecyclerView recyclerView = (RecyclerView) rl2.a(view, i);
                                if (recyclerView != null) {
                                    i = R.id.topBack;
                                    ImageView imageView4 = (ImageView) rl2.a(view, i);
                                    if (imageView4 != null) {
                                        i = R.id.topBar;
                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) rl2.a(view, i);
                                        if (constraintLayout2 != null) {
                                            i = R.id.topName;
                                            TextView textView = (TextView) rl2.a(view, i);
                                            if (textView != null) {
                                                return new ActivitySmartFeedBinding((ConstraintLayout) view, constraintLayout, editText, imageView, imageView2, imageView3, smartRefreshLayout, recyclerView, imageView4, constraintLayout2, textView);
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
        throw new NullPointerException(n72.a("35o7civm0o7gljl0K/rQyrKFIWQ1qMLH5ptoSAaylQ==\n", "kvNIAUKIta4=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ActivitySmartFeedBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivitySmartFeedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_smart_feed, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}

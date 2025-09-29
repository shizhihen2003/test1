package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class ActivityFeedbackCommonProblemBinding implements ql2 {
    public final TextView aiFeed;
    public final ImageView ivMoreOption;
    public final TextView normalFeed;
    private final ConstraintLayout rootView;
    public final ImageView topBack;
    public final ConstraintLayout topBar;
    public final TextView topName;
    public final WebView webview;

    private ActivityFeedbackCommonProblemBinding(ConstraintLayout constraintLayout, TextView textView, ImageView imageView, TextView textView2, ImageView imageView2, ConstraintLayout constraintLayout2, TextView textView3, WebView webView) {
        this.rootView = constraintLayout;
        this.aiFeed = textView;
        this.ivMoreOption = imageView;
        this.normalFeed = textView2;
        this.topBack = imageView2;
        this.topBar = constraintLayout2;
        this.topName = textView3;
        this.webview = webView;
    }

    public static ActivityFeedbackCommonProblemBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.ai_feed;
        TextView textView = (TextView) rl2.a(view, i);
        if (textView != null) {
            i = R.id.iv_more_option;
            ImageView imageView = (ImageView) rl2.a(view, i);
            if (imageView != null) {
                i = R.id.normal_feed;
                TextView textView2 = (TextView) rl2.a(view, i);
                if (textView2 != null) {
                    i = R.id.topBack;
                    ImageView imageView2 = (ImageView) rl2.a(view, i);
                    if (imageView2 != null) {
                        i = R.id.topBar;
                        ConstraintLayout constraintLayout = (ConstraintLayout) rl2.a(view, i);
                        if (constraintLayout != null) {
                            i = R.id.topName;
                            TextView textView3 = (TextView) rl2.a(view, i);
                            if (textView3 != null) {
                                i = R.id.webview;
                                WebView webView = (WebView) rl2.a(view, i);
                                if (webView != null) {
                                    return new ActivityFeedbackCommonProblemBinding((ConstraintLayout) view, textView, imageView, textView2, imageView2, constraintLayout, textView3, webView);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("nVogng2pMOaiViKYDbUyovBFOogT5yCvpFtzpCD9dw==\n", "0DNT7WTHV8Y=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ActivityFeedbackCommonProblemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityFeedbackCommonProblemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_feedback_common_problem, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}

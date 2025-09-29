package com.cofbro.qian.feedback;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.hymvvmutils.base.BaseActivity;
import com.cofbro.qian.databinding.ActivityFeedbackCommonProblemBinding;
import com.cofbro.qian.feedback.FeedbackCommonProblemActivity;
import com.cofbro.qian.feedback.feed.FeedbackActivity;
import com.cofbro.qian.feedback.feed.ai.SmartFeedActivity;
import defpackage.af2;
import defpackage.e60;
import defpackage.ik2;
import defpackage.n72;
import defpackage.pi2;
import defpackage.rt0;
import defpackage.u01;
import java.util.Collections;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class FeedbackCommonProblemActivity extends BaseActivity<FeedbackCommonProblemViewModel, ActivityFeedbackCommonProblemBinding> {
    public final String a = n72.a("JLBHscSr8NQjt0+mke27pCOqWLGKq6mSJ65OptDsq5Yu5k29kuHinSu1Tu7Rq/CaLL1Zu5fggJox\nqk6g0cCwiSO8RruQqq+fJA==\n", "Qtkr1P6E3/s=\n");

    public static final class a extends u01 implements Function0 {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m7invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m7invoke() {
            FeedbackCommonProblemActivity.this.startActivityForResult(new Intent(FeedbackCommonProblemActivity.this, (Class<?>) SmartFeedActivity.class), 101);
        }
    }

    public static final class b extends u01 implements Function0 {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m8invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m8invoke() {
            FeedbackCommonProblemActivity.this.startActivityForResult(new Intent(FeedbackCommonProblemActivity.this, (Class<?>) FeedbackActivity.class), 101);
        }
    }

    public static final class c extends WebChromeClient {
    }

    public static final class d extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            WebResourceResponse webResourceResponseShouldInterceptRequest = super.shouldInterceptRequest(webView, webResourceRequest);
            if (webResourceResponseShouldInterceptRequest != null) {
                webResourceResponseShouldInterceptRequest.setResponseHeaders(Collections.singletonMap(n72.a("lXVHU87t9Ni7eFBE0vL02rh6S0GQ0avys39K\n", "1BYkNr2e2Zs=\n"), n72.a("Nw==\n", "Hbdg2kkEC04=\n")));
            }
            return webResourceResponseShouldInterceptRequest;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return true;
        }
    }

    private final void M() {
        TextView textView;
        TextView textView2;
        ImageView imageView;
        ConstraintLayout constraintLayout;
        ActivityFeedbackCommonProblemBinding binding = getBinding();
        if (binding != null && (constraintLayout = binding.topBar) != null) {
            int iA = ik2.a(this) + e60.a(this, 50);
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            layoutParams.height = iA;
            constraintLayout.setLayoutParams(layoutParams);
        }
        ActivityFeedbackCommonProblemBinding binding2 = getBinding();
        if (binding2 != null && (imageView = binding2.topBack) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: ic0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FeedbackCommonProblemActivity.N(this.a, view);
                }
            });
        }
        ActivityFeedbackCommonProblemBinding binding3 = getBinding();
        if (binding3 != null && (textView2 = binding3.aiFeed) != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: jc0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FeedbackCommonProblemActivity.O(this.a, view);
                }
            });
        }
        ActivityFeedbackCommonProblemBinding binding4 = getBinding();
        if (binding4 == null || (textView = binding4.normalFeed) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: kc0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedbackCommonProblemActivity.P(this.a, view);
            }
        });
    }

    public static final void N(FeedbackCommonProblemActivity feedbackCommonProblemActivity, View view) {
        rt0.f(feedbackCommonProblemActivity, n72.a("Kcs2pUwl\n", "XaNf1mgV0K4=\n"));
        feedbackCommonProblemActivity.finish();
    }

    public static final void O(FeedbackCommonProblemActivity feedbackCommonProblemActivity, View view) {
        rt0.f(feedbackCommonProblemActivity, n72.a("zcTmnNUW\n", "uayP7/Emk4Y=\n"));
        feedbackCommonProblemActivity.L(feedbackCommonProblemActivity.new a());
    }

    public static final void P(FeedbackCommonProblemActivity feedbackCommonProblemActivity, View view) {
        rt0.f(feedbackCommonProblemActivity, n72.a("nH1nQp3e\n", "6BUOMbnukFg=\n"));
        feedbackCommonProblemActivity.L(feedbackCommonProblemActivity.new b());
    }

    public final void L(Function0 function0) {
        if (getIntent().getBooleanExtra(n72.a("erJHeQ==\n", "CdsgFzO7KLM=\n"), true)) {
            function0.invoke();
        } else {
            af2.g(n72.a("lIVfbXcDHInUz001FwRy89SLDRVlb0G4lJVzYFMHHozHz1UdjA==\n", "fCroiPKL+RU=\n"));
        }
    }

    public final void Q() {
        ActivityFeedbackCommonProblemBinding binding = getBinding();
        WebView webView = binding != null ? binding.webview : null;
        if (webView != null) {
            webView.setWebChromeClient(new c());
        }
        ActivityFeedbackCommonProblemBinding binding2 = getBinding();
        WebView webView2 = binding2 != null ? binding2.webview : null;
        if (webView2 == null) {
            return;
        }
        webView2.setWebViewClient(new d());
    }

    @Override // com.cofbro.hymvvmutils.base.BaseActivity
    public void onActivityCreated(Bundle bundle) {
        WebView webView;
        WebView webView2;
        WebSettings settings;
        M();
        ActivityFeedbackCommonProblemBinding binding = getBinding();
        if (binding != null && (webView2 = binding.webview) != null && (settings = webView2.getSettings()) != null) {
            settings.setJavaScriptEnabled(true);
            settings.setDefaultTextEncodingName(n72.a("rzB06Mw=\n", "+mQyxfTkoYU=\n"));
            settings.setLoadWithOverviewMode(true);
            settings.setAllowFileAccess(true);
            settings.setCacheMode(1);
            settings.setLoadWithOverviewMode(true);
            settings.setAllowFileAccess(true);
            settings.setAllowFileAccessFromFileURLs(true);
            settings.setAllowUniversalAccessFromFileURLs(true);
        }
        Q();
        ActivityFeedbackCommonProblemBinding binding2 = getBinding();
        if (binding2 == null || (webView = binding2.webview) == null) {
            return;
        }
        webView.loadUrl(this.a);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        WebView webView;
        WebView webView2;
        ActivityFeedbackCommonProblemBinding binding = getBinding();
        if (binding == null || (webView = binding.webview) == null || !webView.canGoBack()) {
            finish();
            return;
        }
        ActivityFeedbackCommonProblemBinding binding2 = getBinding();
        if (binding2 == null || (webView2 = binding2.webview) == null) {
            return;
        }
        webView2.goBack();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        WebView webView;
        WebView webView2;
        WebView webView3;
        WebView webView4;
        ActivityFeedbackCommonProblemBinding binding = getBinding();
        if ((binding != null ? binding.webview : null) != null) {
            ActivityFeedbackCommonProblemBinding binding2 = getBinding();
            if (binding2 != null && (webView4 = binding2.webview) != null) {
                webView4.loadDataWithBaseURL(null, "", n72.a("wrWpNUVW3Lfa\n", "ttDRQWo+qNo=\n"), n72.a("d1U2RkE=\n", "AiFQa3me2sw=\n"), null);
            }
            ActivityFeedbackCommonProblemBinding binding3 = getBinding();
            if (binding3 != null && (webView3 = binding3.webview) != null) {
                webView3.clearHistory();
            }
            ActivityFeedbackCommonProblemBinding binding4 = getBinding();
            ViewParent parent = (binding4 == null || (webView2 = binding4.webview) == null) ? null : webView2.getParent();
            rt0.d(parent, n72.a("ZdZ2zBfkFb1lzG6AVeJUsGrQboBD6FS9ZM03zkLrGPN/2mrFF+Yat3nMc8QZ8R22fI1MyVLwM6Fk\n1mo=\n", "C6MaoDeHdNM=\n"));
            ViewGroup viewGroup = (ViewGroup) parent;
            ActivityFeedbackCommonProblemBinding binding5 = getBinding();
            viewGroup.removeView(binding5 != null ? binding5.webview : null);
            ActivityFeedbackCommonProblemBinding binding6 = getBinding();
            if (binding6 != null && (webView = binding6.webview) != null) {
                webView.destroy();
            }
        }
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        ActivityFeedbackCommonProblemBinding binding;
        WebView webView;
        WebView webView2;
        if (i != 4 || (binding = getBinding()) == null || (webView = binding.webview) == null || !webView.canGoBack()) {
            onBackPressed();
            return super.onKeyDown(i, keyEvent);
        }
        ActivityFeedbackCommonProblemBinding binding2 = getBinding();
        if (binding2 != null && (webView2 = binding2.webview) != null) {
            webView2.goBack();
        }
        return true;
    }
}

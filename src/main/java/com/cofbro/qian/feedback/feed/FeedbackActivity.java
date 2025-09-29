package com.cofbro.qian.feedback.feed;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import com.cofbro.hymvvmutils.base.BaseActivity;
import com.cofbro.qian.R;
import com.cofbro.qian.databinding.ActivityFeedbackBinding;
import com.cofbro.qian.feedback.feed.FeedbackActivity;
import com.cofbro.qian.feedback.view.ImagePickerPreview;
import com.facebook.imageutils.JfifUtil;
import defpackage.af2;
import defpackage.dc0;
import defpackage.e60;
import defpackage.ee0;
import defpackage.eg;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fx;
import defpackage.ik2;
import defpackage.ke0;
import defpackage.n72;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.rt0;
import defpackage.su0;
import defpackage.ut0;
import defpackage.wq2;
import defpackage.xq2;
import defpackage.yq2;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class FeedbackActivity extends BaseActivity<FeedbackViewModel, ActivityFeedbackBinding> {
    public String a = n72.a("jC5ZnYDkw8AM\n", "a4PneAhUobU=\n");
    public String b = n72.a("xiPNRJhH\n", "I5xIoxb3L68=\n");

    public static final class a implements AdapterView.OnItemSelectedListener {
        public final /* synthetic */ String[] b;

        public a(String[] strArr) {
            this.b = strArr;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i, long j) {
            FeedbackActivity feedbackActivity = FeedbackActivity.this;
            String str = this.b[i];
            rt0.e(str, n72.a("e+99eSOeX7U=\n", "HIoJUQ2wcZw=\n"));
            feedbackActivity.Z(str);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    public static final class b implements AdapterView.OnItemSelectedListener {
        public final /* synthetic */ String[] b;

        public b(String[] strArr) {
            this.b = strArr;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i, long j) {
            FeedbackActivity feedbackActivity = FeedbackActivity.this;
            String str = this.b[i];
            rt0.e(str, n72.a("7NXzg+HBXCk=\n", "i7CHq8/vcgA=\n"));
            feedbackActivity.Y(str);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    public static final class c extends fa2 implements Function2 {
        public int a;

        public c(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return FeedbackActivity.this.new c(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((c) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("+TBEkMBkC9W9I02PlX0B0rozTZqPYgHVvThGio97AdK6JkGIiDAHmug+XYiJfgE=\n", "mlEo/OAQZPU=\n"));
            }
            oy1.b(obj);
            FeedbackActivity.this.a0(true);
            return pi2.a;
        }
    }

    public static final class d extends fa2 implements Function2 {
        public int a;

        public d(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return FeedbackActivity.this.new d(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((d) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("NUH9igiRDIxxUvSVXYgGi3ZC9IBHlwaMcUn/kEeOBot2V/iSQMUAwyRP5JJBiwY=\n", "ViCR5ijlY6w=\n"));
            }
            oy1.b(obj);
            FeedbackActivity.this.a0(false);
            return pi2.a;
        }
    }

    public static final class e implements xq2 {
        public e() {
        }

        @Override // defpackage.xq2
        public void a(int i) {
        }

        @Override // defpackage.xq2
        public void b(int i) {
        }

        @Override // defpackage.xq2
        public void c(int i) {
        }

        @Override // defpackage.xq2
        public void onProgress(int i) {
        }

        @Override // defpackage.xq2
        public void onStart() {
        }

        @Override // defpackage.xq2
        public void onSuccess() {
            StringBuilder sb = new StringBuilder();
            sb.append(n72.a("qqFFlILodR/0ykTS2+8dQse/K8++pDYvq5dEl4LhsIVuDg==\n", "Ty/Ocz5BkaQ=\n"));
            Stack<wq2> value = FeedbackActivity.M(FeedbackActivity.this).getCompressQueue().getValue();
            sb.append(value != null ? Integer.valueOf(value.size()) : null);
            af2.g(sb.toString());
        }
    }

    public static final /* synthetic */ FeedbackViewModel M(FeedbackActivity feedbackActivity) {
        return feedbackActivity.getViewModel();
    }

    public static final void S(FeedbackActivity feedbackActivity, View view) {
        rt0.f(feedbackActivity, n72.a("r2iLL8dz\n", "2wDiXOND2Uw=\n"));
        feedbackActivity.finish();
    }

    public static final void T(FeedbackActivity feedbackActivity, View view) {
        rt0.f(feedbackActivity, n72.a("P20jSzLC\n", "SwVKOBbyQEA=\n"));
        String strO = feedbackActivity.O();
        af2.g(strO);
        if (rt0.a(strO, n72.a("/R1B0yGbr3KXWEG+WbXLG6sz\n", "GrHnNrETSv0=\n"))) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(feedbackActivity), null, null, feedbackActivity.new c(null), 3, null);
        }
    }

    public static final void U(FeedbackActivity feedbackActivity, View view) {
        rt0.f(feedbackActivity, n72.a("rmgXGVd8\n", "2gB+anNMWDc=\n"));
        String strO = feedbackActivity.O();
        af2.g(strO);
        if (rt0.a(strO, n72.a("fxUE9EOiqgEVUASZO4zOaCk7\n", "mLmiEdMqT44=\n"))) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(feedbackActivity), null, null, feedbackActivity.new d(null), 3, null);
        }
    }

    private final void V() {
        ConstraintLayout constraintLayout;
        ActivityFeedbackBinding binding = getBinding();
        if (binding == null || (constraintLayout = binding.feedToolBar) == null) {
            return;
        }
        int iA = ik2.a(this) + e60.a(this, 50);
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        layoutParams.height = iA;
        constraintLayout.setLayoutParams(layoutParams);
    }

    public static final void W(FeedbackActivity feedbackActivity) {
        rt0.f(feedbackActivity, n72.a("bp1fJc7J\n", "GvU2Vur5W18=\n"));
        feedbackActivity.getViewModel().clearAllFiles();
        feedbackActivity.P();
    }

    public final String O() {
        EditText editText;
        Editable text;
        ImagePickerPreview imagePickerPreview;
        ArrayList<String> localCompressArray;
        EditText editText2;
        Editable text2;
        TextView textView;
        CharSequence text3;
        ActivityFeedbackBinding binding = getBinding();
        if (binding != null && (textView = binding.tvType) != null && (text3 = textView.getText()) != null && text3.length() == 0) {
            return n72.a("A1hmXhbteFBpDXozQc0mOnpv\n", "5OTcu6Z8nd8=\n");
        }
        if (rt0.a(this.a, n72.a("Ib2KQs8A\n", "xAIPq0+JziU=\n"))) {
            return n72.a("t+shXzYsAJXYvwsQQwd48t/e\n", "UVmAuaql6RU=\n");
        }
        ActivityFeedbackBinding binding2 = getBinding();
        String string = null;
        Integer numValueOf = (binding2 == null || (editText2 = binding2.content) == null || (text2 = editText2.getText()) == null) ? null : Integer.valueOf(text2.length());
        rt0.c(numValueOf);
        if (numValueOf.intValue() < 10) {
            return n72.a("Lyjnb+f8clZeQf03vfwGH3MpWbc=\n", "yadoh1hMl/s=\n");
        }
        if (rt0.a(this.b, n72.a("YG77bi+x\n", "hdF+h684hbA=\n"))) {
            return n72.a("wUxZ6hENdPuuGHOlZBMzkoVmH702YQPw\n", "J/74DI2EnXs=\n");
        }
        ActivityFeedbackBinding binding3 = getBinding();
        if (binding3 != null && (imagePickerPreview = binding3.imagePickPreview) != null && (localCompressArray = imagePickerPreview.getLocalCompressArray()) != null && localCompressArray.isEmpty()) {
            return n72.a("ghXci8fEC03tQfbEvtZcKu0g\n", "ZKd9bVtN4s0=\n");
        }
        FeedbackViewModel viewModel = getViewModel();
        ActivityFeedbackBinding binding4 = getBinding();
        if (binding4 != null && (editText = binding4.emilorphone) != null && (text = editText.getText()) != null) {
            string = text.toString();
        }
        return viewModel.isValidPhoneOrEmail(string) ? n72.a("tHb8QvOpO2LeM/wvi4dfC+JY\n", "U9pap2Mh3u0=\n") : n72.a("a+P2ApiiFiU6jPVy7Jh2Qw/Emkq18E05aO/YDZCBGwUi\n", "jWp95AQY86o=\n");
    }

    public final void P() {
        ImagePickerPreview imagePickerPreview;
        ActivityFeedbackBinding binding = getBinding();
        if (binding == null || (imagePickerPreview = binding.imagePickPreview) == null) {
            return;
        }
        imagePickerPreview.getLocalCompressArray().clear();
        imagePickerPreview.g();
    }

    public final su0 Q() {
        EditText editText;
        Editable text;
        EditText editText2;
        Editable text2;
        TextView textView;
        CharSequence text3;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dc0(n72.a("qNkNtIj1NH77vxfpFA==\n", "TVaAXS590uk=\n"), ee0.a.d(System.currentTimeMillis())));
        String strA = n72.a("C6Vjb1+4jbVVz3ANww==\n", "7iruhvkwagQ=\n");
        ActivityFeedbackBinding binding = getBinding();
        String string = null;
        arrayList.add(new dc0(strA, (binding == null || (textView = binding.tvType) == null || (text3 = textView.getText()) == null) ? null : text3.toString()));
        arrayList.add(new dc0(n72.a("bVwQiaiprJAqNTv3xLH+4hpXow==\n", "hNyZbyMARQc=\n"), this.b));
        String strA2 = n72.a("TwtvnnAaxoY/amT9BSKO6Qcz3g==\n", "qYLkeOygIA4=\n");
        ActivityFeedbackBinding binding2 = getBinding();
        arrayList.add(new dc0(strA2, (binding2 == null || (editText2 = binding2.emilorphone) == null || (text2 = editText2.getText()) == null) ? null : text2.toString()));
        String strA3 = n72.a("hr8V7cEtc5rgwAS0WQ==\n", "byi7BGO1lRU=\n");
        ActivityFeedbackBinding binding3 = getBinding();
        if (binding3 != null && (editText = binding3.content) != null && (text = editText.getText()) != null) {
            string = text.toString();
        }
        arrayList.add(new dc0(strA3, string));
        return X(arrayList);
    }

    public final void R() throws Resources.NotFoundException {
        TextView textView;
        TextView textView2;
        ImageView imageView;
        Spinner spinner;
        Spinner spinner2;
        String[] stringArray = getResources().getStringArray(R.array.tv_type);
        rt0.e(stringArray, n72.a("PHSMVhCZWWI8UIp3BZIYInU/0Q==\n", "WxH4BWTrMAw=\n"));
        ArrayAdapter arrayAdapter = new ArrayAdapter(this, android.R.layout.simple_spinner_item, stringArray);
        arrayAdapter.setDropDownViewResource(R.layout.shape_item_drop_down);
        ActivityFeedbackBinding binding = getBinding();
        if (binding != null && (spinner2 = binding.subTvType) != null) {
            spinner2.setAdapter((SpinnerAdapter) arrayAdapter);
            spinner2.setOnItemSelectedListener(new a(stringArray));
        }
        String[] stringArray2 = getResources().getStringArray(R.array.pr_fr_type);
        rt0.e(stringArray2, n72.a("NsTOzXhH47c24MjsbUyi93+Pkw==\n", "UaG6ngw1itk=\n"));
        ArrayAdapter arrayAdapter2 = new ArrayAdapter(this, android.R.layout.simple_spinner_item, stringArray2);
        arrayAdapter2.setDropDownViewResource(R.layout.shape_item_drop_down);
        ActivityFeedbackBinding binding2 = getBinding();
        if (binding2 != null && (spinner = binding2.problemFrequncyTvType) != null) {
            spinner.setAdapter((SpinnerAdapter) arrayAdapter2);
            spinner.setOnItemSelectedListener(new b(stringArray2));
        }
        ActivityFeedbackBinding binding3 = getBinding();
        if (binding3 != null && (imageView = binding3.ivBack) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: fc0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FeedbackActivity.S(this.a, view);
                }
            });
        }
        ActivityFeedbackBinding binding4 = getBinding();
        if (binding4 != null && (textView2 = binding4.tvFeedSendLogAndSubmit) != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: gc0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FeedbackActivity.T(this.a, view);
                }
            });
        }
        ActivityFeedbackBinding binding5 = getBinding();
        if (binding5 == null || (textView = binding5.tvCommonSubmit) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: hc0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedbackActivity.U(this.a, view);
            }
        });
    }

    public final su0 X(ArrayList arrayList) {
        rt0.f(arrayList, n72.a("Yj4z/CU=\n", "A0xBnVzn/FQ=\n"));
        su0 su0Var = new su0();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            dc0 dc0Var = (dc0) it.next();
            su0Var.put(dc0Var.a(), dc0Var.b());
        }
        return su0Var;
    }

    public final void Y(String str) {
        rt0.f(str, n72.a("tGT9KPVlug==\n", "iBeYXNhahDI=\n"));
        this.a = str;
    }

    public final void Z(String str) {
        rt0.f(str, n72.a("NpQAy442jw==\n", "Cudlv6MJsR0=\n"));
        this.b = str;
    }

    public final void a0(boolean z) {
        ImagePickerPreview imagePickerPreview;
        File file = new File(getViewModel().getZipCompressFilePath());
        if (file.exists()) {
            ke0.e(file);
            file.mkdirs();
        } else {
            file.mkdirs();
        }
        su0 su0VarQ = Q();
        Stack<wq2> stack = new Stack<>();
        String strA = n72.a("c0nA6D+Mo/VxSsE=\n", "MCatmE3p0IY=\n");
        String zipCompressFilePath = getViewModel().getZipCompressFilePath();
        String str = getViewModel().getExternalCache() + n72.a("eHZfSbyWnuk8PkBFqA==\n", "VxA6LNj0/4o=\n");
        yq2 yq2Var = yq2.a;
        wq2 wq2Var = new wq2(4, strA, zipCompressFilePath, str, 0, yq2Var, null, null, JfifUtil.MARKER_SOFn, null);
        wq2 wq2Var2 = new wq2(3, n72.a("2EvwKw6kNobXS/o=\n", "mySdW3zBRfU=\n"), getViewModel().getLogFilePath(), getViewModel().getZipCompressFilePath() + n72.a("vI38d+uS/7k=\n", "k+GTEMXolsk=\n"), 0, yq2Var, null, null, JfifUtil.MARKER_SOFn, null);
        String strA2 = n72.a("oewFKg1dhQir7gk9Gg==\n", "4oNoWn849ns=\n");
        String str2 = getViewModel().getZipCompressFilePath() + n72.a("YlGGINk1eqI3UZs=\n", "TTjrQb5QCYw=\n");
        yq2 yq2Var2 = yq2.b;
        ActivityFeedbackBinding binding = getBinding();
        wq2 wq2Var3 = new wq2(2, strA2, "", str2, 0, yq2Var2, (binding == null || (imagePickerPreview = binding.imagePickPreview) == null) ? null : imagePickerPreview.getLocalCompressArray(), null, 128, null);
        wq2 wq2Var4 = new wq2(1, n72.a("iZywsXK+CNuPlw==\n", "6vPd3B3QTr4=\n"), "", getViewModel().getZipCompressFilePath() + n72.a("1to+Lo6YZheW0g==\n", "+bxbS+q2DGQ=\n"), 0, yq2.d, null, su0VarQ);
        stack.add(wq2Var);
        if (z) {
            stack.add(wq2Var2);
        }
        stack.add(wq2Var3);
        stack.add(wq2Var4);
        getViewModel().getCompressQueue().setValue(stack);
        getViewModel().initCompressObserver(this, new e());
    }

    @Override // com.cofbro.hymvvmutils.base.BaseActivity
    public void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        getViewModel().getExternalFilesName(this);
        P();
        V();
        getViewModel().clearAllFiles();
        R();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        new Handler().postDelayed(new Runnable() { // from class: ec0
            @Override // java.lang.Runnable
            public final void run() {
                FeedbackActivity.W(this.a);
            }
        }, 100L);
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        File file = new File(ee0.a.f(this) + n72.a("XdR4B4x2YMEZnGcLmA==\n", "crIdYugUAaI=\n"));
        if (file.exists()) {
            ke0.e(file);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        File file = new File(ee0.a.f(this) + n72.a("XmQzUPSc64EaLCxc4A==\n", "cQJWNZD+iuI=\n"));
        if (file.exists()) {
            ke0.e(file);
        }
        super.onStop();
    }
}

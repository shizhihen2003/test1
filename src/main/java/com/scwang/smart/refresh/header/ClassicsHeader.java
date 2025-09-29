package com.scwang.smart.refresh.header;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.header.classics.R$id;
import com.scwang.smart.refresh.header.classics.R$layout;
import com.scwang.smart.refresh.header.classics.R$string;
import com.scwang.smart.refresh.header.classics.R$styleable;
import defpackage.bw1;
import defpackage.dw1;
import defpackage.e9;
import defpackage.ew1;
import defpackage.h52;
import defpackage.mq1;
import defpackage.z52;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes2.dex */
public class ClassicsHeader extends ClassicsAbstract<ClassicsHeader> implements bw1 {
    public static final int L = R$id.srl_classics_update;
    public static String M = null;
    public static String N = null;
    public static String O = null;
    public static String P = null;
    public static String Q = null;
    public static String R = null;
    public static String S = null;
    public static String T = null;
    public SharedPreferences A;
    public DateFormat B;
    public boolean C;
    public String D;
    public String E;
    public String F;
    public String G;
    public String H;
    public String I;
    public String J;
    public String K;
    public String x;
    public Date y;
    public TextView z;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ew1.values().length];
            a = iArr;
            try {
                iArr[ew1.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ew1.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ew1.Refreshing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ew1.RefreshReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ew1.ReleaseToRefresh.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ew1.ReleaseToTwoLevel.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ew1.Loading.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public ClassicsHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.xv1
    public int e(dw1 dw1Var, boolean z) {
        if (z) {
            this.d.setText(this.H);
            if (this.y != null) {
                n(new Date());
            }
        } else {
            this.d.setText(this.I);
        }
        return super.e(dw1Var, z);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.th1
    public void i(dw1 dw1Var, ew1 ew1Var, ew1 ew1Var2) {
        ImageView imageView = this.e;
        TextView textView = this.z;
        switch (a.a[ew1Var2.ordinal()]) {
            case 1:
                textView.setVisibility(this.C ? 0 : 8);
                break;
            case 2:
                break;
            case 3:
            case 4:
                this.d.setText(this.E);
                imageView.setVisibility(8);
                return;
            case 5:
                this.d.setText(this.G);
                imageView.animate().rotation(180.0f);
                return;
            case 6:
                this.d.setText(this.K);
                imageView.animate().rotation(0.0f);
                return;
            case 7:
                imageView.setVisibility(8);
                textView.setVisibility(this.C ? 4 : 8);
                this.d.setText(this.F);
                return;
            default:
                return;
        }
        this.d.setText(this.D);
        imageView.setVisibility(0);
        imageView.animate().rotation(0.0f);
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public ClassicsHeader k(int i) {
        this.z.setTextColor((16777215 & i) | (-872415232));
        return (ClassicsHeader) super.k(i);
    }

    public ClassicsHeader n(Date date) {
        this.y = date;
        this.z.setText(this.B.format(date));
        if (this.A != null && !isInEditMode()) {
            this.A.edit().putLong(this.x, date.getTime()).apply();
        }
        return this;
    }

    public ClassicsHeader(Context context, AttributeSet attributeSet) {
        FragmentManager supportFragmentManager;
        super(context, attributeSet, 0);
        this.x = "LAST_UPDATE_TIME";
        this.C = true;
        View.inflate(context, R$layout.srl_classics_header, this);
        ImageView imageView = (ImageView) findViewById(R$id.srl_classics_arrow);
        this.e = imageView;
        TextView textView = (TextView) findViewById(R$id.srl_classics_update);
        this.z = textView;
        ImageView imageView2 = (ImageView) findViewById(R$id.srl_classics_progress);
        this.f = imageView2;
        this.d = (TextView) findViewById(R$id.srl_classics_title);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ClassicsHeader);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        new LinearLayout.LayoutParams(-2, -2).topMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsHeader_srlTextTimeMarginTop, h52.c(0.0f));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsHeader_srlDrawableMarginRight, h52.c(20.0f));
        layoutParams2.rightMargin = dimensionPixelSize;
        layoutParams.rightMargin = dimensionPixelSize;
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableSize, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableSize, layoutParams.height);
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableSize, layoutParams2.height);
        this.q = typedArrayObtainStyledAttributes.getInt(R$styleable.ClassicsHeader_srlFinishDuration, this.q);
        this.C = typedArrayObtainStyledAttributes.getBoolean(R$styleable.ClassicsHeader_srlEnableLastTime, this.C);
        this.b = z52.i[typedArrayObtainStyledAttributes.getInt(R$styleable.ClassicsHeader_srlClassicsSpinnerStyle, this.b.a)];
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlDrawableArrow)) {
            this.e.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(R$styleable.ClassicsHeader_srlDrawableArrow));
        } else if (this.e.getDrawable() == null) {
            e9 e9Var = new e9();
            this.i = e9Var;
            e9Var.a(-10066330);
            this.e.setImageDrawable(this.i);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlDrawableProgress)) {
            this.f.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(R$styleable.ClassicsHeader_srlDrawableProgress));
        } else if (this.f.getDrawable() == null) {
            mq1 mq1Var = new mq1();
            this.j = mq1Var;
            mq1Var.a(-10066330);
            this.f.setImageDrawable(this.j);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextSizeTitle)) {
            this.d.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsHeader_srlTextSizeTitle, h52.c(16.0f)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextSizeTime)) {
            this.z.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsHeader_srlTextSizeTime, h52.c(12.0f)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlPrimaryColor)) {
            super.l(typedArrayObtainStyledAttributes.getColor(R$styleable.ClassicsHeader_srlPrimaryColor, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlAccentColor)) {
            k(typedArrayObtainStyledAttributes.getColor(R$styleable.ClassicsHeader_srlAccentColor, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextPulling)) {
            this.D = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextPulling);
        } else {
            String str = M;
            if (str != null) {
                this.D = str;
            } else {
                this.D = context.getString(R$string.srl_header_pulling);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextLoading)) {
            this.F = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextLoading);
        } else {
            String str2 = O;
            if (str2 != null) {
                this.F = str2;
            } else {
                this.F = context.getString(R$string.srl_header_loading);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextRelease)) {
            this.G = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextRelease);
        } else {
            String str3 = P;
            if (str3 != null) {
                this.G = str3;
            } else {
                this.G = context.getString(R$string.srl_header_release);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextFinish)) {
            this.H = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextFinish);
        } else {
            String str4 = Q;
            if (str4 != null) {
                this.H = str4;
            } else {
                this.H = context.getString(R$string.srl_header_finish);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextFailed)) {
            this.I = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextFailed);
        } else {
            String str5 = R;
            if (str5 != null) {
                this.I = str5;
            } else {
                this.I = context.getString(R$string.srl_header_failed);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextSecondary)) {
            this.K = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextSecondary);
        } else {
            String str6 = T;
            if (str6 != null) {
                this.K = str6;
            } else {
                this.K = context.getString(R$string.srl_header_secondary);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextRefreshing)) {
            this.E = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextRefreshing);
        } else {
            String str7 = N;
            if (str7 != null) {
                this.E = str7;
            } else {
                this.E = context.getString(R$string.srl_header_refreshing);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextUpdate)) {
            this.J = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextUpdate);
        } else {
            String str8 = S;
            if (str8 != null) {
                this.J = str8;
            } else {
                this.J = context.getString(R$string.srl_header_update);
            }
        }
        this.B = new SimpleDateFormat(this.J, Locale.getDefault());
        typedArrayObtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        textView.setVisibility(this.C ? 0 : 8);
        this.d.setText(isInEditMode() ? this.E : this.D);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
        try {
            if ((context instanceof FragmentActivity) && (supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager()) != null && supportFragmentManager.u0().size() > 0) {
                n(new Date());
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.x += context.getClass().getName();
        this.A = context.getSharedPreferences("ClassicsHeader", 0);
        n(new Date(this.A.getLong(this.x, System.currentTimeMillis())));
    }
}

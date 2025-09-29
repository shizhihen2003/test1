package com.scwang.smart.refresh.footer;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.footer.classics.R$id;
import com.scwang.smart.refresh.footer.classics.R$layout;
import com.scwang.smart.refresh.footer.classics.R$string;
import com.scwang.smart.refresh.footer.classics.R$styleable;
import defpackage.aw1;
import defpackage.dw1;
import defpackage.e9;
import defpackage.ew1;
import defpackage.h52;
import defpackage.mq1;
import defpackage.z52;

/* loaded from: classes2.dex */
public class ClassicsFooter extends ClassicsAbstract<ClassicsFooter> implements aw1 {
    public static String F;
    public static String G;
    public static String H;
    public static String I;
    public static String J;
    public static String K;
    public static String L;
    public String A;
    public String B;
    public String C;
    public String D;
    public boolean E;
    public String x;
    public String y;
    public String z;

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
                a[ew1.PullUpToLoad.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ew1.Loading.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ew1.LoadReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ew1.ReleaseToLoad.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ew1.Refreshing.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public ClassicsFooter(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.aw1
    public boolean a(boolean z) {
        if (this.E == z) {
            return true;
        }
        this.E = z;
        ImageView imageView = this.e;
        if (z) {
            this.d.setText(this.D);
            imageView.setVisibility(8);
            return true;
        }
        this.d.setText(this.x);
        imageView.setVisibility(0);
        return true;
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.xv1
    public int e(dw1 dw1Var, boolean z) {
        super.e(dw1Var, z);
        if (this.E) {
            return 0;
        }
        this.d.setText(z ? this.B : this.C);
        return this.q;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.th1
    public void i(dw1 dw1Var, ew1 ew1Var, ew1 ew1Var2) {
        ImageView imageView = this.e;
        if (this.E) {
            return;
        }
        switch (a.a[ew1Var2.ordinal()]) {
            case 1:
                imageView.setVisibility(0);
                break;
            case 2:
                break;
            case 3:
            case 4:
                imageView.setVisibility(8);
                this.d.setText(this.z);
                return;
            case 5:
                this.d.setText(this.y);
                imageView.animate().rotation(0.0f);
                return;
            case 6:
                this.d.setText(this.A);
                imageView.setVisibility(8);
                return;
            default:
                return;
        }
        this.d.setText(this.x);
        imageView.animate().rotation(180.0f);
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.xv1
    @Deprecated
    public void setPrimaryColors(int... iArr) {
        if (this.b == z52.f) {
            super.setPrimaryColors(iArr);
        }
    }

    public ClassicsFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.E = false;
        View.inflate(context, R$layout.srl_classics_footer, this);
        ImageView imageView = (ImageView) findViewById(R$id.srl_classics_arrow);
        this.e = imageView;
        ImageView imageView2 = (ImageView) findViewById(R$id.srl_classics_progress);
        this.f = imageView2;
        this.d = (TextView) findViewById(R$id.srl_classics_title);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ClassicsFooter);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsFooter_srlDrawableMarginRight, h52.c(20.0f));
        layoutParams2.rightMargin = dimensionPixelSize;
        layoutParams.rightMargin = dimensionPixelSize;
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableSize, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableSize, layoutParams.height);
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableSize, layoutParams2.height);
        this.q = typedArrayObtainStyledAttributes.getInt(R$styleable.ClassicsFooter_srlFinishDuration, this.q);
        this.b = z52.i[typedArrayObtainStyledAttributes.getInt(R$styleable.ClassicsFooter_srlClassicsSpinnerStyle, this.b.a)];
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlDrawableArrow)) {
            this.e.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(R$styleable.ClassicsFooter_srlDrawableArrow));
        } else if (this.e.getDrawable() == null) {
            e9 e9Var = new e9();
            this.i = e9Var;
            e9Var.a(-10066330);
            this.e.setImageDrawable(this.i);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlDrawableProgress)) {
            this.f.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(R$styleable.ClassicsFooter_srlDrawableProgress));
        } else if (this.f.getDrawable() == null) {
            mq1 mq1Var = new mq1();
            this.j = mq1Var;
            mq1Var.a(-10066330);
            this.f.setImageDrawable(this.j);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextSizeTitle)) {
            this.d.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsFooter_srlTextSizeTitle, h52.c(16.0f)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlPrimaryColor)) {
            super.l(typedArrayObtainStyledAttributes.getColor(R$styleable.ClassicsFooter_srlPrimaryColor, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlAccentColor)) {
            super.k(typedArrayObtainStyledAttributes.getColor(R$styleable.ClassicsFooter_srlAccentColor, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextPulling)) {
            this.x = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextPulling);
        } else {
            String str = F;
            if (str != null) {
                this.x = str;
            } else {
                this.x = context.getString(R$string.srl_footer_pulling);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextRelease)) {
            this.y = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextRelease);
        } else {
            String str2 = G;
            if (str2 != null) {
                this.y = str2;
            } else {
                this.y = context.getString(R$string.srl_footer_release);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextLoading)) {
            this.z = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextLoading);
        } else {
            String str3 = H;
            if (str3 != null) {
                this.z = str3;
            } else {
                this.z = context.getString(R$string.srl_footer_loading);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextRefreshing)) {
            this.A = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextRefreshing);
        } else {
            String str4 = I;
            if (str4 != null) {
                this.A = str4;
            } else {
                this.A = context.getString(R$string.srl_footer_refreshing);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextFinish)) {
            this.B = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextFinish);
        } else {
            String str5 = J;
            if (str5 != null) {
                this.B = str5;
            } else {
                this.B = context.getString(R$string.srl_footer_finish);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextFailed)) {
            this.C = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextFailed);
        } else {
            String str6 = K;
            if (str6 != null) {
                this.C = str6;
            } else {
                this.C = context.getString(R$string.srl_footer_failed);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextNothing)) {
            this.D = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextNothing);
        } else {
            String str7 = L;
            if (str7 != null) {
                this.D = str7;
            } else {
                this.D = context.getString(R$string.srl_footer_nothing);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        this.d.setText(isInEditMode() ? this.z : this.x);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
    }
}

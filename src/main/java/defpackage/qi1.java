package defpackage;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.TextView;
import com.cofbro.hymvvmutils.base.UtilsKt;
import com.cofbro.qian.R;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class qi1 extends AlertDialog {
    public boolean a;
    public long b;
    public TextView c;
    public ChipGroup d;
    public Chip e;
    public Chip f;
    public Chip g;
    public Chip i;
    public CheckBox j;
    public Function2 m;
    public Function1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi1(Context context) {
        super(context);
        rt0.f(context, n72.a("vB04S5XQsA==\n", "33JWP/CoxAk=\n"));
        this.b = 4400L;
    }

    public static final void e(qi1 qi1Var, ChipGroup chipGroup, List list) {
        rt0.f(qi1Var, n72.a("C9ySaFMh\n", "f7T7G3cRBg4=\n"));
        rt0.f(chipGroup, n72.a("Ty2DaKg=\n", "KF/sHdjM0qM=\n"));
        rt0.f(list, n72.a("2UvAaWB6PlveUA==\n", "uiOlCgsfWhI=\n"));
        Integer num = (Integer) vt.D(list, 0);
        if (num != null) {
            num.intValue();
            Chip chip = (Chip) qi1Var.findViewById(num.intValue());
            int iIntValue = num.intValue();
            Chip chip2 = qi1Var.e;
            if (chip2 == null || iIntValue != chip2.getId()) {
                Chip chip3 = qi1Var.f;
                if (chip3 == null || iIntValue != chip3.getId()) {
                    Chip chip4 = qi1Var.g;
                    if (chip4 == null || iIntValue != chip4.getId()) {
                        Chip chip5 = qi1Var.g;
                        if (chip5 != null && iIntValue == chip5.getId()) {
                            Function2 function2 = qi1Var.m;
                            if (function2 != null) {
                                rt0.c(chip);
                                function2.invoke(chip, 14400L);
                            }
                            qi1Var.b = 14400L;
                        }
                    } else {
                        Function2 function22 = qi1Var.m;
                        if (function22 != null) {
                            rt0.c(chip);
                            function22.invoke(chip, 9400L);
                        }
                        qi1Var.b = 9400L;
                    }
                } else {
                    Function2 function23 = qi1Var.m;
                    if (function23 != null) {
                        rt0.c(chip);
                        function23.invoke(chip, 4400L);
                    }
                    qi1Var.b = 4400L;
                }
            } else {
                Function2 function24 = qi1Var.m;
                if (function24 != null) {
                    rt0.c(chip);
                    function24.invoke(chip, 0L);
                }
                qi1Var.b = 0L;
            }
            qi1Var.a = true;
        }
    }

    public static final void f(qi1 qi1Var, View view) {
        rt0.f(qi1Var, n72.a("2vd8knEY\n", "rp8V4VUovbQ=\n"));
        Function1 function1 = qi1Var.n;
        if (function1 != null) {
            rt0.c(view);
            function1.invoke(view);
        }
    }

    public final void c() {
        Context context = getContext();
        rt0.e(context, n72.a("VEW9o3frgyZLVOHONqve\n", "MyDJ4BiF90M=\n"));
        String bySp = UtilsKt.getBySp(context, n72.a("OaaXwelimiM/tozm91GVJCG8kA==\n", "SNP+ooIj9FA=\n"));
        long j = (bySp == null || bySp.length() == 0) ? 4400L : Long.parseLong(bySp);
        if (j == 0) {
            Chip chip = this.e;
            if (chip == null) {
                return;
            }
            chip.setChecked(true);
            return;
        }
        if (j == 4400) {
            Chip chip2 = this.f;
            if (chip2 == null) {
                return;
            }
            chip2.setChecked(true);
            return;
        }
        if (j == 9400) {
            Chip chip3 = this.g;
            if (chip3 == null) {
                return;
            }
            chip3.setChecked(true);
            return;
        }
        if (j == 14400) {
            Chip chip4 = this.i;
            if (chip4 == null) {
                return;
            }
            chip4.setChecked(true);
            return;
        }
        Chip chip5 = this.e;
        if (chip5 == null) {
            return;
        }
        chip5.setChecked(true);
    }

    public final void d() {
        ChipGroup chipGroup = this.d;
        if (chipGroup != null) {
            chipGroup.setOnCheckedStateChangeListener(new ChipGroup.OnCheckedStateChangeListener() { // from class: oi1
                @Override // com.google.android.material.chip.ChipGroup.OnCheckedStateChangeListener
                public final void onCheckedChanged(ChipGroup chipGroup2, List list) {
                    qi1.e(this.a, chipGroup2, list);
                }
            });
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: pi1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    qi1.f(this.a, view);
                }
            });
        }
    }

    public final void g() {
        this.j = (CheckBox) findViewById(R.id.options_box_checker);
        this.c = (TextView) findViewById(R.id.options_box_submit);
        this.d = (ChipGroup) findViewById(R.id.chip_group);
        this.e = (Chip) findViewById(R.id.one);
        this.f = (Chip) findViewById(R.id.two);
        this.g = (Chip) findViewById(R.id.three);
        this.i = (Chip) findViewById(R.id.four);
        c();
    }

    public final void h() {
        j();
        i();
    }

    public final void i() {
        if (this.a) {
            Context context = getContext();
            rt0.e(context, n72.a("ziMQrNIeiwXRMkzBk17W\n", "qUZk771w/2A=\n"));
            UtilsKt.saveUsedSp(context, n72.a("9wgC4nz3XB/xGBnFYsRTGO8SBQ==\n", "hn1rgRe2Mmw=\n"), String.valueOf(this.b));
        }
    }

    public final void j() {
        CheckBox checkBox = this.j;
        if (checkBox == null || !checkBox.isChecked()) {
            Context context = getContext();
            rt0.e(context, n72.a("QH6ImeqRemdfb9T0q9En\n", "Jxv82oX/DgI=\n"));
            UtilsKt.saveUsedSp(context, n72.a("fymHO545BgVkL48Vgi4gFX8=\n", "DUzkVOxdV3A=\n"), n72.a("Tw==\n", "f2hN4RT3auQ=\n"));
        } else {
            Context context2 = getContext();
            rt0.e(context2, n72.a("6yeJAV6E/L70NtVsH8Sh\n", "jEL9QjHqiNs=\n"));
            UtilsKt.saveUsedSp(context2, n72.a("o9skdAiAORm43SxaFJcfCaM=\n", "0b5HG3rkaGw=\n"), n72.a("mQ==\n", "qHVgxBP1P3s=\n"));
        }
    }

    public final void k(Function2 function2) {
        rt0.f(function2, n72.a("Gc40x5O7+io=\n", "dadHs/bVn1g=\n"));
        this.m = function2;
    }

    public final void l(Function1 function1) {
        rt0.f(function1, n72.a("EgDop9kji64=\n", "fmmb07xN7tw=\n"));
        this.n = function1;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_options_box_setting);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        if (attributes != null) {
            attributes.width = getContext().getResources().getDisplayMetrics().widthPixels - 100;
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setAttributes(attributes);
        }
        g();
        d();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }
}

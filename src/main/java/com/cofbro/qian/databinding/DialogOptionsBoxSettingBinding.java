package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.HorizontalScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class DialogOptionsBoxSettingBinding implements ql2 {
    public final ChipGroup chipGroup;
    public final Chip four;
    public final HorizontalScrollView horizontalScrollView;
    public final Chip one;
    public final CheckBox optionsBoxChecker;
    public final TextView optionsBoxSubmit;
    private final ConstraintLayout rootView;
    public final TextView textView29;
    public final TextView textView30;
    public final Chip three;
    public final Chip two;

    private DialogOptionsBoxSettingBinding(ConstraintLayout constraintLayout, ChipGroup chipGroup, Chip chip, HorizontalScrollView horizontalScrollView, Chip chip2, CheckBox checkBox, TextView textView, TextView textView2, TextView textView3, Chip chip3, Chip chip4) {
        this.rootView = constraintLayout;
        this.chipGroup = chipGroup;
        this.four = chip;
        this.horizontalScrollView = horizontalScrollView;
        this.one = chip2;
        this.optionsBoxChecker = checkBox;
        this.optionsBoxSubmit = textView;
        this.textView29 = textView2;
        this.textView30 = textView3;
        this.three = chip3;
        this.two = chip4;
    }

    public static DialogOptionsBoxSettingBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.chip_group;
        ChipGroup chipGroup = (ChipGroup) rl2.a(view, i);
        if (chipGroup != null) {
            i = R.id.four;
            Chip chip = (Chip) rl2.a(view, i);
            if (chip != null) {
                i = R.id.horizontalScrollView;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) rl2.a(view, i);
                if (horizontalScrollView != null) {
                    i = R.id.one;
                    Chip chip2 = (Chip) rl2.a(view, i);
                    if (chip2 != null) {
                        i = R.id.options_box_checker;
                        CheckBox checkBox = (CheckBox) rl2.a(view, i);
                        if (checkBox != null) {
                            i = R.id.options_box_submit;
                            TextView textView = (TextView) rl2.a(view, i);
                            if (textView != null) {
                                i = R.id.textView29;
                                TextView textView2 = (TextView) rl2.a(view, i);
                                if (textView2 != null) {
                                    i = R.id.textView30;
                                    TextView textView3 = (TextView) rl2.a(view, i);
                                    if (textView3 != null) {
                                        i = R.id.three;
                                        Chip chip3 = (Chip) rl2.a(view, i);
                                        if (chip3 != null) {
                                            i = R.id.two;
                                            Chip chip4 = (Chip) rl2.a(view, i);
                                            if (chip4 != null) {
                                                return new DialogOptionsBoxSettingBinding((ConstraintLayout) view, chipGroup, chip, horizontalScrollView, chip2, checkBox, textView, textView2, textView3, chip3, chip4);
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
        throw new NullPointerException(n72.a("o/LIy41J+qec/srNjVX4487t0t2TB+rumvOb8aAdvQ==\n", "7pu7uOQnnYc=\n").concat(view.getResources().getResourceName(i)));
    }

    public static DialogOptionsBoxSettingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static DialogOptionsBoxSettingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_options_box_setting, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}

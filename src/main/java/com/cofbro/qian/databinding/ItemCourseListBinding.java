package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class ItemCourseListBinding implements ql2 {
    public final ImageView ivClassAvtar;
    private final ConstraintLayout rootView;
    public final TextView textView;
    public final TextView textView6;
    public final TextView textView7;
    public final TextView tvClassId;
    public final TextView tvClassName;
    public final TextView tvCourseId;
    public final TextView tvSchoolName;
    public final TextView tvStudentCount;
    public final TextView tvTeacherName;

    private ItemCourseListBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9) {
        this.rootView = constraintLayout;
        this.ivClassAvtar = imageView;
        this.textView = textView;
        this.textView6 = textView2;
        this.textView7 = textView3;
        this.tvClassId = textView4;
        this.tvClassName = textView5;
        this.tvCourseId = textView6;
        this.tvSchoolName = textView7;
        this.tvStudentCount = textView8;
        this.tvTeacherName = textView9;
    }

    public static ItemCourseListBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.iv_class_avtar;
        ImageView imageView = (ImageView) rl2.a(view, i);
        if (imageView != null) {
            i = R.id.textView;
            TextView textView = (TextView) rl2.a(view, i);
            if (textView != null) {
                i = R.id.textView6;
                TextView textView2 = (TextView) rl2.a(view, i);
                if (textView2 != null) {
                    i = R.id.textView7;
                    TextView textView3 = (TextView) rl2.a(view, i);
                    if (textView3 != null) {
                        i = R.id.tv_class_id;
                        TextView textView4 = (TextView) rl2.a(view, i);
                        if (textView4 != null) {
                            i = R.id.tv_class_name;
                            TextView textView5 = (TextView) rl2.a(view, i);
                            if (textView5 != null) {
                                i = R.id.tv_course_id;
                                TextView textView6 = (TextView) rl2.a(view, i);
                                if (textView6 != null) {
                                    i = R.id.tv_school_name;
                                    TextView textView7 = (TextView) rl2.a(view, i);
                                    if (textView7 != null) {
                                        i = R.id.tv_student_count;
                                        TextView textView8 = (TextView) rl2.a(view, i);
                                        if (textView8 != null) {
                                            i = R.id.tv_teacher_name;
                                            TextView textView9 = (TextView) rl2.a(view, i);
                                            if (textView9 != null) {
                                                return new ItemCourseListBinding((ConstraintLayout) view, imageView, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9);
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
        throw new NullPointerException(n72.a("TFde7NN++w5zW1zq02L5SiFIRPrNMOtHdVYN1v4qvA==\n", "AT4tn7oQnC4=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ItemCourseListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemCourseListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_course_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}

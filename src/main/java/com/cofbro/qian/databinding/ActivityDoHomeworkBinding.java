package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class ActivityDoHomeworkBinding implements ql2 {
    public final ConstraintLayout appToolBar;
    public final TextView btSubmit;
    public final ConstraintLayout csAddFile;
    public final ConstraintLayout csAttachedFile;
    public final ImageView imageView3;
    public final ImageView imageView4;
    public final ImageView ivBack;
    public final ImageView ivHomeworkShare;
    private final ConstraintLayout rootView;
    public final TextView tvDescription;
    public final EditText tvDoHomework;
    public final TextView tvFileTitle;
    public final TextView tvHomeworkType;
    public final TextView tvWorkTitle;

    private ActivityDoHomeworkBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, TextView textView2, EditText editText, TextView textView3, TextView textView4, TextView textView5) {
        this.rootView = constraintLayout;
        this.appToolBar = constraintLayout2;
        this.btSubmit = textView;
        this.csAddFile = constraintLayout3;
        this.csAttachedFile = constraintLayout4;
        this.imageView3 = imageView;
        this.imageView4 = imageView2;
        this.ivBack = imageView3;
        this.ivHomeworkShare = imageView4;
        this.tvDescription = textView2;
        this.tvDoHomework = editText;
        this.tvFileTitle = textView3;
        this.tvHomeworkType = textView4;
        this.tvWorkTitle = textView5;
    }

    public static ActivityDoHomeworkBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.app_tool_bar;
        ConstraintLayout constraintLayout = (ConstraintLayout) rl2.a(view, i);
        if (constraintLayout != null) {
            i = R.id.bt_submit;
            TextView textView = (TextView) rl2.a(view, i);
            if (textView != null) {
                i = R.id.cs_add_file;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) rl2.a(view, i);
                if (constraintLayout2 != null) {
                    i = R.id.cs_attached_file;
                    ConstraintLayout constraintLayout3 = (ConstraintLayout) rl2.a(view, i);
                    if (constraintLayout3 != null) {
                        i = R.id.imageView3;
                        ImageView imageView = (ImageView) rl2.a(view, i);
                        if (imageView != null) {
                            i = R.id.imageView4;
                            ImageView imageView2 = (ImageView) rl2.a(view, i);
                            if (imageView2 != null) {
                                i = R.id.iv_back;
                                ImageView imageView3 = (ImageView) rl2.a(view, i);
                                if (imageView3 != null) {
                                    i = R.id.iv_homework_share;
                                    ImageView imageView4 = (ImageView) rl2.a(view, i);
                                    if (imageView4 != null) {
                                        i = R.id.tv_description;
                                        TextView textView2 = (TextView) rl2.a(view, i);
                                        if (textView2 != null) {
                                            i = R.id.tv_do_homework;
                                            EditText editText = (EditText) rl2.a(view, i);
                                            if (editText != null) {
                                                i = R.id.tv_file_title;
                                                TextView textView3 = (TextView) rl2.a(view, i);
                                                if (textView3 != null) {
                                                    i = R.id.tv_homework_type;
                                                    TextView textView4 = (TextView) rl2.a(view, i);
                                                    if (textView4 != null) {
                                                        i = R.id.tv_work_title;
                                                        TextView textView5 = (TextView) rl2.a(view, i);
                                                        if (textView5 != null) {
                                                            return new ActivityDoHomeworkBinding((ConstraintLayout) view, constraintLayout, textView, constraintLayout2, constraintLayout3, imageView, imageView2, imageView3, imageView4, textView2, editText, textView3, textView4, textView5);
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
                }
            }
        }
        throw new NullPointerException(n72.a("nyy0LoIVfiagILYoggl8YvIzrjicW25vpi3nFK9BOQ==\n", "0kXHXet7GQY=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ActivityDoHomeworkBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityDoHomeworkBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_do_homework, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}

package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.amap.api.maps2d.MapView;
import com.cofbro.qian.R;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class ActivityMapBinding implements ql2 {
    public final ConstraintLayout constraintLayout;
    public final ConstraintLayout constraintLayout4;
    public final ConstraintLayout constraintLayout7;
    public final ConstraintLayout constraintLayout8;
    public final EditText etLocationName;
    public final ImageView imageView6;
    public final LinearLayout linearLayoutmap;
    public final TextView mainKeywords;
    public final MapView maps;
    public final NestedScrollView nestedScrollView;
    private final ConstraintLayout rootView;
    public final ImageView search;
    public final Button selectButton;
    public final ConstraintLayout signBottomContent;
    public final TextView textView2;
    public final TextView textView4;
    public final TextView textView5;
    public final TextView textView8;

    private ActivityMapBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, EditText editText, ImageView imageView, LinearLayout linearLayout, TextView textView, MapView mapView, NestedScrollView nestedScrollView, ImageView imageView2, Button button, ConstraintLayout constraintLayout6, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.rootView = constraintLayout;
        this.constraintLayout = constraintLayout2;
        this.constraintLayout4 = constraintLayout3;
        this.constraintLayout7 = constraintLayout4;
        this.constraintLayout8 = constraintLayout5;
        this.etLocationName = editText;
        this.imageView6 = imageView;
        this.linearLayoutmap = linearLayout;
        this.mainKeywords = textView;
        this.maps = mapView;
        this.nestedScrollView = nestedScrollView;
        this.search = imageView2;
        this.selectButton = button;
        this.signBottomContent = constraintLayout6;
        this.textView2 = textView2;
        this.textView4 = textView3;
        this.textView5 = textView4;
        this.textView8 = textView5;
    }

    public static ActivityMapBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.constraintLayout;
        ConstraintLayout constraintLayout = (ConstraintLayout) rl2.a(view, i);
        if (constraintLayout != null) {
            i = R.id.constraintLayout4;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) rl2.a(view, i);
            if (constraintLayout2 != null) {
                i = R.id.constraintLayout7;
                ConstraintLayout constraintLayout3 = (ConstraintLayout) rl2.a(view, i);
                if (constraintLayout3 != null) {
                    i = R.id.constraintLayout8;
                    ConstraintLayout constraintLayout4 = (ConstraintLayout) rl2.a(view, i);
                    if (constraintLayout4 != null) {
                        i = R.id.et_location_name;
                        EditText editText = (EditText) rl2.a(view, i);
                        if (editText != null) {
                            i = R.id.imageView6;
                            ImageView imageView = (ImageView) rl2.a(view, i);
                            if (imageView != null) {
                                i = R.id.linearLayoutmap;
                                LinearLayout linearLayout = (LinearLayout) rl2.a(view, i);
                                if (linearLayout != null) {
                                    i = R.id.main_keywords;
                                    TextView textView = (TextView) rl2.a(view, i);
                                    if (textView != null) {
                                        i = R.id.maps;
                                        MapView mapView = (MapView) rl2.a(view, i);
                                        if (mapView != null) {
                                            i = R.id.nestedScrollView;
                                            NestedScrollView nestedScrollView = (NestedScrollView) rl2.a(view, i);
                                            if (nestedScrollView != null) {
                                                i = R.id.search;
                                                ImageView imageView2 = (ImageView) rl2.a(view, i);
                                                if (imageView2 != null) {
                                                    i = R.id.selectButton;
                                                    Button button = (Button) rl2.a(view, i);
                                                    if (button != null) {
                                                        i = R.id.sign_bottom_content;
                                                        ConstraintLayout constraintLayout5 = (ConstraintLayout) rl2.a(view, i);
                                                        if (constraintLayout5 != null) {
                                                            i = R.id.textView2;
                                                            TextView textView2 = (TextView) rl2.a(view, i);
                                                            if (textView2 != null) {
                                                                i = R.id.textView4;
                                                                TextView textView3 = (TextView) rl2.a(view, i);
                                                                if (textView3 != null) {
                                                                    i = R.id.textView5;
                                                                    TextView textView4 = (TextView) rl2.a(view, i);
                                                                    if (textView4 != null) {
                                                                        i = R.id.textView8;
                                                                        TextView textView5 = (TextView) rl2.a(view, i);
                                                                        if (textView5 != null) {
                                                                            return new ActivityMapBinding((ConstraintLayout) view, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, editText, imageView, linearLayout, textView, mapView, nestedScrollView, imageView2, button, constraintLayout5, textView2, textView3, textView4, textView5);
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
                    }
                }
            }
        }
        throw new NullPointerException(n72.a("ojMrMD7U0o+dPyk2PsjQy88sMSYgmsLGmzJ4ChOAlQ==\n", "71pYQ1e6ta8=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ActivityMapBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityMapBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_map, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}

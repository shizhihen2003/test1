package com.cofbro.qian.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.qian.R;
import com.cofbro.qian.view.TicketView;
import defpackage.n72;
import defpackage.ql2;
import defpackage.rl2;

/* loaded from: classes.dex */
public final class ItemRecordSignBinding implements ql2 {
    public final ConstraintLayout constraintLayout13;
    private final ConstraintLayout rootView;
    public final TextView textView35;
    public final TextView textView38;
    public final TextView textView39;
    public final TicketView ticketView;
    public final TextView tvBookReocrdDay;
    public final TextView tvBookReocrdMonth;
    public final TextView tvBookReocrdYear;
    public final TextView tvRecordCourseName;
    public final TextView tvRecordStatus;
    public final TextView tvRecordTime;
    public final TextView tvRecordUsername;

    private ItemRecordSignBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3, TicketView ticketView, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10) {
        this.rootView = constraintLayout;
        this.constraintLayout13 = constraintLayout2;
        this.textView35 = textView;
        this.textView38 = textView2;
        this.textView39 = textView3;
        this.ticketView = ticketView;
        this.tvBookReocrdDay = textView4;
        this.tvBookReocrdMonth = textView5;
        this.tvBookReocrdYear = textView6;
        this.tvRecordCourseName = textView7;
        this.tvRecordStatus = textView8;
        this.tvRecordTime = textView9;
        this.tvRecordUsername = textView10;
    }

    public static ItemRecordSignBinding bind(View view) throws Resources.NotFoundException {
        int i = R.id.constraintLayout13;
        ConstraintLayout constraintLayout = (ConstraintLayout) rl2.a(view, i);
        if (constraintLayout != null) {
            i = R.id.textView35;
            TextView textView = (TextView) rl2.a(view, i);
            if (textView != null) {
                i = R.id.textView38;
                TextView textView2 = (TextView) rl2.a(view, i);
                if (textView2 != null) {
                    i = R.id.textView39;
                    TextView textView3 = (TextView) rl2.a(view, i);
                    if (textView3 != null) {
                        i = R.id.ticketView;
                        TicketView ticketView = (TicketView) rl2.a(view, i);
                        if (ticketView != null) {
                            i = R.id.tv_book_reocrd_day;
                            TextView textView4 = (TextView) rl2.a(view, i);
                            if (textView4 != null) {
                                i = R.id.tv_book_reocrd_month;
                                TextView textView5 = (TextView) rl2.a(view, i);
                                if (textView5 != null) {
                                    i = R.id.tv_book_reocrd_year;
                                    TextView textView6 = (TextView) rl2.a(view, i);
                                    if (textView6 != null) {
                                        i = R.id.tv_record_course_name;
                                        TextView textView7 = (TextView) rl2.a(view, i);
                                        if (textView7 != null) {
                                            i = R.id.tv_record_status;
                                            TextView textView8 = (TextView) rl2.a(view, i);
                                            if (textView8 != null) {
                                                i = R.id.tv_record_time;
                                                TextView textView9 = (TextView) rl2.a(view, i);
                                                if (textView9 != null) {
                                                    i = R.id.tv_record_username;
                                                    TextView textView10 = (TextView) rl2.a(view, i);
                                                    if (textView10 != null) {
                                                        return new ItemRecordSignBinding((ConstraintLayout) view, constraintLayout, textView, textView2, textView3, ticketView, textView4, textView5, textView6, textView7, textView8, textView9, textView10);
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
        throw new NullPointerException(n72.a("nb3D7ppkfrqiscHomnh8/vCi2fiEKm7zpLyQ1LcwOQ==\n", "0NSwnfMKGZo=\n").concat(view.getResources().getResourceName(i)));
    }

    public static ItemRecordSignBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // defpackage.ql2
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemRecordSignBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_record_sign, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}

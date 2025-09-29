package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.cofbro.qian.databinding.ItemPhotoSignAttendanceBinding;
import defpackage.da;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class da extends RecyclerView.h {
    public Function1 a;
    public Function1 b;
    public ArrayList c = new ArrayList();

    public final class a extends o10 {
        public final ItemPhotoSignAttendanceBinding b;
        public final /* synthetic */ da c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(da daVar, ItemPhotoSignAttendanceBinding itemPhotoSignAttendanceBinding) {
            super(itemPhotoSignAttendanceBinding);
            rt0.f(itemPhotoSignAttendanceBinding, n72.a("ArdoR/p1HQ==\n", "YN4GI5MbeoM=\n"));
            this.c = daVar;
            this.b = itemPhotoSignAttendanceBinding;
        }

        public static final void k(a aVar, String str, View view) {
            rt0.f(aVar, n72.a("R/de+t51\n", "M583ifpFEdc=\n"));
            rt0.f(str, n72.a("33+e1envQ7qWbbvL6g==\n", "+wruuYaOJ/M=\n"));
            aVar.m(str);
        }

        public static final void l(da daVar, String str, View view) {
            rt0.f(daVar, n72.a("h46/3DJM\n", "8+bWrxZ84vg=\n"));
            rt0.f(str, n72.a("RyV8gSgj\n", "Y1EV9URGkKA=\n"));
            Function1 function1 = daVar.b;
            if (function1 != null) {
                function1.invoke(str);
            }
        }

        @Override // defpackage.o10
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void c(int i, su0 su0Var) {
            if (su0Var != null) {
                final da daVar = this.c;
                g(this.b.ivAttendanceAvatar, bb0.g(su0Var, n72.a("0tlKuOVRB0vf\n", "s68rzIQjUjk=\n"), null, 2, null));
                final String strG = bb0.g(su0Var, n72.a("u8Fx/cTi6rip5G/+\n", "zrEdkqWGo9U=\n"), null, 2, null);
                g(this.b.ivUploadImg, strG);
                this.b.tvAttendanceUsername.setText(bb0.g(su0Var, n72.a("rI4Z7Q==\n", "wu90iGC3PYY=\n"), null, 2, null));
                this.b.tvAttendanceSubmitTime.setText(bb0.g(su0Var, n72.a("AZ8QJQXcHWMfjw==\n", "cupySGyoaQo=\n"), null, 2, null));
                this.b.ivUploadImg.setOnClickListener(new View.OnClickListener() { // from class: ba
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        da.a.k(this.a, strG, view);
                    }
                });
                final String strG2 = bb0.g(su0Var, n72.a("ntyE4EU=\n", "6rXwjCAOY2o=\n"), null, 2, null);
                this.b.getRoot().setOnClickListener(new View.OnClickListener() { // from class: ca
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        da.a.l(daVar, strG2, view);
                    }
                });
            }
        }

        public final void m(String str) {
            new t32(e(), str).show();
        }
    }

    public final void c(List list) {
        rt0.f(list, n72.a("P/gpKg==\n", "W5ldS7TpinQ=\n"));
        this.c.addAll(0, list);
        notifyItemRangeInserted(0, list.size());
        Function1 function1 = this.a;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(this.c.isEmpty()));
        }
    }

    public final void d(Function1 function1) {
        rt0.f(function1, n72.a("NFrQy1x2dg0=\n", "WDOjvzkYE38=\n"));
        this.a = function1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(o10 o10Var, int i) {
        rt0.f(o10Var, n72.a("SuVrRXzV\n", "IooHIRmnoxw=\n"));
        o10Var.c(i, vt.D(this.c, i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public o10 onCreateViewHolder(ViewGroup viewGroup, int i) {
        rt0.f(viewGroup, n72.a("h68Q49l5\n", "985ihrcNTOQ=\n"));
        ItemPhotoSignAttendanceBinding itemPhotoSignAttendanceBindingInflate = ItemPhotoSignAttendanceBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        rt0.e(itemPhotoSignAttendanceBindingInflate, n72.a("7Wal8yPOt+eqJu22\n", "hAjDn0K60s8=\n"));
        return new a(this, itemPhotoSignAttendanceBindingInflate);
    }

    public final void g(Function1 function1) {
        rt0.f(function1, n72.a("x1NmyWyra/s=\n", "qzoVvQnFDok=\n"));
        this.b = function1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        return this.c.size();
    }
}

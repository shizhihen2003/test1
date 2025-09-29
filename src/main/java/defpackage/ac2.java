package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.cofbro.qian.databinding.ItemTaskListBinding;
import defpackage.ac2;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class ac2 extends RecyclerView.h {
    public su0 a;
    public Function1 b;

    public final class a extends RecyclerView.d0 {
        public final ItemTaskListBinding a;
        public final /* synthetic */ ac2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ac2 ac2Var, ItemTaskListBinding itemTaskListBinding) {
            super(itemTaskListBinding.getRoot());
            rt0.f(itemTaskListBinding, n72.a("ILuLjLfnHg==\n", "QtLl6N6JeTM=\n"));
            this.b = ac2Var;
            this.a = itemTaskListBinding;
        }

        public static final void d(ac2 ac2Var, Object obj, View view) {
            rt0.f(ac2Var, n72.a("b+TrjEVE\n", "G4yC/2F0BWQ=\n"));
            Function1 function1 = ac2Var.b;
            if (function1 != null) {
                function1.invoke(obj);
            }
        }

        public final void c(int i) throws NumberFormatException {
            ku0 ku0VarD;
            su0 su0Var = this.b.a;
            final Object obj = (su0Var == null || (ku0VarD = bb0.d(su0Var, n72.a("eg8XK9nWAvJoGA==\n", "G2xjQq+zTps=\n"))) == null) ? null : ku0VarD.get(i);
            if ((obj instanceof su0 ? (su0) obj : null) != null) {
                final ac2 ac2Var = this.b;
                gx1 gx1Var = new gx1();
                Context context = this.a.getRoot().getContext();
                rt0.e(context, n72.a("Lg+0HWexyHIxHuhwJvGV\n", "SWrAXgjfvBc=\n"));
                xc xcVarD0 = gx1Var.d0(new oq(), new yy1(e60.a(context, 5)));
                rt0.e(xcVarD0, n72.a("Rkheop3YjsdfEhHiwJc=\n", "Mjo/zO6+4bU=\n"));
                ju0 ju0Var = (ju0) obj;
                com.bumptech.glide.a.u(this.a.getRoot()).t(bb0.g(ju0Var, n72.a("vqaL+2aJ\n", "zs/orhTlR7I=\n"), null, 2, null)).a((gx1) xcVarD0).q0(this.a.ivTaskImage);
                this.a.tvTitle.setText(bb0.f(ju0Var, n72.a("eas7dq9bTg==\n", "F8pWE+A1K2g=\n"), n72.a("7g==\n", "w3BOwIq3epU=\n")));
                String strF = bb0.f(ju0Var, n72.a("yNrPundySA==\n", "prui3yMFJ18=\n"), n72.a("M/+MNuIva452\n", "20AX3kOjjzY=\n"));
                TextView textView = this.a.tvTimeLine;
                String strA = Boolean.valueOf(strF.length() > 0).booleanValue() ? strF : null;
                if (strA == null) {
                    strA = n72.a("HS09IWRZnhVY\n", "9ZKmycXVeq0=\n");
                }
                textView.setText(strA);
                this.itemView.setOnClickListener(new View.OnClickListener() { // from class: zb2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ac2.a.d(ac2Var, obj, view);
                    }
                });
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) throws NumberFormatException {
        rt0.f(aVar, n72.a("d3uefDpb\n", "HxTyGF8p/1U=\n"));
        aVar.c(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        rt0.f(viewGroup, n72.a("Nt6WXKNL\n", "Rr/kOc0/EI8=\n"));
        ItemTaskListBinding itemTaskListBindingInflate = ItemTaskListBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        rt0.e(itemTaskListBindingInflate, n72.a("z4QFqzwfZe6IxE3u\n", "pupjx11rAMY=\n"));
        return new a(this, itemTaskListBindingInflate);
    }

    public final void f(su0 su0Var) {
        rt0.f(su0Var, n72.a("tQ==\n", "wfwoOztogsQ=\n"));
        this.a = su0Var;
        notifyDataSetChanged();
    }

    public final void g(Function1 function1) {
        rt0.f(function1, n72.a("3HVu5Mqh0RLeTWL6/ajWFMc=\n", "tQELiYnNuHE=\n"));
        this.b = function1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        String strA;
        su0 su0Var = this.a;
        if (su0Var == null) {
            return 0;
        }
        if (su0Var == null || (strA = bb0.f(su0Var, n72.a("BZPka8s=\n", "ZvyRBb+jKRw=\n"), n72.a("5Q==\n", "1YHqBtI1WMc=\n"))) == null) {
            strA = n72.a("GQ==\n", "KSeHcFyVClw=\n");
        }
        return Integer.parseInt(strA);
    }
}

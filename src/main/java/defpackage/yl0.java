package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.cofbro.qian.R;
import com.cofbro.qian.databinding.ItemHomeworkListBinding;
import defpackage.yl0;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class yl0 extends RecyclerView.h {
    public List a;
    public Function1 b;

    public final class a extends RecyclerView.d0 {
        public final ItemHomeworkListBinding a;
        public final /* synthetic */ yl0 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(yl0 yl0Var, ItemHomeworkListBinding itemHomeworkListBinding) {
            super(itemHomeworkListBinding.getRoot());
            rt0.f(itemHomeworkListBinding, n72.a("NAeMJYQDVQ==\n", "Vm7iQe1tMoU=\n"));
            this.b = yl0Var;
            this.a = itemHomeworkListBinding;
        }

        public static final void d(yl0 yl0Var, su0 su0Var, View view) {
            rt0.f(yl0Var, n72.a("Wo6V7qLy\n", "Lub8nYbC7T0=\n"));
            rt0.f(su0Var, n72.a("g7GPgK09JCzG\n", "p9j75cB5RVg=\n"));
            Function1 function1 = yl0Var.b;
            if (function1 != null) {
                function1.invoke(su0Var);
            }
        }

        public final void c(int i) {
            final su0 su0Var;
            List list = this.b.a;
            if (list == null || (su0Var = (su0) vt.D(list, i)) == null) {
                su0Var = new su0();
            }
            gx1 gx1Var = new gx1();
            Context context = this.a.getRoot().getContext();
            rt0.e(context, n72.a("d/WnLEMhyCJo5PtBAmGV\n", "EJDTbyxPvEc=\n"));
            xc xcVarD0 = gx1Var.d0(new oq(), new yy1(e60.a(context, 5)));
            rt0.e(xcVarD0, n72.a("bnC2WSCs7mt3KvkZfeM=\n", "GgLXN1PKgRk=\n"));
            com.bumptech.glide.a.u(this.a.ivHomework).s(Integer.valueOf(R.drawable.homework)).a((gx1) xcVarD0).q0(this.a.ivHomework);
            this.a.tvHomeworkStatus.setText(String.valueOf(su0Var.get(n72.a("S/aHangr\n", "OILmHg1YrME=\n"))));
            this.a.tvHomeworkTime.setText(String.valueOf(su0Var.get(n72.a("CRnks95tKZw=\n", "bXyF17IER/k=\n"))));
            this.a.tvHomeworkTitle.setText(String.valueOf(su0Var.get(n72.a("XlTVW90=\n", "Kj2hN7hyXpk=\n"))));
            View view = this.itemView;
            final yl0 yl0Var = this.b;
            view.setOnClickListener(new View.OnClickListener() { // from class: xl0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    yl0.a.d(yl0Var, su0Var, view2);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        rt0.f(aVar, n72.a("hF1OM8tf\n", "7DIiV64t3Sw=\n"));
        aVar.c(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        rt0.f(viewGroup, n72.a("/ElcHRYu\n", "jCgueHhaxn8=\n"));
        ItemHomeworkListBinding itemHomeworkListBindingInflate = ItemHomeworkListBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        rt0.e(itemHomeworkListBindingInflate, n72.a("zjc4Uun9VHGJd3AX\n", "p1lePoiJMVk=\n"));
        return new a(this, itemHomeworkListBindingInflate);
    }

    public final void f(List list) {
        rt0.f(list, n72.a("1A==\n", "oD5bFUmPmUc=\n"));
        this.a = list;
        notifyDataSetChanged();
    }

    public final void g(Function1 function1) {
        rt0.f(function1, n72.a("PXR/sy4Ki+4=\n", "UR0Mx0tk7pw=\n"));
        this.b = function1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        List list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }
}

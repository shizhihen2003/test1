package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.cofbro.qian.databinding.ItemMessageListBinding;
import defpackage.ai0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class ai0 extends RecyclerView.h {
    public List a = new ArrayList();
    public Function1 b;

    public final class a extends o10 {
        public final ItemMessageListBinding b;
        public final /* synthetic */ ai0 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ai0 ai0Var, ItemMessageListBinding itemMessageListBinding) {
            super(itemMessageListBinding);
            rt0.f(itemMessageListBinding, n72.a("6a3lKp8mMw==\n", "i8SLTvZIVHg=\n"));
            this.c = ai0Var;
            this.b = itemMessageListBinding;
        }

        public static final void j(ai0 ai0Var, int i, View view) {
            rt0.f(ai0Var, n72.a("85ftjF8s\n", "h/+E/3scPLc=\n"));
            Function1 function1 = ai0Var.b;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(i));
            }
        }

        @Override // defpackage.o10
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void c(final int i, su0 su0Var) {
            String strG = su0Var != null ? bb0.g(su0Var, n72.a("VWPE5IPK\n", "JhelkPa5YbI=\n"), null, 2, null) : null;
            if (rt0.a(su0Var != null ? Boolean.valueOf(bb0.b(su0Var, n72.a("FMIGxZ+znMYP\n", "fbFFt/rS6Kk=\n"))) : null, Boolean.TRUE)) {
                this.b.tvTime.setText(strG);
            } else if (rt0.a(strG, n72.a("Ds2YUEw=\n", "b6rqNSm45DA=\n"))) {
                this.b.tvTime.setText(n72.a("geRO1LJ4lYfr\n", "ZFP8MSL0cwM=\n"));
            } else if (rt0.a(strG, n72.a("mu3y2n2ANPya8eM=\n", "9IKGiBjzRJM=\n"))) {
                this.b.tvTime.setText(n72.a("4V4sKLjE\n", "BM6gzjxLZvQ=\n"));
                TextView textView = this.b.tvTime;
                final ai0 ai0Var = this.c;
                textView.setOnClickListener(new View.OnClickListener() { // from class: zh0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ai0.a.j(ai0Var, i, view);
                    }
                });
            } else {
                this.b.tvTime.setText(n72.a("FU5UU6h/tkNt\n", "8PnmtSPtUfg=\n"));
            }
            this.b.tvUsername.setText(su0Var != null ? bb0.g(su0Var, n72.a("+Z17bxFVWmM=\n", "jO4eHX80NwY=\n"), null, 2, null) : null);
            this.b.tvLastMessage.setText(su0Var != null ? su0Var.D(n72.a("SiFzed1crA==\n", "KU4dDbgy2Do=\n")) : null);
            g(this.b.ivAvatar, su0Var != null ? su0Var.D(n72.a("sdB4QHax\n", "0KYZNBfDy9E=\n")) : null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        rt0.f(aVar, n72.a("phlZmaUz\n", "znY1/cBBZq0=\n"));
        aVar.c(i, (su0) vt.D(this.a, i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        rt0.f(viewGroup, n72.a("5dMnIYYm\n", "lbJVROhSUpw=\n"));
        ItemMessageListBinding itemMessageListBindingInflate = ItemMessageListBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        rt0.e(itemMessageListBindingInflate, n72.a("NPlnNl3HHKlzuS9z\n", "XZcBWjyzeYE=\n"));
        return new a(this, itemMessageListBindingInflate);
    }

    public final void e(int i) {
        this.a.remove(i);
        notifyItemRemoved(i);
    }

    public final void f(List list) {
        rt0.f(list, n72.a("3Q==\n", "uXtGCRr+TQM=\n"));
        this.a = new ArrayList(list);
        notifyDataSetChanged();
    }

    public final void g(Function1 function1) {
        rt0.f(function1, n72.a("RjpnFKAsx0k=\n", "KlMUYMVCojs=\n"));
        this.b = function1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        return this.a.size();
    }
}

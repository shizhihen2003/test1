package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.cofbro.qian.databinding.ItemSearchfrendsListBinding;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class di0 extends RecyclerView.h {
    public Function1 a;
    public final ArrayList b = new ArrayList();

    public static final class a extends u01 implements Function0 {
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.b = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m40invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m40invoke() {
            Function1 function1 = di0.this.a;
            if (function1 != null) {
                function1.invoke(vt.D(di0.this.b, this.b));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(fi0 fi0Var, int i) {
        rt0.f(fi0Var, n72.a("dP/NdLDr\n", "HJChENWZt/E=\n"));
        fi0Var.c(i, (ci0) vt.D(this.b, i));
        fi0Var.l(new a(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public fi0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        rt0.f(viewGroup, n72.a("LSjS+Eri\n", "XUmgnSSWEw4=\n"));
        ItemSearchfrendsListBinding itemSearchfrendsListBindingInflate = ItemSearchfrendsListBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        rt0.e(itemSearchfrendsListBindingInflate, n72.a("TsI/6gujCGEJgnev\n", "J6xZhmrXbUk=\n"));
        return new fi0(itemSearchfrendsListBindingInflate);
    }

    public final void f(List list) {
        this.b.clear();
        if (list != null) {
            this.b.addAll(list);
        }
        notifyDataSetChanged();
    }

    public final void g(Function1 function1) {
        rt0.f(function1, n72.a("byid95Zu2rc=\n", "A0Hug/MAv8U=\n"));
        this.a = function1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        return this.b.size();
    }
}

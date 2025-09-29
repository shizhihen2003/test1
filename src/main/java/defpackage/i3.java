package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.cofbro.qian.databinding.ItemAiChatBinding;
import com.cofbro.qian.databinding.ItemAiChatUserBinding;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class i3 extends RecyclerView.h {
    public List a = new ArrayList();

    public final List b() {
        return this.a;
    }

    public final void c(l3 l3Var) {
        if (l3Var != null) {
            this.a.add(l3Var);
            notifyItemInserted(this.a.size() - 1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(o10 o10Var, int i) {
        rt0.f(o10Var, n72.a("/UGI0xPj\n", "lS7kt3aRMVc=\n"));
        o10Var.c(i, this.a.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public o10 onCreateViewHolder(ViewGroup viewGroup, int i) {
        rt0.f(viewGroup, n72.a("KJYMSoEF\n", "WPd+L+9xUW4=\n"));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 100) {
            ItemAiChatUserBinding itemAiChatUserBindingInflate = ItemAiChatUserBinding.inflate(layoutInflaterFrom, viewGroup, false);
            rt0.e(itemAiChatUserBindingInflate, n72.a("QfvfYP14yAAGu5cl\n", "KJW5DJwMrSg=\n"));
            return new uj2(itemAiChatUserBindingInflate);
        }
        if (i == 106) {
            ItemAiChatBinding itemAiChatBindingInflate = ItemAiChatBinding.inflate(layoutInflaterFrom, viewGroup, false);
            rt0.e(itemAiChatBindingInflate, n72.a("f81QULqpmlM4jRgV\n", "FqM2PNvd/3s=\n"));
            return new k3(itemAiChatBindingInflate);
        }
        if (i != 107) {
            ItemAiChatBinding itemAiChatBindingInflate2 = ItemAiChatBinding.inflate(layoutInflaterFrom, viewGroup, false);
            rt0.e(itemAiChatBindingInflate2, n72.a("Gd8V15l4SNden12S\n", "cLFzu/gMLf8=\n"));
            return new o10(itemAiChatBindingInflate2);
        }
        ItemAiChatBinding itemAiChatBindingInflate3 = ItemAiChatBinding.inflate(layoutInflaterFrom, viewGroup, false);
        rt0.e(itemAiChatBindingInflate3, n72.a("27gtEjv4JyKc+GVX\n", "stZLflqMQgo=\n"));
        return new a31(itemAiChatBindingInflate3, this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void onViewDetachedFromWindow(o10 o10Var) {
        rt0.f(o10Var, n72.a("wqb1APu9\n", "qsmZZJ7Pp/w=\n"));
        if (o10Var instanceof k3) {
            ((k3) o10Var).k();
        } else if (o10Var instanceof a31) {
            ((a31) o10Var).i();
        }
    }

    public final void g() {
        i(rt0.a(((l3) this.a.get(r0.size() - 1)).a(), Boolean.FALSE));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemViewType(int i) {
        Boolean boolA = ((l3) this.a.get(i)).a();
        if (rt0.a(boolA, Boolean.TRUE)) {
            return 106;
        }
        return rt0.a(boolA, Boolean.FALSE) ? 100 : 107;
    }

    public final void h() {
        i(((l3) this.a.get(r0.size() - 1)).c());
    }

    public final void i(boolean z) {
        if (this.a.size() <= 0 || !z) {
            return;
        }
        this.a.remove(r2.size() - 1);
        notifyItemRemoved(this.a.size() - 1);
    }

    public final void j(List list) {
        if (list != null) {
            this.a.addAll(list);
            notifyDataSetChanged();
        }
    }
}

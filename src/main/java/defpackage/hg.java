package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.cofbro.qian.databinding.ItemBundleCardBinding;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class hg extends RecyclerView.h {
    public LinkedList a = new LinkedList();

    public final void b() {
        this.a = kg.a.f();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(o10 o10Var, int i) {
        rt0.f(o10Var, n72.a("vLK9wjOM\n", "1N3Rplb+vUM=\n"));
        o10Var.c(i, this.a.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public o10 onCreateViewHolder(ViewGroup viewGroup, int i) {
        rt0.f(viewGroup, n72.a("l4Yj5kC3\n", "5+dRgy7DDMQ=\n"));
        ItemBundleCardBinding itemBundleCardBindingInflate = ItemBundleCardBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        rt0.e(itemBundleCardBindingInflate, n72.a("i7+iA5zc8t7M/+pG\n", "4tHEb/2ol/Y=\n"));
        return new mg(itemBundleCardBindingInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        return this.a.size();
    }
}

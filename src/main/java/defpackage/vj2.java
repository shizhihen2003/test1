package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import cn.leancloud.LCObject;
import com.cofbro.qian.databinding.ItemFriendListBinding;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class vj2 extends RecyclerView.h {
    public ArrayList a = new ArrayList();
    public List b;

    public final List b() {
        return this.b;
    }

    public final void c(LCObject lCObject) {
        rt0.f(lCObject, n72.a("uvO/Zw==\n", "z4DaFW6VJWg=\n"));
        this.a.add(0, lCObject);
        notifyItemInserted(0);
    }

    public final void d(List list) {
        rt0.f(list, n72.a("o1VtwQ==\n", "xzQZoFT2EYc=\n"));
        this.a.addAll(0, list);
        notifyItemRangeInserted(0, list.size());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(xj2 xj2Var, int i) {
        rt0.f(xj2Var, n72.a("DD29VDs5\n", "ZFLRMF5LvH4=\n"));
        xj2Var.c(i, (LCObject) vt.D(this.a, i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public xj2 onCreateViewHolder(ViewGroup viewGroup, int i) {
        rt0.f(viewGroup, n72.a("Sd/GLrfT\n", "Ob60S9mnFQY=\n"));
        ItemFriendListBinding itemFriendListBindingInflate = ItemFriendListBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        rt0.e(itemFriendListBindingInflate, n72.a("QgJPkz6ieUQFQgfW\n", "K2wp/1/WHGw=\n"));
        return new xj2(itemFriendListBindingInflate, this);
    }

    public final void g(List list) {
        rt0.f(list, n72.a("pgknyg==\n", "wmhTq9jyw5I=\n"));
        this.a = new ArrayList(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        return this.a.size();
    }

    public final void h(List list) {
        rt0.f(list, n72.a("oI71\n", "zf2ShwEkrKA=\n"));
        this.b = list;
    }
}

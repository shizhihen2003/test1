package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import java.util.List;

/* loaded from: classes.dex */
public final class oq2 extends FragmentStateAdapter {
    public List i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oq2(FragmentManager fragmentManager, Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
        rt0.f(fragmentManager, n72.a("kj5Ef7upO7W5LUt5sakn\n", "9EwlGNbMVcE=\n"));
        rt0.f(lifecycle, n72.a("l8p5vtZCTUqe\n", "+6Mf27U7LiY=\n"));
        this.i = nt.g();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment d(int i) {
        return i != 0 ? i != 1 ? (Fragment) this.i.get(0) : (Fragment) this.i.get(1) : (Fragment) this.i.get(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        return this.i.size();
    }

    public final void v(List list) {
        rt0.f(list, n72.a("+aun\n", "l87QCZVx/zs=\n"));
        this.i = list;
    }
}

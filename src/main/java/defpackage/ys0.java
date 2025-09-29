package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.amap.api.services.help.Tip;
import com.cofbro.qian.databinding.ItemInputtipsListBinding;
import defpackage.ys0;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class ys0 extends RecyclerView.h {
    public final Context a;
    public final List b;
    public Function1 c;

    public static final class a extends RecyclerView.d0 {
        public final ItemInputtipsListBinding a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ItemInputtipsListBinding itemInputtipsListBinding) {
            super(itemInputtipsListBinding.getRoot());
            rt0.f(itemInputtipsListBinding, n72.a("n5sUbK32WA==\n", "/fJ6CMSYP6E=\n"));
            this.a = itemInputtipsListBinding;
        }

        public static final void d(Function1 function1, List list, int i, View view) {
            rt0.f(list, n72.a("wCCxvJKiPDqwKrQ=\n", "5EPEzuDHUk4=\n"));
            if (function1 != null) {
            }
        }

        public final void c(final int i, final List list, final Function1 function1) {
            rt0.f(list, n72.a("vjqV11qgyJS0Pw==\n", "3U/npT/OvMA=\n"));
            this.a.name.setText(((Tip) list.get(i)).d());
            this.a.adress.setText(((Tip) list.get(i)).b());
            this.a.adapterS.setOnClickListener(new View.OnClickListener() { // from class: xs0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ys0.a.d(function1, list, i, view);
                }
            });
        }
    }

    public ys0(Context context, List list) {
        rt0.f(context, n72.a("1YJkI8aCew==\n", "tu0KV6P6DwY=\n"));
        rt0.f(list, n72.a("bQ2atjlvr6RnCA==\n", "DnjoxFwB2/A=\n"));
        this.a = context;
        this.b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        rt0.f(aVar, n72.a("pim2hhJC\n", "zkba4ncwhdU=\n"));
        aVar.c(i, this.b, this.c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        rt0.f(viewGroup, n72.a("0e6ZV0Pc\n", "oY/rMi2oxdw=\n"));
        ItemInputtipsListBinding itemInputtipsListBindingInflate = ItemInputtipsListBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        rt0.e(itemInputtipsListBindingInflate, n72.a("e0BdNjmT3RU8ABVz\n", "Ei47WljnuD0=\n"));
        return new a(itemInputtipsListBindingInflate);
    }

    public final void d(Function1 function1) {
        rt0.f(function1, n72.a("KuR2GM+tS8so3HoG+KRMzTE=\n", "Q5ATdYzBIqg=\n"));
        this.c = function1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public long getItemId(int i) {
        return i;
    }
}

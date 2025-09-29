package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.cofbro.qian.databinding.ItemAccountsListBinding;
import defpackage.a2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes.dex */
public final class a2 extends RecyclerView.h {
    public su0 a;
    public Function1 b;
    public Function3 c;
    public Function1 d;

    public final class a extends RecyclerView.d0 {
        public final ItemAccountsListBinding a;
        public final /* synthetic */ a2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(a2 a2Var, ItemAccountsListBinding itemAccountsListBinding) {
            super(itemAccountsListBinding.getRoot());
            rt0.f(itemAccountsListBinding, n72.a("31MktOpYMw==\n", "vTpK0IM2VLk=\n"));
            this.b = a2Var;
            this.a = itemAccountsListBinding;
        }

        public static /* synthetic */ void b(a2 a2Var, su0 su0Var, View view) {
            e(a2Var, su0Var, view);
        }

        public static /* synthetic */ boolean c(a2 a2Var, su0 su0Var, int i, View view) {
            return f(a2Var, su0Var, i, view);
        }

        public static final void e(a2 a2Var, su0 su0Var, View view) {
            rt0.f(a2Var, n72.a("JCz9lutH\n", "UESU5c93P1g=\n"));
            Function1 function1 = a2Var.b;
            if (function1 != null) {
                function1.invoke(su0Var);
            }
        }

        public static final boolean f(a2 a2Var, su0 su0Var, int i, View view) {
            rt0.f(a2Var, n72.a("/1+nLdF0\n", "izfOXvVEqYU=\n"));
            Function3 function3 = a2Var.c;
            if (function3 == null) {
                return false;
            }
            rt0.c(view);
            function3.invoke(view, su0Var, Integer.valueOf(i));
            return false;
        }

        public final void d(final int i) {
            Object su0Var;
            String strG;
            String strG2;
            String strG3;
            String strG4;
            ku0 ku0VarD;
            su0 su0Var2 = this.b.a;
            if (su0Var2 == null || (ku0VarD = bb0.d(su0Var2, n72.a("1AsT/Nk=\n", "oXh2jqpjKMI=\n"))) == null || (su0Var = vt.D(ku0VarD, i)) == null) {
                su0Var = new su0();
            }
            final su0 su0Var3 = su0Var instanceof su0 ? (su0) su0Var : null;
            final a2 a2Var = this.b;
            String str = "";
            if (su0Var3 == null || (strG = bb0.g(su0Var3, n72.a("LEqQG2xB\n", "XCPzTh4tr+A=\n"), null, 2, null)) == null) {
                strG = "";
            }
            if (su0Var3 == null || (strG2 = bb0.g(su0Var3, n72.a("UCzSCjnH\n", "Ikm/a0usRZM=\n"), null, 2, null)) == null) {
                strG2 = "";
            }
            if (su0Var3 == null || (strG3 = bb0.g(su0Var3, n72.a("V8aJRJMuw+I=\n", "IrXsNv1Proc=\n"), null, 2, null)) == null) {
                strG3 = "";
            }
            if (strG2.length() > 0) {
                strG3 = strG3 + n72.a("c/OSYA==\n", "U96ySHJA5Fw=\n") + strG2 + ')';
            }
            if (su0Var3 != null && (strG4 = bb0.g(su0Var3, n72.a("IRQH\n", "VH1jq1Oo+Ko=\n"), null, 2, null)) != null) {
                str = strG4;
            }
            gx1 gx1Var = new gx1();
            Context context = this.a.getRoot().getContext();
            rt0.e(context, n72.a("lL2/JF9KCRWLrONJHgpU\n", "89jLZzAkfXA=\n"));
            xc xcVarD0 = gx1Var.d0(new oq(), new yy1(e60.a(context, 25)));
            rt0.e(xcVarD0, n72.a("yfPGOaU+TdvQqYl5+HE=\n", "vYGnV9ZYIqk=\n"));
            com.bumptech.glide.a.u(this.a.getRoot()).t(strG).a((gx1) xcVarD0).q0(this.a.ivTaskImage);
            this.a.tvTitle.setText(n72.a("L8r5BtuQo4Nd\n", "x35f41QnTD8=\n") + strG3);
            this.a.tvTimeLine.setText(n72.a("5ozOBQ3g\n", "k+Wq6rF6gMU=\n") + str);
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: y1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a2.a.e(a2Var, su0Var3, view);
                }
            });
            this.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: z1
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return a2.a.f(a2Var, su0Var3, i, view);
                }
            });
        }
    }

    public final void e(int i) {
        su0 su0Var = this.a;
        if (i >= (su0Var != null ? bb0.c(su0Var, n72.a("1CMNpg==\n", "p0p3wxaamkg=\n")) : 0) || i < 0) {
            return;
        }
        notifyItemChanged(i);
        Function1 function1 = this.d;
        if (function1 != null) {
            function1.invoke(this.a);
        }
    }

    public final void f() {
        su0 su0Var = this.a;
        Integer numValueOf = su0Var != null ? Integer.valueOf(bb0.c(su0Var, n72.a("+qQXEA==\n", "ic1tdRnEZQY=\n"))) : null;
        Integer num = (numValueOf == null || numValueOf.intValue() != -1) ? numValueOf : null;
        int iIntValue = num != null ? num.intValue() : 0;
        if (iIntValue > 0) {
            notifyItemInserted(iIntValue - 1);
            Function1 function1 = this.d;
            if (function1 != null) {
                function1.invoke(this.a);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        rt0.f(aVar, n72.a("ukFAN6Xc\n", "0i4sU8CuBcI=\n"));
        aVar.d(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        String strF;
        su0 su0Var = this.a;
        if (su0Var == null || (strF = bb0.f(su0Var, n72.a("a+WxCg==\n", "GIzLb/yNnsA=\n"), n72.a("Iw==\n", "E3dF57nAzx4=\n"))) == null) {
            return 0;
        }
        return Integer.parseInt(strF);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        rt0.f(viewGroup, n72.a("RCID79k2\n", "NENxirdCCmQ=\n"));
        ItemAccountsListBinding itemAccountsListBindingInflate = ItemAccountsListBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        rt0.e(itemAccountsListBindingInflate, n72.a("mKhT2WTwZlvf6Buc\n", "8cY1tQWEA3M=\n"));
        return new a(this, itemAccountsListBindingInflate);
    }

    public final void i(String str) {
        rt0.f(str, n72.a("pO2I\n", "0YTs3XBaz/g=\n"));
        su0 su0Var = this.a;
        ku0 ku0VarD = su0Var != null ? bb0.d(su0Var, n72.a("Uo/gcOY=\n", "J/yFApVMfQo=\n")) : null;
        if (ku0VarD != null) {
            int i = 0;
            int i2 = 0;
            for (Object obj : ku0VarD) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    nt.o();
                }
                su0 su0Var2 = obj instanceof su0 ? (su0) obj : null;
                if (rt0.a(su0Var2 != null ? bb0.g(su0Var2, n72.a("kkMN\n", "5yppxeZ9Bwc=\n"), null, 2, null) : null, str)) {
                    i = i2;
                }
                i2 = i3;
            }
            if (i < ku0VarD.size()) {
                ku0VarD.remove(i);
                su0 su0Var3 = this.a;
                if (su0Var3 != null) {
                    su0Var3.put(n72.a("hzRZrQ==\n", "9F0jyKByWAc=\n"), Integer.valueOf(ku0VarD.size()));
                }
                su0 su0Var4 = this.a;
                if (su0Var4 != null) {
                    su0Var4.put(n72.a("QjAC/14=\n", "N0NnjS0Eq6U=\n"), ku0VarD);
                }
                notifyItemRemoved(i);
                Function1 function1 = this.d;
                if (function1 != null) {
                    function1.invoke(this.a);
                }
            }
        }
    }

    public final void j(su0 su0Var) {
        this.a = su0Var;
        notifyDataSetChanged();
        Function1 function1 = this.d;
        if (function1 != null) {
            function1.invoke(this.a);
        }
    }

    public final void k(Function1 function1) {
        rt0.f(function1, n72.a("vDj3oG7FQdY=\n", "0FGE1AurJKQ=\n"));
        this.d = function1;
    }

    public final void l(Function3 function3) {
        rt0.f(function3, n72.a("o/+0dy5uC5g=\n", "z5bHA0sAbuo=\n"));
        this.c = function3;
    }
}

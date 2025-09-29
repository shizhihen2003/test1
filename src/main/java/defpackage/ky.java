package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.cofbro.qian.databinding.ItemCourseListBinding;
import defpackage.ky;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class ky extends RecyclerView.h {
    public su0 a;
    public List b;
    public List c;
    public a d;

    public interface a {
        void a(String str, String str2, String str3, String str4);
    }

    public final class b extends RecyclerView.d0 {
        public final ItemCourseListBinding a;
        public final /* synthetic */ ky b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ky kyVar, ItemCourseListBinding itemCourseListBinding) {
            super(itemCourseListBinding.getRoot());
            rt0.f(itemCourseListBinding, n72.a("CF1kpxh/Zg==\n", "ajQKw3ERAdU=\n"));
            this.b = kyVar;
            this.a = itemCourseListBinding;
        }

        public static final void d(ky kyVar, String str, String str2, String str3, String str4, View view) {
            rt0.f(kyVar, n72.a("hWa4IMKC\n", "8Q7RU+ay52w=\n"));
            rt0.f(str, n72.a("5NcD16+kq0uk\n", "wLRsot3XzgI=\n"));
            rt0.f(str2, n72.a("rV+HlBSk0y8=\n", "iTzr9WfXmks=\n"));
            rt0.f(str3, n72.a("xlF84A==\n", "4jIMibU3yQ8=\n"));
            rt0.f(str4, n72.a("zim/wu3PJTGLJ7U=\n", "6krQt5+8QH8=\n"));
            a aVar = kyVar.d;
            if (aVar != null) {
                aVar.a(str, str2, str3, str4);
            }
        }

        public final void c(int i) {
            su0 su0Var;
            List list = this.b.c;
            if (list == null || (su0Var = (su0) vt.D(list, i)) == null) {
                return;
            }
            final ky kyVar = this.b;
            final String strG = bb0.g(su0Var, n72.a("cJQ=\n", "GfDcwxZyGpI=\n"), null, 2, null);
            final String strG2 = bb0.g(su0Var, n72.a("DX2dbQ==\n", "YxzwCF8R3HE=\n"), null, 2, null);
            final String strG3 = bb0.g(su0Var, n72.a("vpm0\n", "1fzNE8VZE2o=\n"), null, 2, null);
            String strG4 = bb0.g(su0Var, n72.a("CLsEzoYGFA==\n", "e9hsoelqZ1A=\n"), null, 2, null);
            String strG5 = bb0.g(su0Var, n72.a("LRvIwaCAOsMxGtPR\n", "Xm+9pcXuTqA=\n"), null, 2, null);
            String strG6 = bb0.g(su0Var, n72.a("fJIvIoYj479plDounA==\n", "CPdOQe5Gkdk=\n"), null, 2, null);
            final String strG7 = bb0.g(su0Var, n72.a("z0zZ\n", "rDywnNdWTXU=\n"), null, 2, null);
            this.a.tvCourseId.setText(strG);
            this.a.tvClassName.setText(strG2);
            this.a.tvClassId.setText(strG3);
            this.a.tvSchoolName.setText(strG4);
            this.a.tvStudentCount.setText(strG5);
            this.a.tvTeacherName.setText(strG6);
            gx1 gx1Var = new gx1();
            Context context = this.a.getRoot().getContext();
            rt0.e(context, n72.a("sIPY49cs2IevkoSOlmyF\n", "1+asoLhCrOI=\n"));
            xc xcVarD0 = gx1Var.d0(new oq(), new yy1(e60.a(context, 5)));
            rt0.e(xcVarD0, n72.a("vcRUkHKP1l6knhvQL8A=\n", "ybY1/gHpuSw=\n"));
            com.bumptech.glide.a.u(this.a.getRoot()).t(bb0.g(su0Var, n72.a("OT1O9z3SlcA=\n", "UFAvkFin56w=\n"), null, 2, null)).a((gx1) xcVarD0).q0(this.a.ivClassAvtar);
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: ly
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ky.b.d(kyVar, strG, strG3, strG7, strG2, view);
                }
            });
        }
    }

    public final List d(su0 su0Var) {
        String strG;
        String strG2;
        String strG3;
        String strG4;
        String strG5;
        ArrayList arrayList = new ArrayList();
        ku0 ku0VarA = su0Var.A(n72.a("vwNmJ7Lg7Qa1GHM=\n", "3GsHSdyFgUo=\n"));
        if (ku0VarA != null) {
            for (Object obj : ku0VarA) {
                su0 su0Var2 = obj instanceof su0 ? (su0) obj : null;
                String str = "";
                if (su0Var2 == null || (strG = bb0.g(su0Var2, n72.a("kyZsaSS74jc=\n", "8EcYCGraj1I=\n"), null, 2, null)) == null) {
                    strG = "";
                }
                int iC = su0Var2 != null ? bb0.c(su0Var2, n72.a("JJUJeVdR6ow0jgZ5Vw==\n", "R/pnDTI/nqI=\n")) : -1;
                if (rt0.a(strG, n72.a("wtBP1Bkq\n", "Kn/xM7GhZN4=\n")) && iC == 0) {
                    su0 su0Var3 = new su0();
                    String strA = n72.a("xRaK\n", "pmbji9j2wek=\n");
                    if (su0Var2 == null || (strG2 = bb0.g(su0Var2, n72.a("DBc4\n", "b2dRqdHd7hg=\n"), null, 2, null)) == null) {
                        strG2 = "";
                    }
                    su0Var3.put(strA, strG2);
                    String strA2 = n72.a("ErK6\n", "edfD7Rl8ZVc=\n");
                    if (su0Var2 == null || (strG3 = bb0.g(su0Var2, n72.a("MPha\n", "W50jtJwLLRw=\n"), null, 2, null)) == null) {
                        strG3 = "";
                    }
                    su0Var3.put(strA2, strG3);
                    su0Var3.put(n72.a("rZep0EScVruxlrLA\n", "3uPctCHyItg=\n"), su0Var2 != null ? bb0.g(su0Var2, n72.a("rOpjIj4gLBK88XgyPiAsX6DwYyI=\n", "z4UNVltOWDw=\n"), null, 2, null) : null);
                    su0Var3.put(n72.a("OyhI2/8EXQE2JkvK\n", "WEcmr5pqKS8=\n"), su0Var2 != null ? bb0.g(su0Var2, n72.a("m+j3XR3HFgKW5vRM\n", "+IeZKXipYiw=\n"), null, 2, null) : null);
                    ku0 ku0VarD = su0Var2 != null ? bb0.d(su0Var2, n72.a("2X/NBnbTfv3Zf9YAYNgkt9tkwg==\n", "uhCjchO9CtM=\n")) : null;
                    if (ku0VarD == null || ku0VarD.size() != 0) {
                        Object obj2 = ku0VarD != null ? ku0VarD.get(0) : null;
                        su0 su0Var4 = obj2 instanceof su0 ? (su0) obj2 : null;
                        String strA3 = n72.a("L1k=\n", "Rj3CTFg2hq0=\n");
                        if (su0Var4 == null || (strG4 = bb0.g(su0Var4, n72.a("xT8=\n", "rFtjgb+4E0g=\n"), null, 2, null)) == null) {
                            strG4 = "";
                        }
                        su0Var3.put(strA3, strG4);
                        String strA4 = n72.a("to+7LQ==\n", "2O7WSM4dgH8=\n");
                        if (su0Var4 != null && (strG5 = bb0.g(su0Var4, n72.a("inelbw==\n", "5BbIChnj4t8=\n"), null, 2, null)) != null) {
                            str = strG5;
                        }
                        su0Var3.put(strA4, str);
                        su0Var3.put(n72.a("hoq9NnOdqA==\n", "9enVWRzx2z0=\n"), su0Var4 != null ? bb0.f(su0Var4, n72.a("1JlrlMJYKQ==\n", "p/oD+600WsU=\n"), n72.a("KT65DGBY5F5hR75CKEai\n", "z6IT5M7mA+M=\n")) : null);
                        su0Var3.put(n72.a("+1rlM1dLd77uXPA/TQ==\n", "jz+EUD8uBdg=\n"), su0Var4 != null ? bb0.g(su0Var4, n72.a("/lkk3+jFxeLrXzHT8g==\n", "ijxFvICgt4Q=\n"), null, 2, null) : null);
                        su0Var3.put(n72.a("KDyVzJK22N8=\n", "QVH0q/fDqrM=\n"), su0Var4 != null ? bb0.g(su0Var4, n72.a("5udYRhd7wP0=\n", "j4o5IXIOspE=\n"), null, 2, null) : null);
                    }
                    arrayList.add(su0Var3);
                }
            }
        }
        return arrayList;
    }

    public final void e(String str) {
        if (str == null) {
            this.c = this.b;
        } else {
            this.c = new ArrayList();
            List<su0> list = this.b;
            if (list != null) {
                for (su0 su0Var : list) {
                    if (a82.G(bb0.g(su0Var, n72.a("vL21/A==\n", "0tzYmR2hgUE=\n"), null, 2, null), str, false, 2, null)) {
                        List list2 = this.c;
                        rt0.d(list2, n72.a("+BXKdG5XzR74D9I4LFGME/cT0jg6W4we+Q6LdjtYwFDiGdZ9bl7NBvdO02wnWIIx5BLHYQJd3wSq\nA8l1YFXAGfQBxHlgUs0D4grVdyAa5iPZLul6JFHPBKg=\n", "lmCmGE40rHA=\n"));
                        ((ArrayList) list2).add(su0Var);
                    }
                }
            }
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        rt0.f(bVar, n72.a("EIbcEAT/\n", "eOmwdGGN/kc=\n"));
        bVar.c(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        rt0.f(viewGroup, n72.a("nhzYvF1X\n", "7n2q2TMj0vQ=\n"));
        ItemCourseListBinding itemCourseListBindingInflate = ItemCourseListBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        rt0.e(itemCourseListBindingInflate, n72.a("nEA2ICf1EhPbAH5l\n", "9S5QTEaBdzs=\n"));
        return new b(this, itemCourseListBindingInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        List list = this.c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void h(su0 su0Var) {
        rt0.f(su0Var, n72.a("Gw==\n", "by73Zr6B9ns=\n"));
        this.a = su0Var;
        List listD = d(su0Var);
        this.b = listD;
        this.c = listD;
        notifyDataSetChanged();
    }

    public final void i(a aVar) {
        rt0.f(aVar, n72.a("mT9HU04gHQA=\n", "9VY0JytOeHI=\n"));
        this.d = aVar;
    }
}

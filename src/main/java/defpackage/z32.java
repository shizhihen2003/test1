package defpackage;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.cofbro.qian.R;
import com.cofbro.qian.databinding.ItemRecordSignBinding;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class z32 extends RecyclerView.h {
    public su0 a;
    public final HashMap b = new HashMap();

    public final class a extends RecyclerView.d0 {
        public final ItemRecordSignBinding a;
        public final /* synthetic */ z32 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(z32 z32Var, ItemRecordSignBinding itemRecordSignBinding) {
            super(itemRecordSignBinding.getRoot());
            rt0.f(itemRecordSignBinding, n72.a("K2wE9+MkVw==\n", "SQVqk4pKMEM=\n"));
            this.b = z32Var;
            this.a = itemRecordSignBinding;
        }

        public final void b(int i) {
            ku0 ku0VarD;
            su0 su0Var = this.b.a;
            int iC = su0Var != null ? bb0.c(su0Var, n72.a("YVDjDw==\n", "EjmZasI+BiY=\n")) : 0;
            su0 su0Var2 = this.b.a;
            Object objD = (su0Var2 == null || (ku0VarD = bb0.d(su0Var2, n72.a("4OvLJRjE5g==\n", "ko6oSmqglQ0=\n"))) == null) ? null : vt.D(ku0VarD, (iC - i) - 1);
            su0 su0Var3 = objD instanceof su0 ? (su0) objD : null;
            if (su0Var3 == null) {
                su0Var3 = new su0();
            }
            String strG = bb0.g(su0Var3, n72.a("wo2O\n", "t+TqR17WtY8=\n"), null, 2, null);
            String str = (String) hh.a.d().get(n72.a("n2At\n", "6glJs60DrJY=\n"));
            if (str == null) {
                str = "";
            }
            if (rt0.a(strG, str)) {
                strG = strG + n72.a("sp5oF4+S8AwmFa2w3AM=\n", "krNIP2sqS+Q=\n");
            }
            this.a.tvRecordUsername.setText(n72.a("2AlaQo4=\n", "rWA+eK4MHWk=\n") + strG);
            String strG2 = bb0.g(su0Var3, n72.a("Vx/Oni4a\n", "JGuv6ltpvko=\n"), null, 2, null);
            this.a.tvRecordStatus.setText(strG2);
            c(strG2);
            String strG3 = bb0.g(su0Var3, n72.a("jxp4VeVUObaBEA==\n", "7HUNJ5Yxd9c=\n"), null, 2, null);
            this.a.tvRecordCourseName.setText(strG3);
            String strG4 = bb0.g(su0Var3, n72.a("o7msIA==\n", "19DBRQ0ttZM=\n"), null, 2, null);
            this.a.tvRecordTime.setText(strG4);
            List listD = ik2.d(strG4);
            this.a.tvBookReocrdYear.setText((CharSequence) listD.get(0));
            this.a.tvBookReocrdMonth.setText((CharSequence) listD.get(1));
            this.a.tvBookReocrdDay.setText((CharSequence) listD.get(2));
            int iD = d(strG3);
            this.a.ticketView.setTopicColor(iD);
            this.a.tvBookReocrdDay.setTextColor(iD);
        }

        public final void c(String str) {
            if (rt0.a(str, n72.a("AlLuP8/B\n", "5/Zf13tk5Rw=\n"))) {
                ItemRecordSignBinding itemRecordSignBinding = this.a;
                itemRecordSignBinding.tvRecordStatus.setTextColor(yw.b(itemRecordSignBinding.getRoot().getContext(), R.color.red));
            } else {
                ItemRecordSignBinding itemRecordSignBinding2 = this.a;
                itemRecordSignBinding2.tvRecordStatus.setTextColor(yw.b(itemRecordSignBinding2.getRoot().getContext(), R.color.white));
            }
        }

        public final int d(String str) {
            if (this.b.b.containsKey(str)) {
                Integer num = (Integer) this.b.b.get(str);
                if (num == null) {
                    num = 0;
                }
                return num.intValue();
            }
            tr1 tr1VarA = ur1.a(System.currentTimeMillis());
            int iRgb = Color.rgb(tr1VarA.d(206) + 50, tr1VarA.d(206) + 50, tr1VarA.d(206) + 50);
            this.b.b.put(str, Integer.valueOf(iRgb));
            return iRgb;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        rt0.f(aVar, n72.a("+32PvpNo\n", "kxLj2vYaqEU=\n"));
        aVar.b(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        rt0.f(viewGroup, n72.a("o9Vvbld5\n", "07QdCzkN3KQ=\n"));
        ItemRecordSignBinding itemRecordSignBindingInflate = ItemRecordSignBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        rt0.e(itemRecordSignBindingInflate, n72.a("eurzqhMQTTU9qrvv\n", "E4SVxnJkKB0=\n"));
        return new a(this, itemRecordSignBindingInflate);
    }

    public final void f(su0 su0Var) {
        this.a = su0Var;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        su0 su0Var = this.a;
        if (su0Var != null) {
            return bb0.c(su0Var, n72.a("eK026g==\n", "C8RMjybqFok=\n"));
        }
        return 0;
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.entity.LocalMedia;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class jl1 extends RecyclerView.h {
    public boolean a;
    public ArrayList b = new ArrayList();
    public final h12 c;
    public final Context d;
    public b e;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (jl1.this.e != null) {
                jl1.this.e.b();
            }
        }
    }

    public interface b {
        int a(View view, int i, LocalMedia localMedia);

        void b();

        void c(View view, int i, LocalMedia localMedia);

        void d(View view, int i);
    }

    public jl1(Context context, h12 h12Var) {
        this.c = h12Var;
        this.d = context;
    }

    public ArrayList c() {
        return this.b;
    }

    public final int d(int i) {
        if (i == 1) {
            return R$layout.ps_item_grid_camera;
        }
        if (i == 3) {
            int iA = es0.a(this.d, 4, this.c);
            return iA != 0 ? iA : R$layout.ps_item_grid_video;
        }
        if (i != 4) {
            int iA2 = es0.a(this.d, 3, this.c);
            return iA2 != 0 ? iA2 : R$layout.ps_item_grid_image;
        }
        int iA3 = es0.a(this.d, 5, this.c);
        return iA3 != 0 ? iA3 : R$layout.ps_item_grid_audio;
    }

    public boolean e() {
        return this.b.size() == 0;
    }

    public boolean f() {
        return this.a;
    }

    public void g(int i) {
        notifyItemChanged(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        return this.a ? this.b.size() + 1 : this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemViewType(int i) {
        boolean z = this.a;
        if (z && i == 0) {
            return 1;
        }
        if (z) {
            i--;
        }
        String strR = ((LocalMedia) this.b.get(i)).r();
        if (ol1.j(strR)) {
            return 3;
        }
        return ol1.e(strR) ? 4 : 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(wc wcVar, int i) {
        if (getItemViewType(i) == 1) {
            wcVar.itemView.setOnClickListener(new a());
            return;
        }
        if (this.a) {
            i--;
        }
        wcVar.e((LocalMedia) this.b.get(i), i);
        wcVar.setOnItemClickListener(this.e);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public wc onCreateViewHolder(ViewGroup viewGroup, int i) {
        return wc.g(viewGroup, i, d(i), this.c);
    }

    public void j(ArrayList arrayList) {
        if (arrayList != null) {
            this.b = arrayList;
            notifyDataSetChanged();
        }
    }

    public void k(boolean z) {
        this.a = z;
    }

    public void setOnItemClickListener(b bVar) {
        this.e = bVar;
    }
}

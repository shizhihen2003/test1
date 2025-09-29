package defpackage;

import android.graphics.ColorFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R$color;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.entity.LocalMedia;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class zn1 extends RecyclerView.h {
    public final List a;
    public final boolean b;
    public final h12 c;
    public c d;
    public d e;

    public class a implements View.OnClickListener {
        public final /* synthetic */ e a;
        public final /* synthetic */ LocalMedia b;

        public a(e eVar, LocalMedia localMedia) {
            this.a = eVar;
            this.b = localMedia;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (zn1.this.d != null) {
                zn1.this.d.a(this.a.getAbsoluteAdapterPosition(), this.b, view);
            }
        }
    }

    public class b implements View.OnLongClickListener {
        public final /* synthetic */ e a;

        public b(e eVar) {
            this.a = eVar;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (zn1.this.e == null) {
                return true;
            }
            zn1.this.e.a(this.a, this.a.getAbsoluteAdapterPosition(), view);
            return true;
        }
    }

    public interface c {
        void a(int i, LocalMedia localMedia, View view);
    }

    public interface d {
        void a(RecyclerView.d0 d0Var, int i, View view);
    }

    public class e extends RecyclerView.d0 {
        public ImageView a;
        public ImageView b;
        public ImageView c;
        public View d;

        public e(View view) {
            super(view);
            this.a = (ImageView) view.findViewById(R$id.ivImage);
            this.b = (ImageView) view.findViewById(R$id.ivPlay);
            this.c = (ImageView) view.findViewById(R$id.ivEditor);
            this.d = view.findViewById(R$id.viewBorder);
            e12 e12VarC = zn1.this.c.K0.c();
            if (h82.c(e12VarC.m())) {
                this.c.setImageResource(e12VarC.m());
            }
            if (h82.c(e12VarC.p())) {
                this.d.setBackgroundResource(e12VarC.p());
            }
            int iQ = e12VarC.q();
            if (h82.b(iQ)) {
                view.setLayoutParams(new RelativeLayout.LayoutParams(iQ, iQ));
            }
        }
    }

    public zn1(h12 h12Var, boolean z) {
        this.c = h12Var;
        this.b = z;
        this.a = new ArrayList(h12Var.h());
        for (int i = 0; i < this.a.size(); i++) {
            LocalMedia localMedia = (LocalMedia) this.a.get(i);
            localMedia.f0(false);
            localMedia.P(false);
        }
    }

    public void e(LocalMedia localMedia) {
        int i = i();
        if (i != -1) {
            ((LocalMedia) this.a.get(i)).P(false);
            notifyItemChanged(i);
        }
        if (!this.b || !this.a.contains(localMedia)) {
            localMedia.P(true);
            this.a.add(localMedia);
            notifyItemChanged(this.a.size() - 1);
        } else {
            int iG = g(localMedia);
            LocalMedia localMedia2 = (LocalMedia) this.a.get(iG);
            localMedia2.f0(false);
            localMedia2.P(true);
            notifyItemChanged(iG);
        }
    }

    public void f() {
        this.a.clear();
    }

    public final int g(LocalMedia localMedia) {
        for (int i = 0; i < this.a.size(); i++) {
            LocalMedia localMedia2 = (LocalMedia) this.a.get(i);
            if (TextUtils.equals(localMedia2.v(), localMedia.v()) || localMedia2.q() == localMedia.q()) {
                return i;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        return this.a.size();
    }

    public List h() {
        return this.a;
    }

    public int i() {
        for (int i = 0; i < this.a.size(); i++) {
            if (((LocalMedia) this.a.get(i)).C()) {
                return i;
            }
        }
        return -1;
    }

    public void j(LocalMedia localMedia) {
        int i = i();
        if (i != -1) {
            ((LocalMedia) this.a.get(i)).P(false);
            notifyItemChanged(i);
        }
        int iG = g(localMedia);
        if (iG != -1) {
            ((LocalMedia) this.a.get(iG)).P(true);
            notifyItemChanged(iG);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(e eVar, int i) {
        LocalMedia localMedia = (LocalMedia) this.a.get(i);
        ColorFilter colorFilterG = h82.g(eVar.itemView.getContext(), localMedia.G() ? R$color.ps_color_half_white : R$color.ps_color_transparent);
        if (localMedia.C() && localMedia.G()) {
            eVar.d.setVisibility(0);
        } else {
            eVar.d.setVisibility(localMedia.C() ? 0 : 8);
        }
        String strV = localMedia.v();
        if (!localMedia.F() || TextUtils.isEmpty(localMedia.l())) {
            eVar.c.setVisibility(8);
        } else {
            strV = localMedia.l();
            eVar.c.setVisibility(0);
        }
        eVar.a.setColorFilter(colorFilterG);
        yp0 yp0Var = this.c.L0;
        if (yp0Var != null) {
            yp0Var.f(eVar.itemView.getContext(), strV, eVar.a);
        }
        eVar.b.setVisibility(ol1.j(localMedia.r()) ? 0 : 8);
        eVar.itemView.setOnClickListener(new a(eVar, localMedia));
        eVar.itemView.setOnLongClickListener(new b(eVar));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public e onCreateViewHolder(ViewGroup viewGroup, int i) {
        int iA = es0.a(viewGroup.getContext(), 9, this.c);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (iA == 0) {
            iA = R$layout.ps_preview_gallery_item;
        }
        return new e(layoutInflaterFrom.inflate(iA, viewGroup, false));
    }

    public void m(LocalMedia localMedia) {
        int iG = g(localMedia);
        if (iG != -1) {
            if (this.b) {
                ((LocalMedia) this.a.get(iG)).f0(true);
                notifyItemChanged(iG);
            } else {
                this.a.remove(iG);
                notifyItemRemoved(iG);
            }
        }
    }

    public void setItemClickListener(c cVar) {
        this.d = cVar;
    }

    public void setItemLongClickListener(d dVar) {
        this.e = dVar;
    }
}

package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R$color;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.entity.LocalMedia;
import defpackage.jl1;

/* loaded from: classes2.dex */
public abstract class wc extends RecyclerView.d0 {
    public ImageView a;
    public TextView b;
    public View c;
    public Context d;
    public h12 e;
    public boolean f;
    public boolean g;
    public ColorFilter i;
    public ColorFilter j;
    public ColorFilter m;
    public jl1.b n;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            wc.this.c.performClick();
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ LocalMedia a;
        public final /* synthetic */ int b;

        public b(LocalMedia localMedia, int i) {
            this.a = localMedia;
            this.b = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iA;
            if (this.a.H() || wc.this.n == null || (iA = wc.this.n.a(wc.this.b, this.b, this.a)) == -1) {
                return;
            }
            if (iA == 0) {
                h12 h12Var = wc.this.e;
                if (h12Var.A0) {
                    h12Var.getClass();
                    q4.b(wc.this.a);
                }
            } else if (iA == 1) {
                h12 h12Var2 = wc.this.e;
                if (h12Var2.A0) {
                    h12Var2.getClass();
                }
            }
            wc wcVar = wc.this;
            wcVar.k(wcVar.h(this.a));
        }
    }

    public class c implements View.OnLongClickListener {
        public final /* synthetic */ int a;

        public c(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (wc.this.n == null) {
                return false;
            }
            wc.this.n.d(view, this.a);
            return false;
        }
    }

    public class d implements View.OnClickListener {
        public final /* synthetic */ LocalMedia a;
        public final /* synthetic */ int b;

        public d(LocalMedia localMedia, int i) {
            this.a = localMedia;
            this.b = i;
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
        
            if (r4.j != 1) goto L26;
         */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
        @Override // android.view.View.OnClickListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onClick(android.view.View r4) {
            /*
                r3 = this;
                com.luck.picture.lib.entity.LocalMedia r4 = r3.a
                boolean r4 = r4.H()
                if (r4 != 0) goto L78
                wc r4 = defpackage.wc.this
                jl1$b r4 = defpackage.wc.b(r4)
                if (r4 != 0) goto L11
                goto L78
            L11:
                com.luck.picture.lib.entity.LocalMedia r4 = r3.a
                java.lang.String r4 = r4.r()
                boolean r4 = defpackage.ol1.i(r4)
                if (r4 == 0) goto L25
                wc r4 = defpackage.wc.this
                h12 r4 = r4.e
                boolean r4 = r4.H
                if (r4 != 0) goto L67
            L25:
                wc r4 = defpackage.wc.this
                h12 r4 = r4.e
                boolean r4 = r4.c
                if (r4 != 0) goto L67
                com.luck.picture.lib.entity.LocalMedia r4 = r3.a
                java.lang.String r4 = r4.r()
                boolean r4 = defpackage.ol1.j(r4)
                r0 = 1
                if (r4 == 0) goto L46
                wc r4 = defpackage.wc.this
                h12 r4 = r4.e
                boolean r1 = r4.I
                if (r1 != 0) goto L67
                int r4 = r4.j
                if (r4 == r0) goto L67
            L46:
                com.luck.picture.lib.entity.LocalMedia r4 = r3.a
                java.lang.String r4 = r4.r()
                boolean r4 = defpackage.ol1.e(r4)
                if (r4 == 0) goto L5f
                wc r4 = defpackage.wc.this
                h12 r4 = r4.e
                boolean r1 = r4.J
                if (r1 != 0) goto L67
                int r4 = r4.j
                if (r4 != r0) goto L5f
                goto L67
            L5f:
                wc r4 = defpackage.wc.this
                android.view.View r4 = r4.c
                r4.performClick()
                goto L78
            L67:
                wc r4 = defpackage.wc.this
                jl1$b r4 = defpackage.wc.b(r4)
                wc r0 = defpackage.wc.this
                android.widget.TextView r0 = r0.b
                int r1 = r3.b
                com.luck.picture.lib.entity.LocalMedia r2 = r3.a
                r4.c(r0, r1, r2)
            L78:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: wc.d.onClick(android.view.View):void");
        }
    }

    public wc(View view) {
        super(view);
    }

    public static wc g(ViewGroup viewGroup, int i, int i2, h12 h12Var) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i2, viewGroup, false);
        return i != 1 ? i != 3 ? i != 4 ? new dr0(viewInflate, h12Var) : new ea(viewInflate, h12Var) : new pl2(viewInflate, h12Var) : new ao(viewInflate);
    }

    public void e(LocalMedia localMedia, int i) {
        localMedia.q = getAbsoluteAdapterPosition();
        k(h(localMedia));
        if (this.f) {
            j(localMedia);
        }
        if (this.g && this.e.g0) {
            f(localMedia);
        }
        String strV = localMedia.v();
        if (localMedia.F()) {
            strV = localMedia.l();
        }
        i(strV);
        this.b.setOnClickListener(new a());
        this.c.setOnClickListener(new b(localMedia, i));
        this.itemView.setOnLongClickListener(new c(i));
        this.itemView.setOnClickListener(new d(localMedia, i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005c, code lost:
    
        if (defpackage.ol1.i(r5.r()) == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0076, code lost:
    
        if (defpackage.ol1.j(r5.r()) == false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(com.luck.picture.lib.entity.LocalMedia r5) {
        /*
            r4 = this;
            h12 r0 = r4.e
            int r0 = r0.g()
            if (r0 <= 0) goto L83
            h12 r0 = r4.e
            java.util.ArrayList r0 = r0.h()
            boolean r0 = r0.contains(r5)
            if (r0 != 0) goto L83
            h12 r0 = r4.e
            boolean r1 = r0.P
            r2 = 2147483647(0x7fffffff, float:NaN)
            r3 = 1
            if (r1 == 0) goto L34
            int r1 = r0.j
            if (r1 != r3) goto L29
            int r0 = r0.g()
            if (r0 != r2) goto L83
            goto L78
        L29:
            int r0 = r0.g()
            h12 r1 = r4.e
            int r1 = r1.k
            if (r0 != r1) goto L83
            goto L78
        L34:
            java.lang.String r0 = r0.f()
            boolean r0 = defpackage.ol1.j(r0)
            if (r0 == 0) goto L5f
            h12 r0 = r4.e
            int r1 = r0.j
            if (r1 != r3) goto L45
            goto L4e
        L45:
            int r1 = r0.m
            if (r1 <= 0) goto L4b
        L49:
            r2 = r1
            goto L4e
        L4b:
            int r1 = r0.k
            goto L49
        L4e:
            int r0 = r0.g()
            if (r0 == r2) goto L78
            java.lang.String r0 = r5.r()
            boolean r0 = defpackage.ol1.i(r0)
            if (r0 == 0) goto L83
            goto L78
        L5f:
            h12 r0 = r4.e
            int r1 = r0.j
            if (r1 != r3) goto L66
            goto L68
        L66:
            int r2 = r0.k
        L68:
            int r0 = r0.g()
            if (r0 == r2) goto L78
            java.lang.String r0 = r5.r()
            boolean r0 = defpackage.ol1.j(r0)
            if (r0 == 0) goto L83
        L78:
            android.widget.ImageView r0 = r4.a
            android.graphics.ColorFilter r1 = r4.m
            r0.setColorFilter(r1)
            r5.i0(r3)
            goto L87
        L83:
            r0 = 0
            r5.i0(r0)
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc.f(com.luck.picture.lib.entity.LocalMedia):void");
    }

    public final boolean h(LocalMedia localMedia) {
        LocalMedia localMediaG;
        boolean zContains = this.e.h().contains(localMedia);
        if (zContains && (localMediaG = localMedia.g()) != null && localMediaG.F()) {
            localMedia.a0(localMediaG.l());
            localMedia.Z(!TextUtils.isEmpty(localMediaG.l()));
            localMedia.d0(localMediaG.F());
        }
        return zContains;
    }

    public void i(String str) {
        yp0 yp0Var = this.e.L0;
        if (yp0Var != null) {
            yp0Var.f(this.a.getContext(), str, this.a);
        }
    }

    public final void j(LocalMedia localMedia) {
        this.b.setText("");
        for (int i = 0; i < this.e.g(); i++) {
            LocalMedia localMedia2 = (LocalMedia) this.e.h().get(i);
            if (TextUtils.equals(localMedia2.v(), localMedia.v()) || localMedia2.q() == localMedia.q()) {
                localMedia.k0(localMedia2.s());
                localMedia2.p0(localMedia.w());
                this.b.setText(lk2.g(Integer.valueOf(localMedia.s())));
            }
        }
    }

    public final void k(boolean z) {
        if (this.b.isSelected() != z) {
            this.b.setSelected(z);
        }
        if (this.e.c) {
            this.a.setColorFilter(this.i);
        } else {
            this.a.setColorFilter(z ? this.j : this.i);
        }
    }

    public void setOnItemClickListener(jl1.b bVar) {
        this.n = bVar;
    }

    public wc(View view, h12 h12Var) {
        int i;
        super(view);
        this.e = h12Var;
        Context context = view.getContext();
        this.d = context;
        this.i = h82.g(context, R$color.ps_color_20);
        this.j = h82.g(this.d, R$color.ps_color_80);
        this.m = h82.g(this.d, R$color.ps_color_half_white);
        e12 e12VarC = this.e.K0.c();
        this.f = e12VarC.a0();
        this.a = (ImageView) view.findViewById(R$id.ivPicture);
        this.b = (TextView) view.findViewById(R$id.tvCheck);
        this.c = view.findViewById(R$id.btnCheck);
        boolean z = true;
        if (h12Var.j == 1 && h12Var.c) {
            this.b.setVisibility(8);
            this.c.setVisibility(8);
        } else {
            this.b.setVisibility(0);
            this.c.setVisibility(0);
        }
        if (h12Var.c || ((i = h12Var.j) != 1 && i != 2)) {
            z = false;
        }
        this.g = z;
        int iU = e12VarC.u();
        if (h82.b(iU)) {
            this.b.setTextSize(iU);
        }
        int iT = e12VarC.t();
        if (h82.c(iT)) {
            this.b.setTextColor(iT);
        }
        int I = e12VarC.I();
        if (h82.c(I)) {
            this.b.setBackgroundResource(I);
        }
        int[] iArrS = e12VarC.s();
        if (h82.a(iArrS)) {
            if (this.b.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) this.b.getLayoutParams()).removeRule(21);
                for (int i2 : iArrS) {
                    ((RelativeLayout.LayoutParams) this.b.getLayoutParams()).addRule(i2);
                }
            }
            if (this.c.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) this.c.getLayoutParams()).removeRule(21);
                for (int i3 : iArrS) {
                    ((RelativeLayout.LayoutParams) this.c.getLayoutParams()).addRule(i3);
                }
            }
            int iR = e12VarC.r();
            if (h82.b(iR)) {
                ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
                layoutParams.width = iR;
                layoutParams.height = iR;
            }
        }
    }
}

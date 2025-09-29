package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.entity.LocalMedia;
import defpackage.uc;

/* loaded from: classes2.dex */
public class ho1 extends uc {
    public ImageView i;
    public ProgressBar j;
    public View m;
    public boolean n;
    public final eh1 p;

    public class a implements xh1 {
        public a() {
        }

        @Override // defpackage.xh1
        public void a(View view, float f, float f2) {
            uc.a aVar = ho1.this.g;
            if (aVar != null) {
                aVar.onBackPressed();
            }
        }
    }

    public class b implements View.OnLongClickListener {
        public final /* synthetic */ LocalMedia a;

        public b(LocalMedia localMedia) {
            this.a = localMedia;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            uc.a aVar = ho1.this.g;
            if (aVar == null) {
                return false;
            }
            aVar.a(this.a);
            return false;
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ho1 ho1Var = ho1.this;
            if (ho1Var.e.F0) {
                ho1Var.s();
            } else {
                ho1Var.x();
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ho1 ho1Var = ho1.this;
            if (ho1Var.e.F0) {
                ho1Var.s();
                return;
            }
            uc.a aVar = ho1Var.g;
            if (aVar != null) {
                aVar.onBackPressed();
            }
        }
    }

    public class e implements eh1 {
        public e() {
        }

        @Override // defpackage.eh1
        public void a() {
            ho1.this.w();
        }

        @Override // defpackage.eh1
        public void b() {
            ho1.this.v();
        }

        @Override // defpackage.eh1
        public void c() {
            ho1.this.v();
        }
    }

    public ho1(View view) {
        super(view);
        this.n = false;
        this.p = new e();
        this.i = (ImageView) view.findViewById(R$id.iv_play_video);
        this.j = (ProgressBar) view.findViewById(R$id.progress);
        this.i.setVisibility(this.e.L ? 8 : 0);
        h12 h12Var = this.e;
        if (h12Var.O0 == null) {
            h12Var.O0 = new u91();
        }
        View viewC = this.e.O0.c(view.getContext());
        this.m = viewC;
        if (viewC == null) {
            throw new NullPointerException("onCreateVideoPlayer cannot be empty,Please implement " + nl2.class);
        }
        if (viewC.getLayoutParams() == null) {
            this.m.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.indexOfChild(this.m) != -1) {
            viewGroup.removeView(this.m);
        }
        viewGroup.addView(this.m, 0);
        this.m.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        this.j.setVisibility(8);
        this.i.setVisibility(8);
        this.f.setVisibility(8);
        this.m.setVisibility(0);
    }

    @Override // defpackage.uc
    public void b(LocalMedia localMedia, int i) {
        super.b(localMedia, i);
        o(localMedia);
        this.i.setOnClickListener(new c());
        this.itemView.setOnClickListener(new d());
    }

    @Override // defpackage.uc
    public void c(View view) {
    }

    @Override // defpackage.uc
    public boolean f() {
        nl2 nl2Var = this.e.O0;
        return nl2Var != null && nl2Var.h(this.m);
    }

    @Override // defpackage.uc
    public void g(LocalMedia localMedia, int i, int i2) {
        if (this.e.L0 != null) {
            String strE = localMedia.e();
            if (i == -1 && i2 == -1) {
                this.e.L0.b(this.itemView.getContext(), strE, this.f);
            } else {
                this.e.L0.e(this.itemView.getContext(), this.f, strE, i, i2);
            }
        }
    }

    @Override // defpackage.uc
    public void h() {
        this.f.setOnViewTapListener(new a());
    }

    @Override // defpackage.uc
    public void i(LocalMedia localMedia) {
        this.f.setOnLongClickListener(new b(localMedia));
    }

    @Override // defpackage.uc
    public void j() {
        nl2 nl2Var = this.e.O0;
        if (nl2Var != null) {
            nl2Var.d(this.m);
            this.e.O0.addPlayListener(this.p);
        }
    }

    @Override // defpackage.uc
    public void k() {
        nl2 nl2Var = this.e.O0;
        if (nl2Var != null) {
            nl2Var.a(this.m);
            this.e.O0.removePlayListener(this.p);
        }
        v();
    }

    @Override // defpackage.uc
    public void l() {
        nl2 nl2Var = this.e.O0;
        if (nl2Var != null) {
            nl2Var.removePlayListener(this.p);
            this.e.O0.g(this.m);
        }
    }

    @Override // defpackage.uc
    public void m() {
        if (f()) {
            t();
        } else {
            u();
        }
    }

    @Override // defpackage.uc
    public void o(LocalMedia localMedia) {
        super.o(localMedia);
        if (this.e.L || this.a >= this.b) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.m.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = this.a;
            layoutParams2.height = this.c;
            layoutParams2.gravity = 17;
            return;
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams3.width = this.a;
            layoutParams3.height = this.c;
            layoutParams3.addRule(13);
            return;
        }
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams4.width = this.a;
            layoutParams4.height = this.c;
            layoutParams4.gravity = 17;
            return;
        }
        if (layoutParams instanceof ConstraintLayout.b) {
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
            ((ViewGroup.MarginLayoutParams) bVar).width = this.a;
            ((ViewGroup.MarginLayoutParams) bVar).height = this.c;
            bVar.i = 0;
            bVar.l = 0;
        }
    }

    public final void s() {
        if (!this.n) {
            x();
        } else if (f()) {
            t();
        } else {
            u();
        }
    }

    public void t() {
        this.i.setVisibility(0);
        nl2 nl2Var = this.e.O0;
        if (nl2Var != null) {
            nl2Var.f(this.m);
        }
    }

    public final void u() {
        this.i.setVisibility(8);
        nl2 nl2Var = this.e.O0;
        if (nl2Var != null) {
            nl2Var.e(this.m);
        }
    }

    public final void v() {
        this.n = false;
        this.i.setVisibility(0);
        this.j.setVisibility(8);
        this.f.setVisibility(0);
        this.m.setVisibility(8);
        uc.a aVar = this.g;
        if (aVar != null) {
            aVar.b(null);
        }
    }

    public void x() {
        h12 h12Var = this.e;
        if (h12Var.J0) {
            pt0.a(this.itemView.getContext(), this.d.e());
            return;
        }
        if (this.m == null) {
            throw new NullPointerException("VideoPlayer cannot be empty,Please implement " + nl2.class);
        }
        if (h12Var.O0 != null) {
            this.j.setVisibility(0);
            this.i.setVisibility(8);
            this.g.b(this.d.o());
            this.n = true;
            this.e.O0.b(this.m, this.d);
        }
    }
}

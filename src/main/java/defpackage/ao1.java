package defpackage;

import android.view.View;
import com.luck.picture.lib.entity.LocalMedia;
import defpackage.uc;

/* loaded from: classes2.dex */
public class ao1 extends uc {

    public class a implements xh1 {
        public a() {
        }

        @Override // defpackage.xh1
        public void a(View view, float f, float f2) {
            uc.a aVar = ao1.this.g;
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
            uc.a aVar = ao1.this.g;
            if (aVar == null) {
                return false;
            }
            aVar.a(this.a);
            return false;
        }
    }

    public ao1(View view) {
        super(view);
    }

    @Override // defpackage.uc
    public void c(View view) {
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
}

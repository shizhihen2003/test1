package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.photoview.PhotoView;

/* loaded from: classes2.dex */
public abstract class uc extends RecyclerView.d0 {
    public final int a;
    public final int b;
    public final int c;
    public LocalMedia d;
    public final h12 e;
    public PhotoView f;
    public a g;

    public interface a {
        void a(LocalMedia localMedia);

        void b(String str);

        void onBackPressed();
    }

    public uc(View view) {
        super(view);
        this.e = i12.c().d();
        this.a = g20.e(view.getContext());
        this.b = g20.g(view.getContext());
        this.c = g20.d(view.getContext());
        this.f = (PhotoView) view.findViewById(R$id.preview_image);
        c(view);
    }

    public static uc d(ViewGroup viewGroup, int i, int i2) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i2, viewGroup, false);
        return i == 2 ? new ho1(viewInflate) : i == 3 ? new xn1(viewInflate) : new ao1(viewInflate);
    }

    public void b(LocalMedia localMedia, int i) {
        this.d = localMedia;
        int[] iArrE = e(localMedia);
        int[] iArrB = je.b(iArrE[0], iArrE[1]);
        g(localMedia, iArrB[0], iArrB[1]);
        o(localMedia);
        n(localMedia);
        h();
        i(localMedia);
    }

    public abstract void c(View view);

    public int[] e(LocalMedia localMedia) {
        return (!localMedia.E() || localMedia.j() <= 0 || localMedia.i() <= 0) ? new int[]{localMedia.B(), localMedia.p()} : new int[]{localMedia.j(), localMedia.i()};
    }

    public boolean f() {
        return false;
    }

    public abstract void g(LocalMedia localMedia, int i, int i2);

    public abstract void h();

    public abstract void i(LocalMedia localMedia);

    public void j() {
    }

    public void k() {
    }

    public void l() {
    }

    public void m() {
    }

    public void n(LocalMedia localMedia) {
        if (aa1.n(localMedia.B(), localMedia.p())) {
            this.f.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else {
            this.f.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
    }

    public void o(LocalMedia localMedia) {
        if (this.e.L || this.a >= this.b || localMedia.B() <= 0 || localMedia.p() <= 0) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        layoutParams.width = this.a;
        layoutParams.height = this.c;
        layoutParams.gravity = 17;
    }

    public void setOnPreviewEventListener(a aVar) {
        this.g = aVar;
    }
}

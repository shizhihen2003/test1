package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.R$style;
import com.luck.picture.lib.decoration.WrapContentLinearLayoutManager;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import java.util.List;

/* loaded from: classes2.dex */
public class s3 extends PopupWindow {
    public final Context a;
    public View b;
    public RecyclerView c;
    public boolean d = false;
    public int e;
    public cl1 f;
    public h12 g;
    public d h;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            s3.this.dismiss();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (k02.b()) {
                s3.this.dismiss();
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s3.super.dismiss();
            s3.this.d = false;
        }
    }

    public interface d {
        void a();

        void b();
    }

    public s3(Context context, h12 h12Var) {
        this.a = context;
        this.g = h12Var;
        setContentView(LayoutInflater.from(context).inflate(R$layout.ps_window_folder, (ViewGroup) null));
        setWidth(-1);
        setHeight(-2);
        setAnimationStyle(R$style.PictureThemeWindowStyle);
        setFocusable(true);
        setOutsideTouchable(true);
        update();
        j();
    }

    public static s3 d(Context context, h12 h12Var) {
        return new s3(context, h12Var);
    }

    public void c(List list) {
        this.f.d(list);
        this.f.notifyDataSetChanged();
        this.c.getLayoutParams().height = list.size() > 8 ? this.e : -2;
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        if (this.d) {
            return;
        }
        this.b.setAlpha(0.0f);
        d dVar = this.h;
        if (dVar != null) {
            dVar.b();
        }
        this.d = true;
        this.b.post(new c());
    }

    public void e() {
        List listE = this.f.e();
        for (int i = 0; i < listE.size(); i++) {
            LocalMediaFolder localMediaFolder = (LocalMediaFolder) listE.get(i);
            localMediaFolder.s(false);
            this.f.notifyItemChanged(i);
            for (int i2 = 0; i2 < this.g.g(); i2++) {
                if (TextUtils.equals(localMediaFolder.g(), ((LocalMedia) this.g.h().get(i2)).u()) || localMediaFolder.b() == -1) {
                    localMediaFolder.s(true);
                    this.f.notifyItemChanged(i);
                    break;
                }
            }
        }
    }

    public List f() {
        return this.f.e();
    }

    public int g() {
        if (i() > 0) {
            return h(0).h();
        }
        return 0;
    }

    public LocalMediaFolder h(int i) {
        if (this.f.e().size() <= 0 || i >= this.f.e().size()) {
            return null;
        }
        return (LocalMediaFolder) this.f.e().get(i);
    }

    public int i() {
        return this.f.e().size();
    }

    public final void j() {
        this.e = (int) (g20.g(this.a) * 0.6d);
        this.c = (RecyclerView) getContentView().findViewById(R$id.folder_list);
        this.b = getContentView().findViewById(R$id.rootViewBg);
        this.c.setLayoutManager(new WrapContentLinearLayoutManager(this.a));
        cl1 cl1Var = new cl1(this.g);
        this.f = cl1Var;
        this.c.setAdapter(cl1Var);
        this.b.setOnClickListener(new a());
        getContentView().findViewById(R$id.rootView).setOnClickListener(new b());
    }

    public void setOnIBridgeAlbumWidget(ig1 ig1Var) {
        this.f.setOnIBridgeAlbumWidget(ig1Var);
    }

    public void setOnPopupWindowStatusListener(d dVar) {
        this.h = dVar;
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        if (f() == null || f().size() == 0) {
            return;
        }
        if (k02.c()) {
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            showAtLocation(view, 0, 0, iArr[1] + view.getHeight());
        } else {
            super.showAsDropDown(view);
        }
        this.d = false;
        d dVar = this.h;
        if (dVar != null) {
            dVar.a();
        }
        this.b.animate().alpha(1.0f).setDuration(250L).setStartDelay(250L).start();
        e();
    }
}

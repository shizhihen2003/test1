package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R$drawable;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.R$string;
import com.luck.picture.lib.entity.LocalMediaFolder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class cl1 extends RecyclerView.h {
    public List a;
    public final h12 b;
    public ig1 c;

    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;
        public final /* synthetic */ LocalMediaFolder b;

        public a(int i, LocalMediaFolder localMediaFolder) {
            this.a = i;
            this.b = localMediaFolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (cl1.this.c == null) {
                return;
            }
            cl1.this.c.a(this.a, this.b);
        }
    }

    public class b extends RecyclerView.d0 {
        public ImageView a;
        public TextView b;
        public TextView c;

        public b(View view) {
            super(view);
            this.a = (ImageView) view.findViewById(R$id.first_image);
            this.b = (TextView) view.findViewById(R$id.tv_folder_name);
            this.c = (TextView) view.findViewById(R$id.tv_select_tag);
            t3 t3VarA = cl1.this.b.K0.a();
            int iA = t3VarA.a();
            if (iA != 0) {
                view.setBackgroundResource(iA);
            }
            int iB = t3VarA.b();
            if (iB != 0) {
                this.c.setBackgroundResource(iB);
            }
            int iC = t3VarA.c();
            if (iC != 0) {
                this.b.setTextColor(iC);
            }
            int iD = t3VarA.d();
            if (iD > 0) {
                this.b.setTextSize(iD);
            }
        }
    }

    public cl1(h12 h12Var) {
        this.b = h12Var;
    }

    public void d(List list) {
        this.a = new ArrayList(list);
    }

    public List e() {
        List list = this.a;
        return list != null ? list : new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        LocalMediaFolder localMediaFolder = (LocalMediaFolder) this.a.get(i);
        String strG = localMediaFolder.g();
        int iH = localMediaFolder.h();
        String strE = localMediaFolder.e();
        boolean z = false;
        bVar.c.setVisibility(localMediaFolder.j() ? 0 : 4);
        LocalMediaFolder localMediaFolder2 = this.b.R0;
        View view = bVar.itemView;
        if (localMediaFolder2 != null && localMediaFolder.b() == localMediaFolder2.b()) {
            z = true;
        }
        view.setSelected(z);
        if (ol1.e(localMediaFolder.f())) {
            bVar.a.setImageResource(R$drawable.ps_audio_placeholder);
        } else {
            yp0 yp0Var = this.b.L0;
            if (yp0Var != null) {
                yp0Var.d(bVar.itemView.getContext(), strE, bVar.a);
            }
        }
        bVar.b.setText(bVar.itemView.getContext().getString(R$string.ps_camera_roll_num, strG, Integer.valueOf(iH)));
        bVar.itemView.setOnClickListener(new a(i, localMediaFolder));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        int iA = es0.a(viewGroup.getContext(), 6, this.b);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (iA == 0) {
            iA = R$layout.ps_album_folder_item;
        }
        return new b(layoutInflaterFrom.inflate(iA, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        return this.a.size();
    }

    public void setOnIBridgeAlbumWidget(ig1 ig1Var) {
        this.c = ig1Var;
    }
}

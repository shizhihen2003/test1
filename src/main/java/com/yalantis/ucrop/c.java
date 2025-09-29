package com.yalantis.ucrop;

import android.graphics.ColorFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.me;
import defpackage.ne;
import defpackage.yw;
import java.util.List;

/* loaded from: classes2.dex */
public class c extends RecyclerView.h {
    public final List a;
    public int b;
    public b c;

    public class a implements View.OnClickListener {
        public final /* synthetic */ C0089c a;

        public a(C0089c c0089c) {
            this.a = c0089c;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (c.this.c != null) {
                c.this.c.a(this.a.getAbsoluteAdapterPosition(), view);
            }
        }
    }

    public interface b {
        void a(int i, View view);
    }

    /* renamed from: com.yalantis.ucrop.c$c, reason: collision with other inner class name */
    public static class C0089c extends RecyclerView.d0 {
        public ImageView a;
        public View b;

        public C0089c(View view) {
            super(view);
            this.a = (ImageView) view.findViewById(R$id.iv_photo);
            this.b = view.findViewById(R$id.view_current_select);
        }
    }

    public c(List list) {
        this.a = list;
    }

    public int c() {
        return this.b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C0089c c0089c, int i) {
        ColorFilter colorFilterA;
        if (this.b == i) {
            c0089c.b.setVisibility(0);
            colorFilterA = me.a(yw.b(c0089c.itemView.getContext(), R$color.ucrop_color_80), ne.SRC_ATOP);
        } else {
            colorFilterA = me.a(yw.b(c0089c.itemView.getContext(), R$color.ucrop_color_20), ne.SRC_ATOP);
            c0089c.b.setVisibility(8);
        }
        c0089c.a.setColorFilter(colorFilterA);
        c0089c.itemView.setOnClickListener(new a(c0089c));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public C0089c onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C0089c(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ucrop_gallery_adapter_item, viewGroup, false));
    }

    public void f(int i) {
        this.b = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        List list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public void setOnItemClickListener(b bVar) {
        this.c = bVar;
    }
}

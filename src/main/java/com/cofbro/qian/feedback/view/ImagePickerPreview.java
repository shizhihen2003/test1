package com.cofbro.qian.feedback.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.cofbro.qian.R;
import com.cofbro.qian.feedback.view.ImagePickerPreview;
import com.luck.picture.lib.R$color;
import com.luck.picture.lib.entity.LocalMedia;
import defpackage.ah1;
import defpackage.c9;
import defpackage.f12;
import defpackage.gj2;
import defpackage.hv;
import defpackage.n72;
import defpackage.nt;
import defpackage.qh1;
import defpackage.qj0;
import defpackage.rt0;
import defpackage.sl1;
import defpackage.sz1;
import defpackage.tg1;
import defpackage.tl1;
import defpackage.v61;
import defpackage.wg1;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes.dex */
public final class ImagePickerPreview extends LinearLayout {
    public b a;
    public ArrayList b;
    public static final String d = n72.a("PO7j8BYA6LUe5vDHATX3vxD0\n", "dYOCl3NQgdY=\n");
    public static final String e = n72.a("FqPUC2W57gkbmdwKXrLu\n", "cMaxbzrbj2o=\n");
    public static final a c = new a(null);

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b extends LinkedList {
        public final int a;

        public b(int i) {
            this.a = i;
        }

        @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
        public boolean add(Object obj) {
            if (e()) {
                return false;
            }
            return super.add(obj);
        }

        public /* bridge */ int d() {
            return super.size();
        }

        public final boolean e() {
            return size() >= this.a;
        }

        public /* bridge */ Object g(int i) {
            return super.remove(i);
        }

        @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public final /* bridge */ Object remove(int i) {
            return g(i);
        }

        @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
        public final /* bridge */ int size() {
            return d();
        }
    }

    public static final class c implements ah1 {
        public final /* synthetic */ wg1 a;

        public c(wg1 wg1Var) {
            this.a = wg1Var;
        }

        @Override // defpackage.ah1
        public void a(String str, File file) {
            wg1 wg1Var = this.a;
            if (wg1Var != null) {
                wg1Var.a(str, file != null ? file.getAbsolutePath() : null);
            }
        }

        @Override // defpackage.ah1
        public void onError(String str, Throwable th) {
            wg1 wg1Var = this.a;
            if (wg1Var != null) {
                wg1Var.a(str, null);
            }
        }

        @Override // defpackage.ah1
        public void onStart() {
        }
    }

    public static final class d implements qh1 {
        public d() {
        }

        @Override // defpackage.qh1
        public void a() {
            ImagePickerPreview.q(ImagePickerPreview.this, false, 1, null);
        }

        @Override // defpackage.qh1
        public void b(ArrayList arrayList) {
            if (arrayList != null) {
                ImagePickerPreview imagePickerPreview = ImagePickerPreview.this;
                int i = 0;
                for (Object obj : arrayList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        nt.o();
                    }
                    LocalMedia localMedia = (LocalMedia) obj;
                    imagePickerPreview.getLocalCompressArray().add(localMedia.h());
                    LocalMedia localMedia2 = new LocalMedia();
                    localMedia2.o0(localMedia.v());
                    localMedia2.R(localMedia.h());
                    imagePickerPreview.a.add(localMedia2);
                    i = i2;
                }
            }
            ImagePickerPreview.q(ImagePickerPreview.this, false, 1, null);
        }
    }

    public static final class e implements tg1 {
        public e() {
        }

        @Override // defpackage.tg1
        public boolean a(Context context, LocalMedia localMedia) {
            return true;
        }

        @Override // defpackage.tg1
        public void b(int i) {
            ImagePickerPreview.this.o(i);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImagePickerPreview(Context context) {
        this(context, null, 0, 6, null);
        rt0.f(context, n72.a("CZHtnMZ5FQ==\n", "av6D6KMBYXQ=\n"));
    }

    public static final void i(ImagePickerPreview imagePickerPreview, View view) {
        rt0.f(imagePickerPreview, n72.a("hX0IFzWg\n", "8RVhZBGQDz0=\n"));
        Context context = imagePickerPreview.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        tl1.a(activity).e(f12.c()).e(new gj2() { // from class: jq0
            @Override // defpackage.gj2
            public final void a(Context context2, String str, String str2, wg1 wg1Var) {
                ImagePickerPreview.j(context2, str, str2, wg1Var);
            }
        }).b(qj0.a.a()).c(3 - imagePickerPreview.a.size()).a(new hv() { // from class: kq0
            @Override // defpackage.hv
            public final void a(Context context2, ArrayList arrayList, wg1 wg1Var) {
                ImagePickerPreview.k(context2, arrayList, wg1Var);
            }
        }).forResult(imagePickerPreview.new d());
    }

    public static final void j(Context context, String str, String str2, wg1 wg1Var) {
        if (wg1Var != null) {
            wg1Var.a(str, sz1.a(context, str, str2));
        }
    }

    public static final void k(Context context, ArrayList arrayList, wg1 wg1Var) {
        v61.j(context).q(arrayList).l(100).r(new c(wg1Var)).m();
    }

    public static final void m(ImagePickerPreview imagePickerPreview, int i, View view) {
        rt0.f(imagePickerPreview, n72.a("yPWet1iJ\n", "vJ33xHy5Aq0=\n"));
        imagePickerPreview.o(i);
    }

    public static final void n(ImagePickerPreview imagePickerPreview, int i, View view) {
        rt0.f(imagePickerPreview, n72.a("sEnFZS4C\n", "xCGsFgoyIgI=\n"));
        Context context = imagePickerPreview.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            sl1 sl1VarA = tl1.a(activity).f().b(qj0.a.a()).a(imagePickerPreview.new e());
            List listZ = c9.z(imagePickerPreview.a.toArray(new LocalMedia[0]));
            rt0.d(listZ, n72.a("nP4I8nuxf1ic5BC+Obc+VZP4EL4vvT5YneVJ8C6+chaG8hT7e7h/QJOlEeoyvjB3gPkF5xe7bULO\n6Avzdb5rVZmlFPc4pmtEl6UI9zn8e1iG4hDndZ5xVZPnKfs/u38I\n", "8otknlvSHjY=\n"));
            sl1VarA.c(i, true, (ArrayList) listZ);
        }
    }

    public static /* synthetic */ void q(ImagePickerPreview imagePickerPreview, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        imagePickerPreview.p(z);
    }

    public final void g() {
        this.a.clear();
    }

    public final ArrayList<String> getLocalCompressArray() {
        return this.b;
    }

    public final View h() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.feedback_add_view_tips, (ViewGroup) this, false);
        viewInflate.setBackgroundColor(getResources().getColor(R$color.ps_color_transparent));
        ((ImageView) viewInflate.findViewById(R.id.image)).setImageResource(R.drawable.image_pick_add);
        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: iq0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImagePickerPreview.i(this.a, view);
            }
        });
        return viewInflate;
    }

    public final View l(final int i, LocalMedia localMedia) {
        rt0.f(localMedia, n72.a("9/0DkcN0XqLp+w+T0w==\n", "h49m56oRKec=\n"));
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.feedback_image_pick_item, (ViewGroup) this, false);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.image);
        com.bumptech.glide.a.t(getContext()).t(localMedia.v()).q0(imageView);
        viewInflate.findViewById(R.id.delete_button).setOnClickListener(new View.OnClickListener() { // from class: gq0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImagePickerPreview.m(this.a, i, view);
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: hq0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImagePickerPreview.n(this.a, i, view);
            }
        });
        rt0.c(viewInflate);
        return viewInflate;
    }

    public final void o(int i) {
        if (i < 0 || i >= this.a.size()) {
            return;
        }
        this.a.remove(i);
        this.b.remove(i);
        q(this, false, 1, null);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        q(this, false, 1, null);
    }

    public final void p(boolean z) {
        removeAllViews();
        int i = 0;
        for (Object obj : this.a) {
            int i2 = i + 1;
            if (i < 0) {
                nt.o();
            }
            addView(l(i, (LocalMedia) obj));
            i = i2;
        }
        if (this.a.e()) {
            return;
        }
        addView(h());
    }

    public final void setLocalCompressArray(ArrayList<String> arrayList) {
        rt0.f(arrayList, n72.a("JDT1d7rqHQ==\n", "GEeQA5fVI44=\n"));
        this.b = arrayList;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImagePickerPreview(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        rt0.f(context, n72.a("nWxFYLIRxw==\n", "/gMrFNdps5s=\n"));
    }

    public /* synthetic */ ImagePickerPreview(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagePickerPreview(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        rt0.f(context, n72.a("M41xhcip6Q==\n", "UOIf8a3RnY8=\n"));
        this.a = new b(3);
        this.b = new ArrayList();
    }
}

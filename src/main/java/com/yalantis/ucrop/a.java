package com.yalantis.ucrop;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.yalantis.ucrop.model.AspectRatio;
import com.yalantis.ucrop.view.GestureCropImageView;
import com.yalantis.ucrop.view.OverlayView;
import com.yalantis.ucrop.view.TransformImageView;
import com.yalantis.ucrop.view.UCropView;
import com.yalantis.ucrop.view.widget.AspectRatioTextView;
import com.yalantis.ucrop.view.widget.HorizontalProgressWheelView;
import defpackage.de0;
import defpackage.dg2;
import defpackage.g12;
import defpackage.hg2;
import defpackage.ia;
import defpackage.qd;
import defpackage.yw;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public class a extends Fragment {
    public static final Bitmap.CompressFormat D = Bitmap.CompressFormat.JPEG;
    public static final String E = a.class.getSimpleName();
    public com.yalantis.ucrop.b a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public dg2 g;
    public UCropView i;
    public GestureCropImageView j;
    public OverlayView m;
    public ViewGroup n;
    public ViewGroup p;
    public ViewGroup q;
    public ViewGroup r;
    public ViewGroup s;
    public ViewGroup t;
    public TextView v;
    public TextView w;
    public View x;
    public final List u = new ArrayList();
    public Bitmap.CompressFormat y = D;
    public int z = 90;
    public int[] A = {1, 2, 3};
    public final TransformImageView.b B = new C0088a();
    public final View.OnClickListener C = new g();

    /* renamed from: com.yalantis.ucrop.a$a, reason: collision with other inner class name */
    public class C0088a implements TransformImageView.b {
        public C0088a() {
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.b
        public void a(float f) {
            a.this.G(f);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.b
        public void b() {
            a.this.i.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            a.this.x.setClickable(false);
            a.this.a.f(false);
            if (a.this.getArguments().getBoolean("com.yalantis.ucrop.ForbidCropGifWebp", false)) {
                String strF = de0.f(a.this.getContext(), (Uri) a.this.getArguments().getParcelable("com.yalantis.ucrop.InputUri"));
                if (de0.m(strF) || de0.t(strF)) {
                    a.this.x.setClickable(true);
                }
            }
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.b
        public void c(Exception exc) {
            a.this.a.c(a.this.y(exc));
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.b
        public void d(float f) {
            a.this.K(f);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.j.setTargetAspectRatio(((AspectRatioTextView) ((ViewGroup) view).getChildAt(0)).e(view.isSelected()));
            a.this.j.y();
            if (view.isSelected()) {
                return;
            }
            for (ViewGroup viewGroup : a.this.u) {
                viewGroup.setSelected(viewGroup == view);
            }
        }
    }

    public class c implements HorizontalProgressWheelView.a {
        public c() {
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.a
        public void a() {
            a.this.j.y();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.a
        public void b(float f, float f2) {
            a.this.j.w(f / 42.0f);
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.a
        public void c() {
            a.this.j.s();
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.D();
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.E(90);
        }
    }

    public class f implements HorizontalProgressWheelView.a {
        public f() {
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.a
        public void a() {
            a.this.j.y();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.a
        public void b(float f, float f2) {
            if (f > 0.0f) {
                a.this.j.B(a.this.j.getCurrentScale() + (f * ((a.this.j.getMaxScale() - a.this.j.getMinScale()) / 15000.0f)));
            } else {
                a.this.j.D(a.this.j.getCurrentScale() + (f * ((a.this.j.getMaxScale() - a.this.j.getMinScale()) / 15000.0f)));
            }
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.a
        public void c() {
            a.this.j.s();
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.isSelected()) {
                return;
            }
            a.this.M(view.getId());
        }
    }

    public class h implements qd {
        public h() {
        }

        @Override // defpackage.qd
        public void a(Uri uri, int i, int i2, int i3, int i4) {
            com.yalantis.ucrop.b bVar = a.this.a;
            a aVar = a.this;
            bVar.c(aVar.z(uri, aVar.j.getTargetAspectRatio(), i, i2, i3, i4));
            a.this.a.f(false);
        }

        @Override // defpackage.qd
        public void b(Throwable th) {
            a.this.a.c(a.this.y(th));
        }
    }

    public static class i {
        public int a;
        public Intent b;

        public i(int i, Intent intent) {
            this.a = i;
            this.b = intent;
        }
    }

    static {
        androidx.appcompat.app.c.I(true);
    }

    public static a B(Bundle bundle) {
        a aVar = new a();
        aVar.setArguments(bundle);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        GestureCropImageView gestureCropImageView = this.j;
        gestureCropImageView.w(-gestureCropImageView.getCurrentAngle());
        this.j.y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(int i2) {
        this.j.w(i2);
        this.j.y();
    }

    private void F(int i2) {
        GestureCropImageView gestureCropImageView = this.j;
        int i3 = this.A[i2];
        gestureCropImageView.setScaleEnabled(i3 == 3 || i3 == 1);
        GestureCropImageView gestureCropImageView2 = this.j;
        int i4 = this.A[i2];
        gestureCropImageView2.setRotateEnabled(i4 == 3 || i4 == 2);
        this.j.setGestureEnabled(getArguments().getBoolean("com.yalantis.ucrop.isDragImages", true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(float f2) {
        TextView textView = this.v;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%.1f°", Float.valueOf(f2)));
        }
    }

    private void H(int i2) {
        TextView textView = this.v;
        if (textView != null) {
            textView.setTextColor(i2);
        }
    }

    private void J() {
        if (!this.f) {
            F(0);
        } else if (this.n.getVisibility() == 0) {
            M(R$id.state_aspect_ratio);
        } else {
            M(R$id.state_scale);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(float f2) {
        TextView textView = this.w;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf((int) (f2 * 100.0f))));
        }
    }

    private void L(int i2) {
        TextView textView = this.w;
        if (textView != null) {
            textView.setTextColor(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(int i2) {
        if (this.f) {
            this.n.setSelected(i2 == R$id.state_aspect_ratio);
            this.p.setSelected(i2 == R$id.state_rotate);
            this.q.setSelected(i2 == R$id.state_scale);
            this.r.setVisibility(i2 == R$id.state_aspect_ratio ? 0 : 8);
            this.s.setVisibility(i2 == R$id.state_rotate ? 0 : 8);
            this.t.setVisibility(i2 == R$id.state_scale ? 0 : 8);
            v(i2);
            if (i2 == R$id.state_scale) {
                F(0);
            } else if (i2 == R$id.state_rotate) {
                F(1);
            } else {
                F(2);
            }
        }
    }

    private void v(int i2) {
        if (getView() != null) {
            hg2.a((ViewGroup) getView().findViewById(R$id.ucrop_photobox), this.g);
        }
        this.q.findViewById(R$id.text_view_scale).setVisibility(i2 == R$id.state_scale ? 0 : 8);
        this.n.findViewById(R$id.text_view_crop).setVisibility(i2 == R$id.state_aspect_ratio ? 0 : 8);
        this.p.findViewById(R$id.text_view_rotate).setVisibility(i2 == R$id.state_rotate ? 0 : 8);
    }

    public final void A(View view) {
        UCropView uCropView = (UCropView) view.findViewById(R$id.ucrop);
        this.i = uCropView;
        this.j = uCropView.getCropImageView();
        this.m = this.i.getOverlayView();
        this.j.setTransformImageListener(this.B);
        ((ImageView) view.findViewById(R$id.image_view_logo)).setColorFilter(this.e, PorterDuff.Mode.SRC_ATOP);
        view.findViewById(R$id.ucrop_frame).setBackgroundColor(this.d);
    }

    public final void C(Bundle bundle) {
        String string = bundle.getString("com.yalantis.ucrop.CompressionFormatName");
        Bitmap.CompressFormat compressFormatValueOf = !TextUtils.isEmpty(string) ? Bitmap.CompressFormat.valueOf(string) : null;
        if (compressFormatValueOf == null) {
            compressFormatValueOf = D;
        }
        this.y = compressFormatValueOf;
        this.z = bundle.getInt("com.yalantis.ucrop.CompressionQuality", 90);
        this.b = bundle.getBoolean("com.yalantis.ucrop.CustomLoaderCropBitmap", false);
        int[] intArray = bundle.getIntArray("com.yalantis.ucrop.AllowedGestures");
        if (intArray != null && intArray.length == 3) {
            this.A = intArray;
        }
        this.j.setMaxBitmapSize(bundle.getInt("com.yalantis.ucrop.MaxBitmapSize", 0));
        this.j.setMaxScaleMultiplier(bundle.getFloat("com.yalantis.ucrop.MaxScaleMultiplier", 10.0f));
        this.j.setImageToWrapCropBoundsAnimDuration(bundle.getInt("com.yalantis.ucrop.ImageToCropBoundsAnimDuration", 500));
        this.m.setFreestyleCropEnabled(bundle.getBoolean("com.yalantis.ucrop.FreeStyleCrop", false));
        this.m.setDragSmoothToCenter(bundle.getBoolean("com.yalantis.ucrop.DragSmoothToCenter", false));
        this.m.setDimmedColor(bundle.getInt("com.yalantis.ucrop.DimmedLayerColor", getResources().getColor(R$color.ucrop_color_default_dimmed)));
        this.m.setCircleStrokeColor(bundle.getInt("com.yalantis.ucrop.CircleStrokeColor", getResources().getColor(R$color.ucrop_color_default_dimmed)));
        this.m.setCircleDimmedLayer(bundle.getBoolean("com.yalantis.ucrop.CircleDimmedLayer", false));
        this.m.setShowCropFrame(bundle.getBoolean("com.yalantis.ucrop.ShowCropFrame", true));
        this.m.setCropFrameColor(bundle.getInt("com.yalantis.ucrop.CropFrameColor", getResources().getColor(R$color.ucrop_color_default_crop_frame)));
        this.m.setCropFrameStrokeWidth(bundle.getInt("com.yalantis.ucrop.CropFrameStrokeWidth", getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_frame_stoke_width)));
        this.m.setShowCropGrid(bundle.getBoolean("com.yalantis.ucrop.ShowCropGrid", true));
        this.m.setCropGridRowCount(bundle.getInt("com.yalantis.ucrop.CropGridRowCount", 2));
        this.m.setCropGridColumnCount(bundle.getInt("com.yalantis.ucrop.CropGridColumnCount", 2));
        this.m.setCropGridColor(bundle.getInt("com.yalantis.ucrop.CropGridColor", getResources().getColor(R$color.ucrop_color_default_crop_grid)));
        this.m.setCropGridStrokeWidth(bundle.getInt("com.yalantis.ucrop.CropGridStrokeWidth", getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_grid_stoke_width)));
        this.m.setDimmedStrokeWidth(bundle.getInt("com.yalantis.ucrop.CircleStrokeWidth", getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_grid_stoke_width)));
        float f2 = bundle.getFloat("com.yalantis.ucrop.AspectRatioX", -1.0f);
        float f3 = bundle.getFloat("com.yalantis.ucrop.AspectRatioY", -1.0f);
        int i2 = bundle.getInt("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("com.yalantis.ucrop.AspectRatioOptions");
        if (f2 >= 0.0f && f3 >= 0.0f) {
            ViewGroup viewGroup = this.n;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            float f4 = f2 / f3;
            this.j.setTargetAspectRatio(Float.isNaN(f4) ? 0.0f : f4);
        } else if (parcelableArrayList == null || i2 >= parcelableArrayList.size()) {
            this.j.setTargetAspectRatio(0.0f);
        } else {
            float fC = ((AspectRatio) parcelableArrayList.get(i2)).c() / ((AspectRatio) parcelableArrayList.get(i2)).d();
            this.j.setTargetAspectRatio(Float.isNaN(fC) ? 0.0f : fC);
        }
        int i3 = bundle.getInt("com.yalantis.ucrop.MaxSizeX", 0);
        int i4 = bundle.getInt("com.yalantis.ucrop.MaxSizeY", 0);
        if (i3 <= 0 || i4 <= 0) {
            return;
        }
        this.j.setMaxResultImageSizeX(i3);
        this.j.setMaxResultImageSizeY(i4);
    }

    public final void I(Bundle bundle) {
        Uri uri = (Uri) bundle.getParcelable("com.yalantis.ucrop.InputUri");
        Uri uri2 = (Uri) bundle.getParcelable("com.yalantis.ucrop.OutputUri");
        C(bundle);
        if (uri == null || uri2 == null) {
            this.a.c(y(new NullPointerException(getString(R$string.ucrop_error_input_data_is_absent))));
            return;
        }
        try {
            this.j.l(uri, de0.u(getContext(), bundle.getBoolean("com.yalantis.ucrop.ForbidCropGifWebp", false), uri, uri2), this.b);
        } catch (Exception e2) {
            this.a.c(y(e2));
        }
    }

    public final void N(Bundle bundle, View view) {
        int i2 = bundle.getInt("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("com.yalantis.ucrop.AspectRatioOptions");
        if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
            parcelableArrayList = new ArrayList();
            parcelableArrayList.add(new AspectRatio(null, 1.0f, 1.0f));
            parcelableArrayList.add(new AspectRatio(null, 3.0f, 4.0f));
            parcelableArrayList.add(new AspectRatio(getString(R$string.ucrop_label_original).toUpperCase(), 0.0f, 0.0f));
            parcelableArrayList.add(new AspectRatio(null, 3.0f, 2.0f));
            parcelableArrayList.add(new AspectRatio(null, 16.0f, 9.0f));
            i2 = 2;
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.layout_aspect_ratio);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            AspectRatio aspectRatio = (AspectRatio) it.next();
            FrameLayout frameLayout = (FrameLayout) getLayoutInflater().inflate(R$layout.ucrop_aspect_ratio, (ViewGroup) null);
            frameLayout.setLayoutParams(layoutParams);
            AspectRatioTextView aspectRatioTextView = (AspectRatioTextView) frameLayout.getChildAt(0);
            aspectRatioTextView.setActiveColor(this.c);
            aspectRatioTextView.setAspectRatio(aspectRatio);
            linearLayout.addView(frameLayout);
            this.u.add(frameLayout);
        }
        ((ViewGroup) this.u.get(i2)).setSelected(true);
        Iterator it2 = this.u.iterator();
        while (it2.hasNext()) {
            ((ViewGroup) it2.next()).setOnClickListener(new b());
        }
    }

    public final void O(View view) {
        this.v = (TextView) view.findViewById(R$id.text_view_rotate);
        ((HorizontalProgressWheelView) view.findViewById(R$id.rotate_scroll_wheel)).setScrollingListener(new c());
        ((HorizontalProgressWheelView) view.findViewById(R$id.rotate_scroll_wheel)).setMiddleLineColor(this.c);
        view.findViewById(R$id.wrapper_reset_rotate).setOnClickListener(new d());
        view.findViewById(R$id.wrapper_rotate_by_angle).setOnClickListener(new e());
        H(this.c);
    }

    public final void P(View view) {
        this.w = (TextView) view.findViewById(R$id.text_view_scale);
        ((HorizontalProgressWheelView) view.findViewById(R$id.scale_scroll_wheel)).setScrollingListener(new f());
        ((HorizontalProgressWheelView) view.findViewById(R$id.scale_scroll_wheel)).setMiddleLineColor(this.c);
        L(this.c);
    }

    public final void Q(View view) {
        ImageView imageView = (ImageView) view.findViewById(R$id.image_view_state_scale);
        ImageView imageView2 = (ImageView) view.findViewById(R$id.image_view_state_rotate);
        ImageView imageView3 = (ImageView) view.findViewById(R$id.image_view_state_aspect_ratio);
        imageView.setImageDrawable(new g12(imageView.getDrawable(), this.c));
        imageView2.setImageDrawable(new g12(imageView2.getDrawable(), this.c));
        imageView3.setImageDrawable(new g12(imageView3.getDrawable(), this.c));
    }

    public void R(View view, Bundle bundle) {
        this.c = bundle.getInt("com.yalantis.ucrop.UcropColorControlsWidgetActive", yw.b(getContext(), R$color.ucrop_color_active_controls_color));
        this.e = bundle.getInt("com.yalantis.ucrop.UcropLogoColor", yw.b(getContext(), R$color.ucrop_color_default_logo));
        this.f = !bundle.getBoolean("com.yalantis.ucrop.HideBottomControls", false);
        this.d = bundle.getInt("com.yalantis.ucrop.UcropRootViewBackgroundColor", yw.b(getContext(), R$color.ucrop_color_crop_background));
        A(view);
        this.a.f(true);
        if (!this.f) {
            ((RelativeLayout.LayoutParams) view.findViewById(R$id.ucrop_frame).getLayoutParams()).bottomMargin = 0;
            view.findViewById(R$id.ucrop_frame).requestLayout();
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R$id.controls_wrapper);
        viewGroup.setVisibility(0);
        LayoutInflater.from(getContext()).inflate(R$layout.ucrop_controls, viewGroup, true);
        ia iaVar = new ia();
        this.g = iaVar;
        iaVar.setDuration(50L);
        ViewGroup viewGroup2 = (ViewGroup) view.findViewById(R$id.state_aspect_ratio);
        this.n = viewGroup2;
        viewGroup2.setOnClickListener(this.C);
        ViewGroup viewGroup3 = (ViewGroup) view.findViewById(R$id.state_rotate);
        this.p = viewGroup3;
        viewGroup3.setOnClickListener(this.C);
        ViewGroup viewGroup4 = (ViewGroup) view.findViewById(R$id.state_scale);
        this.q = viewGroup4;
        viewGroup4.setOnClickListener(this.C);
        this.r = (ViewGroup) view.findViewById(R$id.layout_aspect_ratio);
        this.s = (ViewGroup) view.findViewById(R$id.layout_rotate_wheel);
        this.t = (ViewGroup) view.findViewById(R$id.layout_scale_wheel);
        N(bundle, view);
        O(view);
        P(view);
        Q(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (getParentFragment() instanceof com.yalantis.ucrop.b) {
            this.a = (com.yalantis.ucrop.b) getParentFragment();
        } else {
            if (context instanceof com.yalantis.ucrop.b) {
                this.a = (com.yalantis.ucrop.b) context;
                return;
            }
            throw new IllegalArgumentException(context.toString() + " must implement UCropFragmentCallback");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R$layout.ucrop_fragment_photobox, viewGroup, false);
        Bundle arguments = getArguments();
        R(viewInflate, arguments);
        I(arguments);
        J();
        u(viewInflate);
        return viewInflate;
    }

    public final void u(View view) {
        if (this.x == null) {
            this.x = new View(getContext());
            this.x.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            this.x.setClickable(true);
        }
        ((RelativeLayout) view.findViewById(R$id.ucrop_photobox)).addView(this.x);
    }

    public void w() {
        this.x.setClickable(true);
        this.a.f(true);
        this.j.t(this.y, this.z, new h());
    }

    public void x() {
        I(getArguments());
        this.i.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
        boolean z = false;
        this.a.f(false);
        if (getArguments().getBoolean("com.yalantis.ucrop.ForbidCropGifWebp", false)) {
            String strF = de0.f(getContext(), (Uri) getArguments().getParcelable("com.yalantis.ucrop.InputUri"));
            if (de0.m(strF) || de0.t(strF)) {
                z = true;
            }
        }
        this.x.setClickable(z);
    }

    public i y(Throwable th) {
        return new i(96, new Intent().putExtra("com.yalantis.ucrop.Error", th));
    }

    public i z(Uri uri, float f2, int i2, int i3, int i4, int i5) {
        return new i(-1, new Intent().putExtra("com.yalantis.ucrop.OutputUri", uri).putExtra("com.yalantis.ucrop.CropAspectRatio", f2).putExtra("com.yalantis.ucrop.ImageWidth", i4).putExtra("com.yalantis.ucrop.ImageHeight", i5).putExtra("com.yalantis.ucrop.OffsetX", i2).putExtra("com.yalantis.ucrop.OffsetY", i3).putExtra("com.yalantis.ucrop.CropInputOriginal", de0.e((Uri) getArguments().getParcelable("com.yalantis.ucrop.InputUri"))));
    }
}

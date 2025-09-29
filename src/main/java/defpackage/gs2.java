package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.location.Location;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.amap.api.maps2d.model.LatLng;

/* loaded from: classes.dex */
public final class gs2 extends LinearLayout {
    public Bitmap a;
    public Bitmap b;
    public Bitmap c;
    public ImageView d;
    public tr2 e;
    public boolean f;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (!gs2.this.f) {
                return false;
            }
            if (motionEvent.getAction() == 0) {
                gs2.this.d.setImageBitmap(gs2.this.b);
            } else if (motionEvent.getAction() == 1) {
                try {
                    gs2.this.d.setImageBitmap(gs2.this.a);
                    gs2.this.e.F(true);
                    Location locationG = gs2.this.e.G();
                    if (locationG == null) {
                        return false;
                    }
                    LatLng latLng = new LatLng(locationG.getLatitude(), locationG.getLongitude());
                    gs2.this.e.s(locationG);
                    gs2.this.e.i(new tn(v33.e(latLng, gs2.this.e.B())));
                } catch (Exception e) {
                    ut2.j(e, "LocationView", "onTouch");
                }
            }
            return false;
        }
    }

    public gs2(Context context, tr2 tr2Var) {
        super(context);
        this.f = false;
        this.e = tr2Var;
        try {
            this.a = ut2.e("location_selected2d.png");
            this.b = ut2.e("location_pressed2d.png");
            this.a = ut2.d(this.a, z33.a);
            this.b = ut2.d(this.b, z33.a);
            Bitmap bitmapE = ut2.e("location_unselected2d.png");
            this.c = bitmapE;
            this.c = ut2.d(bitmapE, z33.a);
        } catch (Throwable th) {
            ut2.j(th, "LocationView", "LocationView");
        }
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageBitmap(this.a);
        this.d.setPadding(0, 20, 20, 0);
        this.d.setOnClickListener(new a());
        this.d.setOnTouchListener(new b());
        addView(this.d);
    }

    public final void a() {
        try {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                bitmap.recycle();
            }
            Bitmap bitmap2 = this.b;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            Bitmap bitmap3 = this.c;
            if (bitmap3 != null) {
                bitmap3.recycle();
            }
            this.a = null;
            this.b = null;
            this.c = null;
        } catch (Exception e) {
            ut2.j(e, "LocationView", "destory");
        }
    }

    public final void b(boolean z) {
        this.f = z;
        if (z) {
            this.d.setImageBitmap(this.a);
        } else {
            this.d.setImageBitmap(this.c);
        }
        this.d.postInvalidate();
    }
}

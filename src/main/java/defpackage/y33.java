package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.amap.api.maps2d.model.CameraPosition;

/* loaded from: classes.dex */
public final class y33 extends LinearLayout {
    public Bitmap a;
    public Bitmap b;
    public ImageView c;
    public ks2 d;
    public tr2 e;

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
            if (motionEvent.getAction() == 0) {
                y33.this.c.setImageBitmap(y33.this.b);
                return false;
            }
            if (motionEvent.getAction() != 1) {
                return false;
            }
            try {
                y33.this.c.setImageBitmap(y33.this.a);
                CameraPosition cameraPositionP = y33.this.e.p();
                y33.this.e.v(new tn(v33.c(new CameraPosition(cameraPositionP.a, cameraPositionP.b, 0.0f, 0.0f))));
                return false;
            } catch (Exception e) {
                ut2.j(e, "CompassView", "onTouch");
                return false;
            }
        }
    }

    public y33(Context context, ks2 ks2Var, tr2 tr2Var) {
        super(context);
        this.d = ks2Var;
        this.e = tr2Var;
        try {
            Bitmap bitmapE = ut2.e("maps_dav_compass_needle_large2d.png");
            Bitmap bitmapD = ut2.d(bitmapE, z33.a * 0.8f);
            this.b = bitmapD;
            if (bitmapD != null) {
                Bitmap bitmapD2 = ut2.d(bitmapE, z33.a * 0.7f);
                this.a = Bitmap.createBitmap(this.b.getWidth(), this.b.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(this.a);
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setFilterBitmap(true);
                canvas.drawBitmap(bitmapD2, (this.b.getWidth() - bitmapD2.getWidth()) / 2, (this.b.getHeight() - bitmapD2.getHeight()) / 2, paint);
            }
        } catch (Throwable th) {
            ut2.j(th, "CompassView", "CompassView");
        }
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
        this.c.setImageBitmap(this.a);
        this.c.setOnClickListener(new a());
        this.c.setOnTouchListener(new b());
        addView(this.c);
    }

    public final void b() {
        try {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                bitmap.recycle();
            }
            Bitmap bitmap2 = this.b;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            this.a = null;
            this.b = null;
        } catch (Exception e) {
            ut2.j(e, "CompassView", "destory");
        }
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* loaded from: classes.dex */
public final class rt2 extends LinearLayout {
    public Bitmap a;
    public Bitmap b;
    public Bitmap c;
    public Bitmap d;
    public Bitmap e;
    public Bitmap f;
    public ImageView g;
    public ImageView i;
    public hs2 j;
    public tr2 m;
    public int n;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            rt2.this.i.setImageBitmap(rt2.this.c);
            if (rt2.this.m.B() > ((int) rt2.this.m.E()) - 2) {
                rt2.this.g.setImageBitmap(rt2.this.b);
            } else {
                rt2.this.g.setImageBitmap(rt2.this.a);
            }
            rt2 rt2Var = rt2.this;
            rt2Var.c(rt2Var.m.B() + 1.0f);
            rt2.this.j.G();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            rt2.this.g.setImageBitmap(rt2.this.a);
            rt2 rt2Var = rt2.this;
            rt2Var.c(rt2Var.m.B() - 1.0f);
            if (rt2.this.m.B() < ((int) rt2.this.m.g()) + 2) {
                rt2.this.i.setImageBitmap(rt2.this.d);
            } else {
                rt2.this.i.setImageBitmap(rt2.this.c);
            }
            rt2.this.j.H();
        }
    }

    public class c implements View.OnTouchListener {
        public c() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (rt2.this.m.B() >= rt2.this.m.E()) {
                return false;
            }
            if (motionEvent.getAction() == 0) {
                rt2.this.g.setImageBitmap(rt2.this.e);
            } else if (motionEvent.getAction() == 1) {
                rt2.this.g.setImageBitmap(rt2.this.a);
                try {
                    rt2.this.m.v(new tn(v33.h()));
                } catch (RemoteException e) {
                    ut2.j(e, "ZoomControllerView", "ontouch");
                }
            }
            return false;
        }
    }

    public class d implements View.OnTouchListener {
        public d() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (rt2.this.m.B() <= rt2.this.m.g()) {
                return false;
            }
            if (motionEvent.getAction() == 0) {
                rt2.this.i.setImageBitmap(rt2.this.f);
            } else if (motionEvent.getAction() == 1) {
                rt2.this.i.setImageBitmap(rt2.this.c);
                try {
                    rt2.this.m.v(new tn(v33.i()));
                } catch (RemoteException e) {
                    ut2.j(e, "ZoomControllerView", "onTouch");
                }
            }
            return false;
        }
    }

    public rt2(Context context, hs2 hs2Var, tr2 tr2Var) {
        super(context);
        this.n = 0;
        setWillNotDraw(false);
        this.j = hs2Var;
        this.m = tr2Var;
        try {
            Bitmap bitmapE = ut2.e("zoomin_selected2d.png");
            this.a = bitmapE;
            this.a = ut2.d(bitmapE, z33.a);
            Bitmap bitmapE2 = ut2.e("zoomin_unselected2d.png");
            this.b = bitmapE2;
            this.b = ut2.d(bitmapE2, z33.a);
            Bitmap bitmapE3 = ut2.e("zoomout_selected2d.png");
            this.c = bitmapE3;
            this.c = ut2.d(bitmapE3, z33.a);
            Bitmap bitmapE4 = ut2.e("zoomout_unselected2d.png");
            this.d = bitmapE4;
            this.d = ut2.d(bitmapE4, z33.a);
            this.e = ut2.e("zoomin_pressed2d.png");
            this.f = ut2.e("zoomout_pressed2d.png");
            this.e = ut2.d(this.e, z33.a);
            this.f = ut2.d(this.f, z33.a);
            ImageView imageView = new ImageView(context);
            this.g = imageView;
            imageView.setImageBitmap(this.a);
            this.g.setOnClickListener(new a());
            ImageView imageView2 = new ImageView(context);
            this.i = imageView2;
            imageView2.setImageBitmap(this.c);
            this.i.setOnClickListener(new b());
            this.g.setOnTouchListener(new c());
            this.i.setOnTouchListener(new d());
            this.g.setPadding(0, 0, 20, -2);
            this.i.setPadding(0, 0, 20, 20);
            setOrientation(1);
            addView(this.g);
            addView(this.i);
        } catch (Throwable th) {
            ut2.j(th, "ZoomControllerView", "ZoomControllerView");
        }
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
            Bitmap bitmap3 = this.c;
            if (bitmap3 != null) {
                bitmap3.recycle();
            }
            Bitmap bitmap4 = this.d;
            if (bitmap4 != null) {
                bitmap4.recycle();
            }
            Bitmap bitmap5 = this.e;
            if (bitmap5 != null) {
                bitmap5.recycle();
            }
            Bitmap bitmap6 = this.f;
            if (bitmap6 != null) {
                bitmap6.recycle();
            }
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
        } catch (Exception e) {
            ut2.j(e, "ZoomControllerView", "destory");
        }
    }

    public final void c(float f) {
        if (f < this.m.E() && f > this.m.g()) {
            this.g.setImageBitmap(this.a);
            this.i.setImageBitmap(this.c);
        } else if (f <= this.m.g()) {
            this.i.setImageBitmap(this.d);
            this.g.setImageBitmap(this.a);
        } else if (f >= this.m.E()) {
            this.g.setImageBitmap(this.b);
            this.i.setImageBitmap(this.c);
        }
    }

    public final int d() {
        return this.n;
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import com.amap.api.maps2d.model.LatLng;

/* loaded from: classes.dex */
public final class ms2 extends ViewGroup {
    public tr2 a;

    public static class a extends ViewGroup.LayoutParams {
        public int a;
        public LatLng b;
        public int c;
        public int d;
        public int e;

        public a(int i, int i2, LatLng latLng, int i3, int i4, int i5) {
            super(i, i2);
            this.a = 0;
            this.b = latLng;
            this.c = i3;
            this.d = i4;
            this.e = i5;
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.a = 1;
            this.b = null;
            this.c = 0;
            this.d = 0;
            this.e = 51;
        }
    }

    public ms2(Context context, tr2 tr2Var) {
        super(context);
        this.a = tr2Var;
        setWillNotDraw(false);
    }

    public static void b(View view, int i, int i2, int i3, int i4, int i5) {
        int i6 = i5 & 7;
        int i7 = i5 & 112;
        if (i6 == 5) {
            i3 -= i;
        } else if (i6 == 1) {
            i3 -= i / 2;
        }
        if (i7 == 80) {
            i4 -= i2;
        } else if (i7 == 16) {
            i4 -= i2 / 2;
        }
        view.layout(i3, i4, i + i3, i2 + i4);
    }

    public final void a() {
        onLayout(false, 0, 0, 0, 0);
    }

    public final void c(View view, int i, int i2, int[] iArr) {
        View view2;
        if ((view instanceof ListView) && (view2 = (View) view.getParent()) != null) {
            iArr[0] = view2.getWidth();
            iArr[1] = view2.getHeight();
        }
        if (i <= 0 || i2 <= 0) {
            view.measure(0, 0);
        }
        if (i == -2) {
            iArr[0] = view.getMeasuredWidth();
        } else if (i == -1) {
            iArr[0] = getMeasuredWidth();
        } else {
            iArr[0] = i;
        }
        if (i2 == -2) {
            iArr[1] = view.getMeasuredHeight();
        } else if (i2 == -1) {
            iArr[1] = getMeasuredHeight();
        } else {
            iArr[1] = i2;
        }
    }

    public final void d(View view, a aVar) {
        int[] iArr = new int[2];
        c(view, ((ViewGroup.LayoutParams) aVar).width, ((ViewGroup.LayoutParams) aVar).height, iArr);
        b(view, iArr[0], iArr[1], aVar.c, aVar.d, aVar.e);
    }

    public final void e(rt2 rt2Var, int[] iArr, int i) {
        int iD = rt2Var.d();
        if (iD == 1) {
            b(rt2Var, iArr[0], iArr[1], getWidth() - iArr[0], (getHeight() + iArr[1]) / 2, i);
        } else if (iD == 0) {
            b(rt2Var, iArr[0], iArr[1], getWidth() - iArr[0], getHeight(), i);
        }
    }

    public final void f(View view, a aVar) {
        int[] iArr = new int[2];
        c(view, ((ViewGroup.LayoutParams) aVar).width, ((ViewGroup.LayoutParams) aVar).height, iArr);
        if (view instanceof rt2) {
            e((rt2) view, iArr, aVar.e);
            return;
        }
        if (view instanceof gs2) {
            b(view, iArr[0], iArr[1], getWidth() - iArr[0], iArr[1], aVar.e);
            return;
        }
        if (view instanceof y33) {
            b(view, iArr[0], iArr[1], 0, 0, aVar.e);
            return;
        }
        LatLng latLng = aVar.b;
        if (latLng != null) {
            sr2 sr2Var = new sr2((int) (latLng.a * 1000000.0d), (int) (latLng.b * 1000000.0d));
            Point pointB = null;
            try {
                pointB = this.a.c().b(sr2Var, null);
            } catch (RemoteException e) {
                ut2.j(e, "MapOverlayViewGroup", "layoutMap");
            }
            if (pointB == null) {
                return;
            }
            int i = pointB.x + aVar.c;
            pointB.x = i;
            int i2 = pointB.y + aVar.d;
            pointB.y = i2;
            b(view, iArr[0], iArr[1], i, i2, aVar.e);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        try {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt != null) {
                    if (childAt.getLayoutParams() instanceof a) {
                        a aVar = (a) childAt.getLayoutParams();
                        if (aVar.a == 0) {
                            f(childAt, aVar);
                        } else {
                            d(childAt, aVar);
                        }
                    } else {
                        d(childAt, new a(childAt.getLayoutParams()));
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}

package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.viewpager.widget.ViewPager;
import com.scwang.smart.refresh.layout.kernel.R$id;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class zv1 implements yv1, tx, ValueAnimator.AnimatorUpdateListener {
    public View a;
    public View b;
    public View c;
    public View d;
    public View e;
    public int f = 0;
    public boolean g = true;
    public boolean i = true;
    public g42 j = new g42();

    public zv1(View view) {
        this.c = view;
        this.b = view;
        this.a = view;
    }

    @Override // defpackage.yv1
    public boolean a() {
        return this.g && this.j.a(this.a);
    }

    @Override // defpackage.yv1
    public void b(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        pointF.offset(-this.a.getLeft(), -this.a.getTop());
        View view = this.c;
        View view2 = this.a;
        if (view != view2) {
            this.c = l(view2, pointF, view);
        }
        if (this.c == this.a) {
            this.j.a = null;
        } else {
            this.j.a = pointF;
        }
    }

    @Override // defpackage.yv1
    public void c(i02 i02Var) {
        if (i02Var instanceof g42) {
            this.j = (g42) i02Var;
        } else {
            this.j.b = i02Var;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0046  */
    @Override // defpackage.yv1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(int r5, int r6, int r7) {
        /*
            r4 = this;
            r0 = 0
            r1 = 0
            r2 = -1
            if (r6 == r2) goto L20
            android.view.View r3 = r4.b
            android.view.View r6 = r3.findViewById(r6)
            if (r6 == 0) goto L20
            if (r5 <= 0) goto L15
            float r3 = (float) r5
            r6.setTranslationY(r3)
            r6 = 1
            goto L21
        L15:
            float r3 = r6.getTranslationY()
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 <= 0) goto L20
            r6.setTranslationY(r0)
        L20:
            r6 = r1
        L21:
            if (r7 == r2) goto L3d
            android.view.View r2 = r4.b
            android.view.View r7 = r2.findViewById(r7)
            if (r7 == 0) goto L3d
            if (r5 >= 0) goto L32
            float r6 = (float) r5
            r7.setTranslationY(r6)
            goto L46
        L32:
            float r2 = r7.getTranslationY()
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 >= 0) goto L3d
            r7.setTranslationY(r0)
        L3d:
            if (r6 != 0) goto L46
            android.view.View r6 = r4.b
            float r7 = (float) r5
            r6.setTranslationY(r7)
            goto L4b
        L46:
            android.view.View r6 = r4.b
            r6.setTranslationY(r0)
        L4b:
            android.view.View r6 = r4.d
            if (r6 == 0) goto L57
            int r7 = java.lang.Math.max(r1, r5)
            float r7 = (float) r7
            r6.setTranslationY(r7)
        L57:
            android.view.View r6 = r4.e
            if (r6 == 0) goto L63
            int r5 = java.lang.Math.min(r1, r5)
            float r5 = (float) r5
            r6.setTranslationY(r5)
        L63:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.d(int, int, int):void");
    }

    @Override // defpackage.yv1
    public void e(boolean z) {
        this.j.c = z;
    }

    @Override // defpackage.yv1
    public ValueAnimator.AnimatorUpdateListener f(int i) {
        View view = this.c;
        if (view == null || i == 0) {
            return null;
        }
        if ((i >= 0 || !view.canScrollVertically(1)) && (i <= 0 || !this.c.canScrollVertically(-1))) {
            return null;
        }
        this.f = i;
        return this;
    }

    @Override // defpackage.yv1
    public boolean g() {
        return this.i && this.j.b(this.a);
    }

    @Override // defpackage.yv1
    public View getView() {
        return this.a;
    }

    @Override // defpackage.tx
    public void h(boolean z, boolean z2) {
        this.g = z;
        this.i = z2;
    }

    @Override // defpackage.yv1
    public void i(cw1 cw1Var, View view, View view2) {
        k(this.a, cw1Var);
        if (view == null && view2 == null) {
            return;
        }
        this.d = view;
        this.e = view2;
        FrameLayout frameLayout = new FrameLayout(this.a.getContext());
        int iIndexOfChild = cw1Var.d().getLayout().indexOfChild(this.a);
        cw1Var.d().getLayout().removeView(this.a);
        frameLayout.addView(this.a, 0, new ViewGroup.LayoutParams(-1, -1));
        cw1Var.d().getLayout().addView(frameLayout, iIndexOfChild, this.a.getLayoutParams());
        this.a = frameLayout;
        if (view != null) {
            view.setTag(R$id.srl_tag, "fixed-top");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            int iIndexOfChild2 = viewGroup.indexOfChild(view);
            viewGroup.removeView(view);
            layoutParams.height = h52.h(view);
            viewGroup.addView(new Space(this.a.getContext()), iIndexOfChild2, layoutParams);
            frameLayout.addView(view, 1, layoutParams);
        }
        if (view2 != null) {
            view2.setTag(R$id.srl_tag, "fixed-bottom");
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
            int iIndexOfChild3 = viewGroup2.indexOfChild(view2);
            viewGroup2.removeView(view2);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(layoutParams2);
            layoutParams2.height = h52.h(view2);
            viewGroup2.addView(new Space(this.a.getContext()), iIndexOfChild3, layoutParams2);
            layoutParams3.gravity = 80;
            frameLayout.addView(view2, 1, layoutParams3);
        }
    }

    @Override // defpackage.yv1
    public View j() {
        return this.c;
    }

    public void k(View view, cw1 cw1Var) {
        boolean zIsInEditMode = this.a.isInEditMode();
        View view2 = null;
        while (true) {
            if (view2 != null && (!(view2 instanceof ld1) || (view2 instanceof hd1))) {
                break;
            }
            view = m(view, view2 == null);
            if (view == view2) {
                break;
            }
            if (!zIsInEditMode) {
                n20.a(view, cw1Var, this);
            }
            view2 = view;
        }
        if (view2 != null) {
            this.c = view2;
        }
    }

    public View l(View view, PointF pointF, View view2) {
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (h52.g(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!(childAt instanceof ViewPager) && h52.e(childAt)) {
                        return childAt;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    View viewL = l(childAt, pointF, view2);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return viewL;
                }
            }
        }
        return view2;
    }

    public View m(View view, boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(view);
        View view2 = null;
        while (linkedList.size() > 0 && view2 == null) {
            View view3 = (View) linkedList.poll();
            if (view3 != null) {
                if ((z || view3 != view) && h52.e(view3)) {
                    view2 = view3;
                } else if (view3 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view3;
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        linkedList.add(viewGroup.getChildAt(i));
                    }
                }
            }
        }
        return view2 == null ? view : view2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            float scaleY = (iIntValue - this.f) * this.c.getScaleY();
            View view = this.c;
            if (view instanceof AbsListView) {
                h52.j((AbsListView) view, (int) scaleY);
            } else {
                view.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f = iIntValue;
    }
}

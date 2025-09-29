package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.R$id;
import defpackage.dg2;

/* loaded from: classes.dex */
public abstract class vn2 extends dg2 {
    public static final int MODE_IN = 1;
    public static final int MODE_OUT = 2;
    private static final String PROPNAME_SCREEN_LOCATION = "android:visibility:screenLocation";
    private int mMode = 3;
    static final String PROPNAME_VISIBILITY = "android:visibility:visibility";
    private static final String PROPNAME_PARENT = "android:visibility:parent";
    private static final String[] sTransitionProperties = {PROPNAME_VISIBILITY, PROPNAME_PARENT};

    public class a extends gg2 {
        public final /* synthetic */ ViewGroup a;
        public final /* synthetic */ View b;
        public final /* synthetic */ View c;

        public a(ViewGroup viewGroup, View view, View view2) {
            this.a = viewGroup;
            this.b = view;
            this.c = view2;
        }

        @Override // dg2.g
        public void onTransitionEnd(dg2 dg2Var) {
            this.c.setTag(R$id.save_overlay_view, null);
            bm2.a(this.a).remove(this.b);
            dg2Var.removeListener(this);
        }

        @Override // defpackage.gg2, dg2.g
        public void onTransitionPause(dg2 dg2Var) {
            bm2.a(this.a).remove(this.b);
        }

        @Override // defpackage.gg2, dg2.g
        public void onTransitionResume(dg2 dg2Var) {
            if (this.b.getParent() == null) {
                bm2.a(this.a).add(this.b);
            } else {
                vn2.this.cancel();
            }
        }
    }

    public static class b extends AnimatorListenerAdapter implements dg2.g {
        public final View a;
        public final int b;
        public final ViewGroup c;
        public final boolean d;
        public boolean e;
        public boolean f = false;

        public b(View view, int i, boolean z) {
            this.a = view;
            this.b = i;
            this.c = (ViewGroup) view.getParent();
            this.d = z;
            b(true);
        }

        public final void a() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
            if (!this.f) {
                en2.h(this.a, this.b);
                ViewGroup viewGroup = this.c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            b(false);
        }

        public final void b(boolean z) {
            ViewGroup viewGroup;
            if (!this.d || this.e == z || (viewGroup = this.c) == null) {
                return;
            }
            this.e = z;
            bm2.c(viewGroup, z);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
            a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
            if (this.f) {
                return;
            }
            en2.h(this.a, this.b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
            if (this.f) {
                return;
            }
            en2.h(this.a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // dg2.g
        public void onTransitionCancel(dg2 dg2Var) {
        }

        @Override // dg2.g
        public void onTransitionEnd(dg2 dg2Var) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
            a();
            dg2Var.removeListener(this);
        }

        @Override // dg2.g
        public void onTransitionPause(dg2 dg2Var) {
            b(false);
        }

        @Override // dg2.g
        public void onTransitionResume(dg2 dg2Var) {
            b(true);
        }

        @Override // dg2.g
        public void onTransitionStart(dg2 dg2Var) {
        }
    }

    public static class c {
        public boolean a;
        public boolean b;
        public int c;
        public int d;
        public ViewGroup e;
        public ViewGroup f;
    }

    private void captureValues(ng2 ng2Var) {
        ng2Var.a.put(PROPNAME_VISIBILITY, Integer.valueOf(ng2Var.b.getVisibility()));
        ng2Var.a.put(PROPNAME_PARENT, ng2Var.b.getParent());
        int[] iArr = new int[2];
        ng2Var.b.getLocationOnScreen(iArr);
        ng2Var.a.put(PROPNAME_SCREEN_LOCATION, iArr);
    }

    @Override // defpackage.dg2
    public void captureEndValues(ng2 ng2Var) {
        captureValues(ng2Var);
    }

    @Override // defpackage.dg2
    public void captureStartValues(ng2 ng2Var) {
        captureValues(ng2Var);
    }

    @Override // defpackage.dg2
    public Animator createAnimator(ViewGroup viewGroup, ng2 ng2Var, ng2 ng2Var2) {
        c cVarR = r(ng2Var, ng2Var2);
        if (!cVarR.a) {
            return null;
        }
        if (cVarR.e == null && cVarR.f == null) {
            return null;
        }
        return cVarR.b ? onAppear(viewGroup, ng2Var, cVarR.c, ng2Var2, cVarR.d) : onDisappear(viewGroup, ng2Var, cVarR.c, ng2Var2, cVarR.d);
    }

    public int getMode() {
        return this.mMode;
    }

    @Override // defpackage.dg2
    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    @Override // defpackage.dg2
    public boolean isTransitionRequired(ng2 ng2Var, ng2 ng2Var2) {
        if (ng2Var == null && ng2Var2 == null) {
            return false;
        }
        if (ng2Var != null && ng2Var2 != null && ng2Var2.a.containsKey(PROPNAME_VISIBILITY) != ng2Var.a.containsKey(PROPNAME_VISIBILITY)) {
            return false;
        }
        c cVarR = r(ng2Var, ng2Var2);
        if (cVarR.a) {
            return cVarR.c == 0 || cVarR.d == 0;
        }
        return false;
    }

    public boolean isVisible(ng2 ng2Var) {
        if (ng2Var == null) {
            return false;
        }
        return ((Integer) ng2Var.a.get(PROPNAME_VISIBILITY)).intValue() == 0 && ((View) ng2Var.a.get(PROPNAME_PARENT)) != null;
    }

    public abstract Animator onAppear(ViewGroup viewGroup, View view, ng2 ng2Var, ng2 ng2Var2);

    public Animator onAppear(ViewGroup viewGroup, ng2 ng2Var, int i, ng2 ng2Var2, int i2) {
        if ((this.mMode & 1) != 1 || ng2Var2 == null) {
            return null;
        }
        if (ng2Var == null) {
            View view = (View) ng2Var2.b.getParent();
            if (r(getMatchedTransitionValues(view, false), getTransitionValues(view, false)).a) {
                return null;
            }
        }
        return onAppear(viewGroup, ng2Var2.b, ng2Var, ng2Var2);
    }

    public abstract Animator onDisappear(ViewGroup viewGroup, View view, ng2 ng2Var, ng2 ng2Var2);

    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0069 A[PHI: r2
      0x0069: PHI (r2v3 android.view.View) = 
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v6 android.view.View)
     binds: [B:26:0x003e, B:31:0x004d, B:37:0x0076, B:39:0x0079, B:41:0x007f, B:43:0x0083, B:34:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator onDisappear(android.view.ViewGroup r11, defpackage.ng2 r12, int r13, defpackage.ng2 r14, int r15) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vn2.onDisappear(android.view.ViewGroup, ng2, int, ng2, int):android.animation.Animator");
    }

    public final c r(ng2 ng2Var, ng2 ng2Var2) {
        c cVar = new c();
        cVar.a = false;
        cVar.b = false;
        if (ng2Var == null || !ng2Var.a.containsKey(PROPNAME_VISIBILITY)) {
            cVar.c = -1;
            cVar.e = null;
        } else {
            cVar.c = ((Integer) ng2Var.a.get(PROPNAME_VISIBILITY)).intValue();
            cVar.e = (ViewGroup) ng2Var.a.get(PROPNAME_PARENT);
        }
        if (ng2Var2 == null || !ng2Var2.a.containsKey(PROPNAME_VISIBILITY)) {
            cVar.d = -1;
            cVar.f = null;
        } else {
            cVar.d = ((Integer) ng2Var2.a.get(PROPNAME_VISIBILITY)).intValue();
            cVar.f = (ViewGroup) ng2Var2.a.get(PROPNAME_PARENT);
        }
        if (ng2Var != null && ng2Var2 != null) {
            int i = cVar.c;
            int i2 = cVar.d;
            if (i == i2 && cVar.e == cVar.f) {
                return cVar;
            }
            if (i != i2) {
                if (i == 0) {
                    cVar.b = false;
                    cVar.a = true;
                } else if (i2 == 0) {
                    cVar.b = true;
                    cVar.a = true;
                }
            } else if (cVar.f == null) {
                cVar.b = false;
                cVar.a = true;
            } else if (cVar.e == null) {
                cVar.b = true;
                cVar.a = true;
            }
        } else if (ng2Var == null && cVar.d == 0) {
            cVar.b = true;
            cVar.a = true;
        } else if (ng2Var2 == null && cVar.c == 0) {
            cVar.b = false;
            cVar.a = true;
        }
        return cVar;
    }

    public void setMode(int i) {
        if ((i & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.mMode = i;
    }
}

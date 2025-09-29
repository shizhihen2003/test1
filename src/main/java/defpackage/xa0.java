package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import defpackage.tf0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class xa0 extends k0 {
    private static final String DEFAULT_CLASS_NAME = "android.view.View";
    public static final int HOST_ID = -1;
    public static final int INVALID_ID = Integer.MIN_VALUE;
    private static final Rect INVALID_PARENT_BOUNDS = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    private static final tf0.a NODE_ADAPTER = new a();
    private static final tf0.b SPARSE_VALUES_ADAPTER = new b();
    private final View mHost;
    private final AccessibilityManager mManager;
    private c mNodeProvider;
    private final Rect mTempScreenRect = new Rect();
    private final Rect mTempParentRect = new Rect();
    private final Rect mTempVisibleRect = new Rect();
    private final int[] mTempGlobalRect = new int[2];
    int mAccessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
    int mKeyboardFocusedVirtualViewId = Integer.MIN_VALUE;
    private int mHoveredVirtualViewId = Integer.MIN_VALUE;

    public class a implements tf0.a {
        @Override // tf0.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p1 p1Var, Rect rect) {
            p1Var.m(rect);
        }
    }

    public class b implements tf0.b {
        @Override // tf0.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public p1 a(w52 w52Var, int i) {
            return (p1) w52Var.m(i);
        }

        @Override // tf0.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public int b(w52 w52Var) {
            return w52Var.l();
        }
    }

    public class c extends q1 {
        public c() {
        }

        @Override // defpackage.q1
        public p1 b(int i) {
            return p1.U(xa0.this.obtainAccessibilityNodeInfo(i));
        }

        @Override // defpackage.q1
        public p1 d(int i) {
            int i2 = i == 2 ? xa0.this.mAccessibilityFocusedVirtualViewId : xa0.this.mKeyboardFocusedVirtualViewId;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i2);
        }

        @Override // defpackage.q1
        public boolean f(int i, int i2, Bundle bundle) {
            return xa0.this.performAction(i, i2, bundle);
        }
    }

    public xa0(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.mHost = view;
        this.mManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (tl2.z(view) == 0) {
            tl2.C0(view, 1);
        }
    }

    public static Rect l(View view, int i, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i == 17) {
            rect.set(width, 0, width, height);
        } else if (i == 33) {
            rect.set(0, height, width, height);
        } else if (i == 66) {
            rect.set(-1, 0, -1, height);
        } else {
            if (i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            rect.set(0, -1, width, -1);
        }
        return rect;
    }

    public static int n(int i) {
        if (i == 19) {
            return 33;
        }
        if (i != 21) {
            return i != 22 ? 130 : 66;
        }
        return 17;
    }

    public final boolean c(int i) {
        if (this.mAccessibilityFocusedVirtualViewId != i) {
            return false;
        }
        this.mAccessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
        this.mHost.invalidate();
        sendEventForVirtualView(i, 65536);
        return true;
    }

    public final boolean clearKeyboardFocusForVirtualView(int i) {
        if (this.mKeyboardFocusedVirtualViewId != i) {
            return false;
        }
        this.mKeyboardFocusedVirtualViewId = Integer.MIN_VALUE;
        onVirtualViewKeyboardFocusChanged(i, false);
        sendEventForVirtualView(i, 8);
        return true;
    }

    public final boolean d() {
        int i = this.mKeyboardFocusedVirtualViewId;
        return i != Integer.MIN_VALUE && onPerformActionForVirtualView(i, 16, null);
    }

    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (!this.mManager.isEnabled() || !this.mManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int virtualViewAt = getVirtualViewAt(motionEvent.getX(), motionEvent.getY());
            s(virtualViewAt);
            return virtualViewAt != Integer.MIN_VALUE;
        }
        if (action != 10 || this.mHoveredVirtualViewId == Integer.MIN_VALUE) {
            return false;
        }
        s(Integer.MIN_VALUE);
        return true;
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i = 0;
        if (keyEvent.getAction() == 1) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 61) {
            if (keyEvent.hasNoModifiers()) {
                return o(2, null);
            }
            if (keyEvent.hasModifiers(1)) {
                return o(1, null);
            }
            return false;
        }
        if (keyCode != 66) {
            switch (keyCode) {
                case 19:
                case 20:
                case 21:
                case 22:
                    if (!keyEvent.hasNoModifiers()) {
                        return false;
                    }
                    int iN = n(keyCode);
                    int repeatCount = keyEvent.getRepeatCount() + 1;
                    boolean z = false;
                    while (i < repeatCount && o(iN, null)) {
                        i++;
                        z = true;
                    }
                    return z;
                case 23:
                    break;
                default:
                    return false;
            }
        }
        if (!keyEvent.hasNoModifiers() || keyEvent.getRepeatCount() != 0) {
            return false;
        }
        d();
        return true;
    }

    public final AccessibilityEvent e(int i, int i2) {
        return i != -1 ? f(i, i2) : g(i2);
    }

    public final AccessibilityEvent f(int i, int i2) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        p1 p1VarObtainAccessibilityNodeInfo = obtainAccessibilityNodeInfo(i);
        accessibilityEventObtain.getText().add(p1VarObtainAccessibilityNodeInfo.A());
        accessibilityEventObtain.setContentDescription(p1VarObtainAccessibilityNodeInfo.s());
        accessibilityEventObtain.setScrollable(p1VarObtainAccessibilityNodeInfo.P());
        accessibilityEventObtain.setPassword(p1VarObtainAccessibilityNodeInfo.N());
        accessibilityEventObtain.setEnabled(p1VarObtainAccessibilityNodeInfo.J());
        accessibilityEventObtain.setChecked(p1VarObtainAccessibilityNodeInfo.H());
        onPopulateEventForVirtualView(i, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(p1VarObtainAccessibilityNodeInfo.p());
        r1.c(accessibilityEventObtain, this.mHost, i);
        accessibilityEventObtain.setPackageName(this.mHost.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    public final AccessibilityEvent g(int i) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i);
        this.mHost.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.mAccessibilityFocusedVirtualViewId;
    }

    @Override // defpackage.k0
    public q1 getAccessibilityNodeProvider(View view) {
        if (this.mNodeProvider == null) {
            this.mNodeProvider = new c();
        }
        return this.mNodeProvider;
    }

    @Deprecated
    public int getFocusedVirtualView() {
        return getAccessibilityFocusedVirtualViewId();
    }

    public final int getKeyboardFocusedVirtualViewId() {
        return this.mKeyboardFocusedVirtualViewId;
    }

    public abstract int getVirtualViewAt(float f, float f2);

    public abstract void getVisibleVirtualViews(List list);

    public final p1 h(int i) {
        p1 p1VarT = p1.T();
        p1VarT.n0(true);
        p1VarT.p0(true);
        p1VarT.h0(DEFAULT_CLASS_NAME);
        Rect rect = INVALID_PARENT_BOUNDS;
        p1VarT.c0(rect);
        p1VarT.d0(rect);
        p1VarT.y0(this.mHost);
        onPopulateNodeForVirtualView(i, p1VarT);
        if (p1VarT.A() == null && p1VarT.s() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        p1VarT.m(this.mTempParentRect);
        if (this.mTempParentRect.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int iK = p1VarT.k();
        if ((iK & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((iK & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        p1VarT.w0(this.mHost.getContext().getPackageName());
        p1VarT.H0(this.mHost, i);
        if (this.mAccessibilityFocusedVirtualViewId == i) {
            p1VarT.a0(true);
            p1VarT.a(128);
        } else {
            p1VarT.a0(false);
            p1VarT.a(64);
        }
        boolean z = this.mKeyboardFocusedVirtualViewId == i;
        if (z) {
            p1VarT.a(2);
        } else if (p1VarT.K()) {
            p1VarT.a(1);
        }
        p1VarT.q0(z);
        this.mHost.getLocationOnScreen(this.mTempGlobalRect);
        p1VarT.n(this.mTempScreenRect);
        if (this.mTempScreenRect.equals(rect)) {
            p1VarT.m(this.mTempScreenRect);
            if (p1VarT.b != -1) {
                p1 p1VarT2 = p1.T();
                for (int i2 = p1VarT.b; i2 != -1; i2 = p1VarT2.b) {
                    p1VarT2.z0(this.mHost, -1);
                    p1VarT2.c0(INVALID_PARENT_BOUNDS);
                    onPopulateNodeForVirtualView(i2, p1VarT2);
                    p1VarT2.m(this.mTempParentRect);
                    Rect rect2 = this.mTempScreenRect;
                    Rect rect3 = this.mTempParentRect;
                    rect2.offset(rect3.left, rect3.top);
                }
                p1VarT2.X();
            }
            this.mTempScreenRect.offset(this.mTempGlobalRect[0] - this.mHost.getScrollX(), this.mTempGlobalRect[1] - this.mHost.getScrollY());
        }
        if (this.mHost.getLocalVisibleRect(this.mTempVisibleRect)) {
            this.mTempVisibleRect.offset(this.mTempGlobalRect[0] - this.mHost.getScrollX(), this.mTempGlobalRect[1] - this.mHost.getScrollY());
            if (this.mTempScreenRect.intersect(this.mTempVisibleRect)) {
                p1VarT.d0(this.mTempScreenRect);
                if (m(this.mTempScreenRect)) {
                    p1VarT.N0(true);
                }
            }
        }
        return p1VarT;
    }

    public final p1 i() {
        p1 p1VarV = p1.V(this.mHost);
        tl2.e0(this.mHost, p1VarV);
        ArrayList arrayList = new ArrayList();
        getVisibleVirtualViews(arrayList);
        if (p1VarV.o() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            p1VarV.d(this.mHost, ((Integer) arrayList.get(i)).intValue());
        }
        return p1VarV;
    }

    public final void invalidateRoot() {
        invalidateVirtualView(-1, 1);
    }

    public final void invalidateVirtualView(int i) {
        invalidateVirtualView(i, 0);
    }

    public final w52 j() {
        ArrayList arrayList = new ArrayList();
        getVisibleVirtualViews(arrayList);
        w52 w52Var = new w52();
        for (int i = 0; i < arrayList.size(); i++) {
            w52Var.k(((Integer) arrayList.get(i)).intValue(), h(((Integer) arrayList.get(i)).intValue()));
        }
        return w52Var;
    }

    public final void k(int i, Rect rect) {
        obtainAccessibilityNodeInfo(i).m(rect);
    }

    public final boolean m(Rect rect) {
        if (rect == null || rect.isEmpty() || this.mHost.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.mHost.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    public final boolean o(int i, Rect rect) {
        p1 p1Var;
        w52 w52VarJ = j();
        int i2 = this.mKeyboardFocusedVirtualViewId;
        p1 p1Var2 = i2 == Integer.MIN_VALUE ? null : (p1) w52VarJ.f(i2);
        if (i == 1 || i == 2) {
            p1Var = (p1) tf0.d(w52VarJ, SPARSE_VALUES_ADAPTER, NODE_ADAPTER, p1Var2, i, tl2.B(this.mHost) == 1, false);
        } else {
            if (i != 17 && i != 33 && i != 66 && i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i3 = this.mKeyboardFocusedVirtualViewId;
            if (i3 != Integer.MIN_VALUE) {
                k(i3, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                l(this.mHost, i, rect2);
            }
            p1Var = (p1) tf0.c(w52VarJ, SPARSE_VALUES_ADAPTER, NODE_ADAPTER, p1Var2, rect2, i);
        }
        return requestKeyboardFocusForVirtualView(p1Var != null ? w52VarJ.j(w52VarJ.i(p1Var)) : Integer.MIN_VALUE);
    }

    public p1 obtainAccessibilityNodeInfo(int i) {
        return i == -1 ? i() : h(i);
    }

    public final void onFocusChanged(boolean z, int i, Rect rect) {
        int i2 = this.mKeyboardFocusedVirtualViewId;
        if (i2 != Integer.MIN_VALUE) {
            clearKeyboardFocusForVirtualView(i2);
        }
        if (z) {
            o(i, rect);
        }
    }

    @Override // defpackage.k0
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        onPopulateEventForHost(accessibilityEvent);
    }

    @Override // defpackage.k0
    public void onInitializeAccessibilityNodeInfo(View view, p1 p1Var) {
        super.onInitializeAccessibilityNodeInfo(view, p1Var);
        onPopulateNodeForHost(p1Var);
    }

    public abstract boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle);

    public void onPopulateEventForHost(AccessibilityEvent accessibilityEvent) {
    }

    public void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
    }

    public void onPopulateNodeForHost(p1 p1Var) {
    }

    public abstract void onPopulateNodeForVirtualView(int i, p1 p1Var);

    public void onVirtualViewKeyboardFocusChanged(int i, boolean z) {
    }

    public final boolean p(int i, int i2, Bundle bundle) {
        return i2 != 1 ? i2 != 2 ? i2 != 64 ? i2 != 128 ? onPerformActionForVirtualView(i, i2, bundle) : c(i) : r(i) : clearKeyboardFocusForVirtualView(i) : requestKeyboardFocusForVirtualView(i);
    }

    public boolean performAction(int i, int i2, Bundle bundle) {
        return i != -1 ? p(i, i2, bundle) : q(i2, bundle);
    }

    public final boolean q(int i, Bundle bundle) {
        return tl2.g0(this.mHost, i, bundle);
    }

    public final boolean r(int i) {
        int i2;
        if (!this.mManager.isEnabled() || !this.mManager.isTouchExplorationEnabled() || (i2 = this.mAccessibilityFocusedVirtualViewId) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            c(i2);
        }
        this.mAccessibilityFocusedVirtualViewId = i;
        this.mHost.invalidate();
        sendEventForVirtualView(i, 32768);
        return true;
    }

    public final boolean requestKeyboardFocusForVirtualView(int i) {
        int i2;
        if ((!this.mHost.isFocused() && !this.mHost.requestFocus()) || (i2 = this.mKeyboardFocusedVirtualViewId) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            clearKeyboardFocusForVirtualView(i2);
        }
        if (i == Integer.MIN_VALUE) {
            return false;
        }
        this.mKeyboardFocusedVirtualViewId = i;
        onVirtualViewKeyboardFocusChanged(i, true);
        sendEventForVirtualView(i, 8);
        return true;
    }

    public final void s(int i) {
        int i2 = this.mHoveredVirtualViewId;
        if (i2 == i) {
            return;
        }
        this.mHoveredVirtualViewId = i;
        sendEventForVirtualView(i, 128);
        sendEventForVirtualView(i2, 256);
    }

    public final boolean sendEventForVirtualView(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.mManager.isEnabled() || (parent = this.mHost.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.mHost, e(i, i2));
    }

    public final void invalidateVirtualView(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.mManager.isEnabled() || (parent = this.mHost.getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventE = e(i, 2048);
        l0.b(accessibilityEventE, i2);
        parent.requestSendAccessibilityEvent(this.mHost, accessibilityEventE);
    }
}

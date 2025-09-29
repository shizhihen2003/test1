package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import defpackage.k0;
import defpackage.p1;
import defpackage.q1;
import defpackage.tl2;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class l extends k0 {
    private final a mItemDelegate;
    final RecyclerView mRecyclerView;

    public static class a extends k0 {
        public final l a;
        public Map b = new WeakHashMap();

        public a(l lVar) {
            this.a = lVar;
        }

        public k0 c(View view) {
            return (k0) this.b.remove(view);
        }

        public void d(View view) {
            k0 k0VarL = tl2.l(view);
            if (k0VarL == null || k0VarL == this) {
                return;
            }
            this.b.put(view, k0VarL);
        }

        @Override // defpackage.k0
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            k0 k0Var = (k0) this.b.get(view);
            return k0Var != null ? k0Var.dispatchPopulateAccessibilityEvent(view, accessibilityEvent) : super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // defpackage.k0
        public q1 getAccessibilityNodeProvider(View view) {
            k0 k0Var = (k0) this.b.get(view);
            return k0Var != null ? k0Var.getAccessibilityNodeProvider(view) : super.getAccessibilityNodeProvider(view);
        }

        @Override // defpackage.k0
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            k0 k0Var = (k0) this.b.get(view);
            if (k0Var != null) {
                k0Var.onInitializeAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // defpackage.k0
        public void onInitializeAccessibilityNodeInfo(View view, p1 p1Var) {
            if (this.a.shouldIgnore() || this.a.mRecyclerView.getLayoutManager() == null) {
                super.onInitializeAccessibilityNodeInfo(view, p1Var);
                return;
            }
            this.a.mRecyclerView.getLayoutManager().onInitializeAccessibilityNodeInfoForItem(view, p1Var);
            k0 k0Var = (k0) this.b.get(view);
            if (k0Var != null) {
                k0Var.onInitializeAccessibilityNodeInfo(view, p1Var);
            } else {
                super.onInitializeAccessibilityNodeInfo(view, p1Var);
            }
        }

        @Override // defpackage.k0
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            k0 k0Var = (k0) this.b.get(view);
            if (k0Var != null) {
                k0Var.onPopulateAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // defpackage.k0
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            k0 k0Var = (k0) this.b.get(viewGroup);
            return k0Var != null ? k0Var.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent) : super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        @Override // defpackage.k0
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (this.a.shouldIgnore() || this.a.mRecyclerView.getLayoutManager() == null) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            k0 k0Var = (k0) this.b.get(view);
            if (k0Var != null) {
                if (k0Var.performAccessibilityAction(view, i, bundle)) {
                    return true;
                }
            } else if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            return this.a.mRecyclerView.getLayoutManager().performAccessibilityActionForItem(view, i, bundle);
        }

        @Override // defpackage.k0
        public void sendAccessibilityEvent(View view, int i) {
            k0 k0Var = (k0) this.b.get(view);
            if (k0Var != null) {
                k0Var.sendAccessibilityEvent(view, i);
            } else {
                super.sendAccessibilityEvent(view, i);
            }
        }

        @Override // defpackage.k0
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            k0 k0Var = (k0) this.b.get(view);
            if (k0Var != null) {
                k0Var.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            } else {
                super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            }
        }
    }

    public l(RecyclerView recyclerView) {
        this.mRecyclerView = recyclerView;
        k0 itemDelegate = getItemDelegate();
        if (itemDelegate == null || !(itemDelegate instanceof a)) {
            this.mItemDelegate = new a(this);
        } else {
            this.mItemDelegate = (a) itemDelegate;
        }
    }

    public k0 getItemDelegate() {
        return this.mItemDelegate;
    }

    @Override // defpackage.k0
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || shouldIgnore()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().onInitializeAccessibilityEvent(accessibilityEvent);
        }
    }

    @Override // defpackage.k0
    public void onInitializeAccessibilityNodeInfo(View view, p1 p1Var) {
        super.onInitializeAccessibilityNodeInfo(view, p1Var);
        if (shouldIgnore() || this.mRecyclerView.getLayoutManager() == null) {
            return;
        }
        this.mRecyclerView.getLayoutManager().onInitializeAccessibilityNodeInfo(p1Var);
    }

    @Override // defpackage.k0
    public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (super.performAccessibilityAction(view, i, bundle)) {
            return true;
        }
        if (shouldIgnore() || this.mRecyclerView.getLayoutManager() == null) {
            return false;
        }
        return this.mRecyclerView.getLayoutManager().performAccessibilityAction(i, bundle);
    }

    public boolean shouldIgnore() {
        return this.mRecyclerView.hasPendingAdapterUpdates();
    }
}

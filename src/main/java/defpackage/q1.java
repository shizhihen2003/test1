package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class q1 {
    public final Object a;

    public static class a extends AccessibilityNodeProvider {
        public final q1 a;

        public a(q1 q1Var) {
            this.a = q1Var;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
            p1 p1VarB = this.a.b(i);
            if (p1VarB == null) {
                return null;
            }
            return p1VarB.O0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List findAccessibilityNodeInfosByText(String str, int i) {
            List listC = this.a.c(str, i);
            if (listC == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listC.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(((p1) listC.get(i2)).O0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i, int i2, Bundle bundle) {
            return this.a.f(i, i2, bundle);
        }
    }

    public static class b extends a {
        public b(q1 q1Var) {
            super(q1Var);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i) {
            p1 p1VarD = this.a.d(i);
            if (p1VarD == null) {
                return null;
            }
            return p1VarD.O0();
        }
    }

    public static class c extends b {
        public c(q1 q1Var) {
            super(q1Var);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.a.a(i, p1.P0(accessibilityNodeInfo), str, bundle);
        }
    }

    public q1() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.a = new c(this);
        } else {
            this.a = new b(this);
        }
    }

    public void a(int i, p1 p1Var, String str, Bundle bundle) {
    }

    public p1 b(int i) {
        return null;
    }

    public List c(String str, int i) {
        return null;
    }

    public p1 d(int i) {
        return null;
    }

    public Object e() {
        return this.a;
    }

    public boolean f(int i, int i2, Bundle bundle) {
        return false;
    }

    public q1(Object obj) {
        this.a = obj;
    }
}

package defpackage;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import defpackage.dg2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class kg2 extends dg2 {
    public int c;
    public ArrayList a = new ArrayList();
    public boolean b = true;
    public boolean d = false;
    public int e = 0;

    public class a extends gg2 {
        public final /* synthetic */ dg2 a;

        public a(dg2 dg2Var) {
            this.a = dg2Var;
        }

        @Override // dg2.g
        public void onTransitionEnd(dg2 dg2Var) {
            this.a.runAnimators();
            dg2Var.removeListener(this);
        }
    }

    public static class b extends gg2 {
        public kg2 a;

        public b(kg2 kg2Var) {
            this.a = kg2Var;
        }

        @Override // dg2.g
        public void onTransitionEnd(dg2 dg2Var) {
            kg2 kg2Var = this.a;
            int i = kg2Var.c - 1;
            kg2Var.c = i;
            if (i == 0) {
                kg2Var.d = false;
                kg2Var.end();
            }
            dg2Var.removeListener(this);
        }

        @Override // defpackage.gg2, dg2.g
        public void onTransitionStart(dg2 dg2Var) {
            kg2 kg2Var = this.a;
            if (kg2Var.d) {
                return;
            }
            kg2Var.start();
            this.a.d = true;
        }
    }

    @Override // defpackage.dg2
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public kg2 removeListener(dg2.g gVar) {
        return (kg2) super.removeListener(gVar);
    }

    @Override // defpackage.dg2
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public kg2 removeTarget(int i) {
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            ((dg2) this.a.get(i2)).removeTarget(i);
        }
        return (kg2) super.removeTarget(i);
    }

    @Override // defpackage.dg2
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public kg2 removeTarget(View view) {
        for (int i = 0; i < this.a.size(); i++) {
            ((dg2) this.a.get(i)).removeTarget(view);
        }
        return (kg2) super.removeTarget(view);
    }

    @Override // defpackage.dg2
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public kg2 removeTarget(Class cls) {
        for (int i = 0; i < this.a.size(); i++) {
            ((dg2) this.a.get(i)).removeTarget((Class<?>) cls);
        }
        return (kg2) super.removeTarget((Class<?>) cls);
    }

    @Override // defpackage.dg2
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public kg2 removeTarget(String str) {
        for (int i = 0; i < this.a.size(); i++) {
            ((dg2) this.a.get(i)).removeTarget(str);
        }
        return (kg2) super.removeTarget(str);
    }

    public kg2 F(dg2 dg2Var) {
        this.a.remove(dg2Var);
        dg2Var.mParent = null;
        return this;
    }

    @Override // defpackage.dg2
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public kg2 setDuration(long j) {
        ArrayList arrayList;
        super.setDuration(j);
        if (this.mDuration >= 0 && (arrayList = this.a) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((dg2) this.a.get(i)).setDuration(j);
            }
        }
        return this;
    }

    @Override // defpackage.dg2
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public kg2 setInterpolator(TimeInterpolator timeInterpolator) {
        this.e |= 1;
        ArrayList arrayList = this.a;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((dg2) this.a.get(i)).setInterpolator(timeInterpolator);
            }
        }
        return (kg2) super.setInterpolator(timeInterpolator);
    }

    public kg2 I(int i) {
        if (i == 0) {
            this.b = true;
        } else {
            if (i != 1) {
                throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
            }
            this.b = false;
        }
        return this;
    }

    @Override // defpackage.dg2
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public kg2 setStartDelay(long j) {
        return (kg2) super.setStartDelay(j);
    }

    public final void K() {
        b bVar = new b(this);
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((dg2) it.next()).addListener(bVar);
        }
        this.c = this.a.size();
    }

    @Override // defpackage.dg2
    public void cancel() {
        super.cancel();
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            ((dg2) this.a.get(i)).cancel();
        }
    }

    @Override // defpackage.dg2
    public void captureEndValues(ng2 ng2Var) {
        if (isValidTarget(ng2Var.b)) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                dg2 dg2Var = (dg2) it.next();
                if (dg2Var.isValidTarget(ng2Var.b)) {
                    dg2Var.captureEndValues(ng2Var);
                    ng2Var.c.add(dg2Var);
                }
            }
        }
    }

    @Override // defpackage.dg2
    public void capturePropagationValues(ng2 ng2Var) {
        super.capturePropagationValues(ng2Var);
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            ((dg2) this.a.get(i)).capturePropagationValues(ng2Var);
        }
    }

    @Override // defpackage.dg2
    public void captureStartValues(ng2 ng2Var) {
        if (isValidTarget(ng2Var.b)) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                dg2 dg2Var = (dg2) it.next();
                if (dg2Var.isValidTarget(ng2Var.b)) {
                    dg2Var.captureStartValues(ng2Var);
                    ng2Var.c.add(dg2Var);
                }
            }
        }
    }

    @Override // defpackage.dg2
    public void createAnimators(ViewGroup viewGroup, og2 og2Var, og2 og2Var2, ArrayList arrayList, ArrayList arrayList2) {
        long startDelay = getStartDelay();
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            dg2 dg2Var = (dg2) this.a.get(i);
            if (startDelay > 0 && (this.b || i == 0)) {
                long startDelay2 = dg2Var.getStartDelay();
                if (startDelay2 > 0) {
                    dg2Var.setStartDelay(startDelay2 + startDelay);
                } else {
                    dg2Var.setStartDelay(startDelay);
                }
            }
            dg2Var.createAnimators(viewGroup, og2Var, og2Var2, arrayList, arrayList2);
        }
    }

    @Override // defpackage.dg2
    public dg2 excludeTarget(View view, boolean z) {
        for (int i = 0; i < this.a.size(); i++) {
            ((dg2) this.a.get(i)).excludeTarget(view, z);
        }
        return super.excludeTarget(view, z);
    }

    @Override // defpackage.dg2
    public void forceToEnd(ViewGroup viewGroup) {
        super.forceToEnd(viewGroup);
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            ((dg2) this.a.get(i)).forceToEnd(viewGroup);
        }
    }

    @Override // defpackage.dg2
    public void pause(View view) {
        super.pause(view);
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            ((dg2) this.a.get(i)).pause(view);
        }
    }

    @Override // defpackage.dg2
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public kg2 addListener(dg2.g gVar) {
        return (kg2) super.addListener(gVar);
    }

    @Override // defpackage.dg2
    public void resume(View view) {
        super.resume(view);
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            ((dg2) this.a.get(i)).resume(view);
        }
    }

    @Override // defpackage.dg2
    public void runAnimators() {
        if (this.a.isEmpty()) {
            start();
            end();
            return;
        }
        K();
        if (this.b) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((dg2) it.next()).runAnimators();
            }
            return;
        }
        for (int i = 1; i < this.a.size(); i++) {
            ((dg2) this.a.get(i - 1)).addListener(new a((dg2) this.a.get(i)));
        }
        dg2 dg2Var = (dg2) this.a.get(0);
        if (dg2Var != null) {
            dg2Var.runAnimators();
        }
    }

    @Override // defpackage.dg2
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public kg2 addTarget(int i) {
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            ((dg2) this.a.get(i2)).addTarget(i);
        }
        return (kg2) super.addTarget(i);
    }

    @Override // defpackage.dg2
    public void setCanRemoveViews(boolean z) {
        super.setCanRemoveViews(z);
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            ((dg2) this.a.get(i)).setCanRemoveViews(z);
        }
    }

    @Override // defpackage.dg2
    public void setEpicenterCallback(dg2.f fVar) {
        super.setEpicenterCallback(fVar);
        this.e |= 8;
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            ((dg2) this.a.get(i)).setEpicenterCallback(fVar);
        }
    }

    @Override // defpackage.dg2
    public void setPathMotion(gk1 gk1Var) {
        super.setPathMotion(gk1Var);
        this.e |= 4;
        if (this.a != null) {
            for (int i = 0; i < this.a.size(); i++) {
                ((dg2) this.a.get(i)).setPathMotion(gk1Var);
            }
        }
    }

    @Override // defpackage.dg2
    public void setPropagation(jg2 jg2Var) {
        super.setPropagation(jg2Var);
        this.e |= 2;
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            ((dg2) this.a.get(i)).setPropagation(jg2Var);
        }
    }

    @Override // defpackage.dg2
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public kg2 addTarget(View view) {
        for (int i = 0; i < this.a.size(); i++) {
            ((dg2) this.a.get(i)).addTarget(view);
        }
        return (kg2) super.addTarget(view);
    }

    @Override // defpackage.dg2
    public String toString(String str) {
        String string = super.toString(str);
        for (int i = 0; i < this.a.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            sb.append(((dg2) this.a.get(i)).toString(str + "  "));
            string = sb.toString();
        }
        return string;
    }

    @Override // defpackage.dg2
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public kg2 addTarget(Class cls) {
        for (int i = 0; i < this.a.size(); i++) {
            ((dg2) this.a.get(i)).addTarget((Class<?>) cls);
        }
        return (kg2) super.addTarget((Class<?>) cls);
    }

    @Override // defpackage.dg2
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public kg2 addTarget(String str) {
        for (int i = 0; i < this.a.size(); i++) {
            ((dg2) this.a.get(i)).addTarget(str);
        }
        return (kg2) super.addTarget(str);
    }

    public kg2 w(dg2 dg2Var) {
        x(dg2Var);
        long j = this.mDuration;
        if (j >= 0) {
            dg2Var.setDuration(j);
        }
        if ((this.e & 1) != 0) {
            dg2Var.setInterpolator(getInterpolator());
        }
        if ((this.e & 2) != 0) {
            getPropagation();
            dg2Var.setPropagation(null);
        }
        if ((this.e & 4) != 0) {
            dg2Var.setPathMotion(getPathMotion());
        }
        if ((this.e & 8) != 0) {
            dg2Var.setEpicenterCallback(getEpicenterCallback());
        }
        return this;
    }

    public final void x(dg2 dg2Var) {
        this.a.add(dg2Var);
        dg2Var.mParent = this;
    }

    public dg2 y(int i) {
        if (i < 0 || i >= this.a.size()) {
            return null;
        }
        return (dg2) this.a.get(i);
    }

    public int z() {
        return this.a.size();
    }

    @Override // defpackage.dg2
    /* renamed from: clone */
    public dg2 mo39clone() {
        kg2 kg2Var = (kg2) super.mo39clone();
        kg2Var.a = new ArrayList();
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            kg2Var.x(((dg2) this.a.get(i)).mo39clone());
        }
        return kg2Var;
    }

    @Override // defpackage.dg2
    public dg2 excludeTarget(String str, boolean z) {
        for (int i = 0; i < this.a.size(); i++) {
            ((dg2) this.a.get(i)).excludeTarget(str, z);
        }
        return super.excludeTarget(str, z);
    }

    @Override // defpackage.dg2
    public dg2 excludeTarget(int i, boolean z) {
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            ((dg2) this.a.get(i2)).excludeTarget(i, z);
        }
        return super.excludeTarget(i, z);
    }

    @Override // defpackage.dg2
    public dg2 excludeTarget(Class cls, boolean z) {
        for (int i = 0; i < this.a.size(); i++) {
            ((dg2) this.a.get(i)).excludeTarget((Class<?>) cls, z);
        }
        return super.excludeTarget((Class<?>) cls, z);
    }
}

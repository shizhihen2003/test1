package com.amap.api.maps2d;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import defpackage.a;
import defpackage.hz1;
import defpackage.is2;
import defpackage.ln0;
import defpackage.qm0;
import defpackage.sw2;
import defpackage.ut2;

/* loaded from: classes.dex */
public class MapView extends FrameLayout {
    public ln0 a;
    public a b;

    public MapView(Context context) {
        super(context);
        getMapFragmentDelegate().e(context);
    }

    public final void a(Bundle bundle) {
        try {
            addView(getMapFragmentDelegate().b(null, null, bundle), new ViewGroup.LayoutParams(-1, -1));
        } catch (RemoteException e) {
            ut2.j(e, "MapView", "onCreate");
        } catch (Throwable th) {
            ut2.j(th, "MapView", "onCreate");
        }
    }

    public final void b() {
        try {
            getMapFragmentDelegate().a();
        } catch (RemoteException e) {
            ut2.j(e, "MapView", "onDestroy");
        }
    }

    public final void c() {
        try {
            getMapFragmentDelegate().d();
        } catch (RemoteException e) {
            ut2.j(e, "MapView", "onPause");
        }
    }

    public final void d() {
        try {
            getMapFragmentDelegate().onResume();
        } catch (RemoteException e) {
            ut2.j(e, "MapView", "onResume");
        }
    }

    public final void e(Bundle bundle) {
        try {
            getMapFragmentDelegate().c(bundle);
        } catch (RemoteException e) {
            ut2.j(e, "MapView", "onSaveInstanceState");
        }
    }

    public a getMap() {
        ln0 mapFragmentDelegate = getMapFragmentDelegate();
        if (mapFragmentDelegate == null) {
            return null;
        }
        try {
            qm0 qm0VarF = mapFragmentDelegate.f();
            if (qm0VarF == null) {
                return null;
            }
            if (this.b == null) {
                this.b = new a(qm0VarF);
            }
            return this.b;
        } catch (RemoteException e) {
            ut2.j(e, "MapView", "getMap");
            throw new hz1(e);
        }
    }

    public ln0 getMapFragmentDelegate() {
        try {
            if (this.a == null) {
                getContext();
                ut2.f();
                this.a = (ln0) sw2.a();
            }
        } catch (Throwable unused) {
        }
        if (this.a == null) {
            this.a = new is2();
        }
        return this.a;
    }

    public MapView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        getMapFragmentDelegate().e(context);
    }

    public MapView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        getMapFragmentDelegate().e(context);
    }
}

package com.cofbro.plugin.rnmodule;

import android.widget.Toast;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import defpackage.n72;
import defpackage.rt0;

/* loaded from: classes.dex */
public final class HostModule extends ReactContextBaseJavaModule {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HostModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        rt0.f(reactApplicationContext, n72.a("oqlZrA02/NakqUC7\n", "0Mw4z3l1k7g=\n"));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return n72.a("DJP1+xk8ORAomQ==\n", "RPyGj1RTXWU=\n");
    }

    @ReactMethod
    public final void textbundle() {
        Toast.makeText(getReactApplicationContext(), n72.a("Zz6NqrMG8g==\n", "Clv+2dJhl18=\n"), 0).show();
    }
}

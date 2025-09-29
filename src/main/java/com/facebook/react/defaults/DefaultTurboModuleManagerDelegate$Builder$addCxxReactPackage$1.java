package com.facebook.react.defaults;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.runtime.cxxreactpackage.CxxReactPackage;
import defpackage.rt0;
import defpackage.u01;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class DefaultTurboModuleManagerDelegate$Builder$addCxxReactPackage$1 extends u01 implements Function1<ReactApplicationContext, CxxReactPackage> {
    final /* synthetic */ Function0<CxxReactPackage> $provider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DefaultTurboModuleManagerDelegate$Builder$addCxxReactPackage$1(Function0<? extends CxxReactPackage> function0) {
        super(1);
        this.$provider = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final CxxReactPackage invoke(ReactApplicationContext reactApplicationContext) {
        rt0.f(reactApplicationContext, "<anonymous parameter 0>");
        return this.$provider.invoke();
    }
}

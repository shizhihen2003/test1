package defpackage;

import com.cofbro.plugin.rnmodule.HostModule;
import com.facebook.react.ReactPackage;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class hm0 implements ReactPackage {
    @Override // com.facebook.react.ReactPackage
    public List createNativeModules(ReactApplicationContext reactApplicationContext) {
        rt0.f(reactApplicationContext, n72.a("TTIQjKQ+TURLMgmb\n", "P1dx79B9Iio=\n"));
        return vt.T(mt.b(new HostModule(reactApplicationContext)));
    }

    @Override // com.facebook.react.ReactPackage
    public List createViewManagers(ReactApplicationContext reactApplicationContext) {
        rt0.f(reactApplicationContext, n72.a("h08lhWnxqEuBTzyS\n", "9SpE5h2yxyU=\n"));
        return new ArrayList();
    }
}

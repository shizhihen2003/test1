package defpackage;

import android.app.Activity;
import com.cofbro.plugin.RNPluginActivity;
import com.facebook.react.PackageList;
import com.facebook.react.ReactInstanceManager;
import com.facebook.react.ReactInstanceManagerBuilder;
import com.facebook.react.ReactPackage;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.common.LifecycleState;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class xt1 {
    public static final xt1 a = new xt1();
    public static final Map b = new LinkedHashMap();

    public static final class a extends u01 implements Function1 {
        public static final a a = new a();

        public a() {
            super(1);
        }

        public final void a(ReactInstanceManagerBuilder reactInstanceManagerBuilder) {
            rt0.f(reactInstanceManagerBuilder, n72.a("r6k=\n", "xt3kQ/a3lOY=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((ReactInstanceManagerBuilder) obj);
            return pi2.a;
        }
    }

    public static /* synthetic */ ReactInstanceManager e(xt1 xt1Var, RNPluginActivity rNPluginActivity, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            function1 = a.a;
        }
        return xt1Var.d(rNPluginActivity, z, function1);
    }

    public static final void f(Exception exc) {
        rt0.f(exc, n72.a("PA==\n", "Wbu/mE2nUFU=\n"));
        exc.printStackTrace();
    }

    public static final void g(Exception exc) {
        rt0.f(exc, n72.a("jg==\n", "6/+E8sjxedk=\n"));
        exc.printStackTrace();
    }

    public final void c(Activity activity) {
        rt0.f(activity, n72.a("as2H5crhMcA=\n", "C67zjLyIRbk=\n"));
        b.remove(Integer.valueOf(activity.hashCode()));
    }

    public final ReactInstanceManager d(RNPluginActivity rNPluginActivity, boolean z, Function1 function1) {
        rt0.f(rNPluginActivity, n72.a("IdmM+AcFmPg=\n", "QLr4kXFs7IE=\n"));
        rt0.f(function1, n72.a("Dfg=\n", "bprDBFInEnk=\n"));
        ArrayList<ReactPackage> packages = new PackageList(rNPluginActivity.getApplication()).getPackages();
        rt0.e(packages, n72.a("SeBfGzn3i/lJ4FhjdrrOsQ==\n", "LoUrS1iU4Jg=\n"));
        packages.add(new hm0());
        int iHashCode = rNPluginActivity.hashCode();
        Map map = b;
        ReactInstanceManager reactInstanceManagerBuild = (ReactInstanceManager) map.get(Integer.valueOf(iHashCode));
        if (z && reactInstanceManagerBuild == null) {
            ReactInstanceManagerBuilder jSExceptionHandler = ReactInstanceManager.builder().addPackages(packages).setApplication(rNPluginActivity.getApplication()).setCurrentActivity(rNPluginActivity).setInitialLifecycleState(LifecycleState.RESUMED).setJSExceptionHandler(new JSExceptionHandler() { // from class: vt1
                @Override // com.facebook.react.bridge.JSExceptionHandler
                public final void handleException(Exception exc) {
                    xt1.f(exc);
                }
            });
            rt0.c(jSExceptionHandler);
            function1.invoke(jSExceptionHandler);
            reactInstanceManagerBuild = jSExceptionHandler.build();
            Integer numValueOf = Integer.valueOf(n72.a("M6HM\n", "YOWHw49q6FQ=\n").hashCode());
            rt0.c(reactInstanceManagerBuild);
            map.put(numValueOf, reactInstanceManagerBuild);
        }
        if (reactInstanceManagerBuild != null || z) {
            return reactInstanceManagerBuild;
        }
        ReactInstanceManagerBuilder jSExceptionHandler2 = ReactInstanceManager.builder().addPackages(packages).setApplication(rNPluginActivity.getApplication()).setCurrentActivity(rNPluginActivity).setInitialLifecycleState(LifecycleState.RESUMED).setJSExceptionHandler(new JSExceptionHandler() { // from class: wt1
            @Override // com.facebook.react.bridge.JSExceptionHandler
            public final void handleException(Exception exc) {
                xt1.g(exc);
            }
        });
        rt0.c(jSExceptionHandler2);
        function1.invoke(jSExceptionHandler2);
        ReactInstanceManager reactInstanceManagerBuild2 = jSExceptionHandler2.build();
        Integer numValueOf2 = Integer.valueOf(iHashCode);
        rt0.c(reactInstanceManagerBuild2);
        map.put(numValueOf2, reactInstanceManagerBuild2);
        return reactInstanceManagerBuild2;
    }
}

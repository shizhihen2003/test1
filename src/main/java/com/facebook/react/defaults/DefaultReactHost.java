package com.facebook.react.defaults;

import android.content.Context;
import com.facebook.react.JSEngineResolutionAlgorithm;
import com.facebook.react.ReactHost;
import com.facebook.react.ReactNativeHost;
import com.facebook.react.ReactPackage;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.defaults.DefaultReactHost;
import com.facebook.react.defaults.DefaultTurboModuleManagerDelegate;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler;
import com.facebook.react.runtime.JSCInstance;
import com.facebook.react.runtime.JSRuntimeFactory;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.hermes.HermesInstance;
import defpackage.rt0;
import java.util.List;

/* loaded from: classes.dex */
public final class DefaultReactHost {
    public static final DefaultReactHost INSTANCE = new DefaultReactHost();
    private static ReactHost reactHost;

    private DefaultReactHost() {
    }

    public static final ReactHost getDefaultReactHost(Context context, List<? extends ReactPackage> list, String str, String str2, boolean z) {
        rt0.f(context, "context");
        rt0.f(list, "packageList");
        rt0.f(str, "jsMainModulePath");
        rt0.f(str2, "jsBundleAssetPath");
        if (reactHost == null) {
            JSBundleLoader jSBundleLoaderCreateAssetLoader = JSBundleLoader.createAssetLoader(context, "assets://" + str2, true);
            JSRuntimeFactory hermesInstance = z ? new HermesInstance() : new JSCInstance();
            rt0.c(jSBundleLoaderCreateAssetLoader);
            DefaultReactHostDelegate defaultReactHostDelegate = new DefaultReactHostDelegate(str, jSBundleLoaderCreateAssetLoader, list, hermesInstance, null, null, null, new DefaultTurboModuleManagerDelegate.Builder(), 112, null);
            ReactJsExceptionHandler reactJsExceptionHandler = new ReactJsExceptionHandler() { // from class: i10
                @Override // com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler
                public final void reportJsException(ReadableMapBuffer readableMapBuffer) {
                    DefaultReactHost.getDefaultReactHost$lambda$0(readableMapBuffer);
                }
            };
            ComponentFactory componentFactory = new ComponentFactory();
            DefaultComponentsRegistry.Companion.register(componentFactory);
            ReactHostImpl reactHostImpl = new ReactHostImpl(context, defaultReactHostDelegate, componentFactory, true, reactJsExceptionHandler, true);
            reactHostImpl.setJsEngineResolutionAlgorithm(z ? JSEngineResolutionAlgorithm.HERMES : JSEngineResolutionAlgorithm.JSC);
            reactHost = reactHostImpl;
        }
        ReactHost reactHost2 = reactHost;
        rt0.d(reactHost2, "null cannot be cast to non-null type com.facebook.react.ReactHost");
        return reactHost2;
    }

    public static /* synthetic */ ReactHost getDefaultReactHost$default(Context context, List list, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "index";
        }
        if ((i & 8) != 0) {
            str2 = "index";
        }
        if ((i & 16) != 0) {
            z = true;
        }
        return getDefaultReactHost(context, list, str, str2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDefaultReactHost$lambda$0(ReadableMapBuffer readableMapBuffer) {
    }

    public static final ReactHost getDefaultReactHost(Context context, ReactNativeHost reactNativeHost) {
        rt0.f(context, "context");
        rt0.f(reactNativeHost, "reactNativeHost");
        if (reactNativeHost instanceof DefaultReactNativeHost) {
            return ((DefaultReactNativeHost) reactNativeHost).toReactHost(context);
        }
        throw new IllegalArgumentException("You can call getDefaultReactHost only with instances of DefaultReactNativeHost".toString());
    }
}

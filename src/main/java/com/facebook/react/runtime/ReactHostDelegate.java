package com.facebook.react.runtime;

import com.facebook.infer.annotation.ThreadSafe;
import com.facebook.react.ReactPackage;
import com.facebook.react.ReactPackageTurboModuleManagerDelegate;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.common.annotations.UnstableReactNativeAPI;
import com.facebook.react.fabric.ReactNativeConfig;
import defpackage.nt;
import defpackage.pi2;
import defpackage.rt0;
import defpackage.u01;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

@ThreadSafe
@UnstableReactNativeAPI
/* loaded from: classes2.dex */
public interface ReactHostDelegate {

    @UnstableReactNativeAPI
    public static final class ReactHostDelegateBase implements ReactHostDelegate {
        private final BindingsInstaller bindingsInstaller;
        private final Function1<Exception, pi2> exceptionHandler;
        private final JSBundleLoader jsBundleLoader;
        private final String jsMainModulePath;
        private final JSRuntimeFactory jsRuntimeFactory;
        private final ReactNativeConfig reactNativeConfig;
        private final List<ReactPackage> reactPackages;
        private final ReactPackageTurboModuleManagerDelegate.Builder turboModuleManagerDelegateBuilder;

        /* renamed from: com.facebook.react.runtime.ReactHostDelegate$ReactHostDelegateBase$1, reason: invalid class name */
        public static final class AnonymousClass1 extends u01 implements Function1<Exception, pi2> {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            public AnonymousClass1() {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Exception exc) {
                rt0.f(exc, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ pi2 invoke(Exception exc) {
                invoke2(exc);
                return pi2.a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ReactHostDelegateBase(String str, JSBundleLoader jSBundleLoader, JSRuntimeFactory jSRuntimeFactory, ReactPackageTurboModuleManagerDelegate.Builder builder, List<? extends ReactPackage> list, BindingsInstaller bindingsInstaller, ReactNativeConfig reactNativeConfig, Function1<? super Exception, pi2> function1) {
            rt0.f(str, "jsMainModulePath");
            rt0.f(jSBundleLoader, "jsBundleLoader");
            rt0.f(jSRuntimeFactory, "jsRuntimeFactory");
            rt0.f(builder, "turboModuleManagerDelegateBuilder");
            rt0.f(list, "reactPackages");
            rt0.f(reactNativeConfig, "reactNativeConfig");
            rt0.f(function1, "exceptionHandler");
            this.jsMainModulePath = str;
            this.jsBundleLoader = jSBundleLoader;
            this.jsRuntimeFactory = jSRuntimeFactory;
            this.turboModuleManagerDelegateBuilder = builder;
            this.reactPackages = list;
            this.bindingsInstaller = bindingsInstaller;
            this.reactNativeConfig = reactNativeConfig;
            this.exceptionHandler = function1;
        }

        @Override // com.facebook.react.runtime.ReactHostDelegate
        public BindingsInstaller getBindingsInstaller() {
            return this.bindingsInstaller;
        }

        @Override // com.facebook.react.runtime.ReactHostDelegate
        public JSBundleLoader getJsBundleLoader() {
            return this.jsBundleLoader;
        }

        @Override // com.facebook.react.runtime.ReactHostDelegate
        public String getJsMainModulePath() {
            return this.jsMainModulePath;
        }

        @Override // com.facebook.react.runtime.ReactHostDelegate
        public JSRuntimeFactory getJsRuntimeFactory() {
            return this.jsRuntimeFactory;
        }

        @Override // com.facebook.react.runtime.ReactHostDelegate
        public ReactNativeConfig getReactNativeConfig() {
            return this.reactNativeConfig;
        }

        @Override // com.facebook.react.runtime.ReactHostDelegate
        public List<ReactPackage> getReactPackages() {
            return this.reactPackages;
        }

        @Override // com.facebook.react.runtime.ReactHostDelegate
        public ReactPackageTurboModuleManagerDelegate.Builder getTurboModuleManagerDelegateBuilder() {
            return this.turboModuleManagerDelegateBuilder;
        }

        @Override // com.facebook.react.runtime.ReactHostDelegate
        public void handleInstanceException(Exception exc) {
            rt0.f(exc, "error");
            this.exceptionHandler.invoke(exc);
        }

        public /* synthetic */ ReactHostDelegateBase(String str, JSBundleLoader jSBundleLoader, JSRuntimeFactory jSRuntimeFactory, ReactPackageTurboModuleManagerDelegate.Builder builder, List list, BindingsInstaller bindingsInstaller, ReactNativeConfig reactNativeConfig, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, jSBundleLoader, jSRuntimeFactory, builder, (i & 16) != 0 ? nt.g() : list, (i & 32) != 0 ? null : bindingsInstaller, (i & 64) != 0 ? ReactNativeConfig.DEFAULT_CONFIG : reactNativeConfig, (i & 128) != 0 ? AnonymousClass1.INSTANCE : function1);
        }
    }

    BindingsInstaller getBindingsInstaller();

    JSBundleLoader getJsBundleLoader();

    String getJsMainModulePath();

    JSRuntimeFactory getJsRuntimeFactory();

    ReactNativeConfig getReactNativeConfig();

    List<ReactPackage> getReactPackages();

    ReactPackageTurboModuleManagerDelegate.Builder getTurboModuleManagerDelegateBuilder();

    void handleInstanceException(Exception exc);
}

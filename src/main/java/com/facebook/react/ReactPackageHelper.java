package com.facebook.react;

import com.facebook.common.logging.FLog;
import com.facebook.react.bridge.ModuleHolder;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.common.ReactConstants;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
class ReactPackageHelper {
    public static Iterable<ModuleHolder> getNativeModuleIterator(ReactPackage reactPackage, ReactApplicationContext reactApplicationContext) {
        FLog.d(ReactConstants.TAG, reactPackage.getClass().getSimpleName() + " is not a LazyReactPackage, falling back to old version.");
        final List<NativeModule> listCreateNativeModules = reactPackage.createNativeModules(reactApplicationContext);
        return new Iterable() { // from class: com.facebook.react.d
            @Override // java.lang.Iterable
            public final Iterator iterator() {
                return ReactPackageHelper.lambda$getNativeModuleIterator$0(listCreateNativeModules);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Iterator lambda$getNativeModuleIterator$0(final List list) {
        return new Iterator<ModuleHolder>() { // from class: com.facebook.react.ReactPackageHelper.1
            int position = 0;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.position < list.size();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Cannot remove methods ");
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.Iterator
            public ModuleHolder next() {
                List list2 = list;
                int i = this.position;
                this.position = i + 1;
                return new ModuleHolder((NativeModule) list2.get(i));
            }
        };
    }
}

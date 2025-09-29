package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.savedstate.a;
import cn.leancloud.LCStatus;
import defpackage.rt0;
import defpackage.wz1;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class LegacySavedStateHandleController {
    public static final LegacySavedStateHandleController INSTANCE = new LegacySavedStateHandleController();
    public static final String TAG_SAVED_STATE_HANDLE_CONTROLLER = "androidx.lifecycle.savedstate.vm.tag";

    public static final class OnRecreation implements a.InterfaceC0034a {
        @Override // androidx.savedstate.a.InterfaceC0034a
        public void onRecreated(wz1 wz1Var) throws NoSuchMethodException, SecurityException {
            rt0.f(wz1Var, LCStatus.ATTR_OWNER);
            if (!(wz1Var instanceof ViewModelStoreOwner)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner".toString());
            }
            ViewModelStore viewModelStore = ((ViewModelStoreOwner) wz1Var).getViewModelStore();
            a savedStateRegistry = wz1Var.getSavedStateRegistry();
            Iterator<String> it = viewModelStore.keys().iterator();
            while (it.hasNext()) {
                ViewModel viewModel = viewModelStore.get(it.next());
                rt0.c(viewModel);
                LegacySavedStateHandleController.attachHandleIfNeeded(viewModel, savedStateRegistry, wz1Var.getLifecycle());
            }
            if (!viewModelStore.keys().isEmpty()) {
                savedStateRegistry.i(OnRecreation.class);
            }
        }
    }

    private LegacySavedStateHandleController() {
    }

    public static final void attachHandleIfNeeded(ViewModel viewModel, a aVar, Lifecycle lifecycle) {
        rt0.f(viewModel, "viewModel");
        rt0.f(aVar, "registry");
        rt0.f(lifecycle, "lifecycle");
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) viewModel.getTag("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController == null || savedStateHandleController.isAttached()) {
            return;
        }
        savedStateHandleController.attachToLifecycle(aVar, lifecycle);
        INSTANCE.tryToAddRecreator(aVar, lifecycle);
    }

    public static final SavedStateHandleController create(a aVar, Lifecycle lifecycle, String str, Bundle bundle) {
        rt0.f(aVar, "registry");
        rt0.f(lifecycle, "lifecycle");
        rt0.c(str);
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, SavedStateHandle.Companion.createHandle(aVar.b(str), bundle));
        savedStateHandleController.attachToLifecycle(aVar, lifecycle);
        INSTANCE.tryToAddRecreator(aVar, lifecycle);
        return savedStateHandleController;
    }

    private final void tryToAddRecreator(final a aVar, final Lifecycle lifecycle) throws NoSuchMethodException, SecurityException {
        Lifecycle.State currentState = lifecycle.getCurrentState();
        if (currentState == Lifecycle.State.INITIALIZED || currentState.isAtLeast(Lifecycle.State.STARTED)) {
            aVar.i(OnRecreation.class);
        } else {
            lifecycle.addObserver(new LifecycleEventObserver() { // from class: androidx.lifecycle.LegacySavedStateHandleController.tryToAddRecreator.1
                @Override // androidx.lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws NoSuchMethodException, SecurityException {
                    rt0.f(lifecycleOwner, LCStatus.ATTR_SOURCE);
                    rt0.f(event, "event");
                    if (event == Lifecycle.Event.ON_START) {
                        lifecycle.removeObserver(this);
                        aVar.i(OnRecreation.class);
                    }
                }
            });
        }
    }
}

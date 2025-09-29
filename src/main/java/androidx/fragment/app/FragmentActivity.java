package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.savedstate.a;
import defpackage.dh1;
import defpackage.dw;
import defpackage.ea1;
import defpackage.hh0;
import defpackage.l2;
import defpackage.ma1;
import defpackage.og1;
import defpackage.q32;
import defpackage.rg1;
import defpackage.sg1;
import defpackage.uh1;
import defpackage.v2;
import defpackage.wz1;
import defpackage.y21;
import defpackage.yg0;
import defpackage.zg0;
import defpackage.zg1;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public class FragmentActivity extends ComponentActivity implements l2.d {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    boolean mResumed;
    final yg0 mFragments = yg0.b(new a());
    final LifecycleRegistry mFragmentLifecycleRegistry = new LifecycleRegistry(this);
    boolean mStopped = true;

    public class a extends zg0 implements rg1, uh1, zg1, dh1, ViewModelStoreOwner, og1, v2, wz1, hh0, ea1 {
        public a() {
            super(FragmentActivity.this);
        }

        @Override // defpackage.hh0
        public void a(FragmentManager fragmentManager, Fragment fragment) {
            FragmentActivity.this.onAttachFragment(fragment);
        }

        @Override // defpackage.ea1
        public void addMenuProvider(ma1 ma1Var) {
            FragmentActivity.this.addMenuProvider(ma1Var);
        }

        @Override // defpackage.rg1
        public void addOnConfigurationChangedListener(dw dwVar) {
            FragmentActivity.this.addOnConfigurationChangedListener(dwVar);
        }

        @Override // defpackage.zg1
        public void addOnMultiWindowModeChangedListener(dw dwVar) {
            FragmentActivity.this.addOnMultiWindowModeChangedListener(dwVar);
        }

        @Override // defpackage.dh1
        public void addOnPictureInPictureModeChangedListener(dw dwVar) {
            FragmentActivity.this.addOnPictureInPictureModeChangedListener(dwVar);
        }

        @Override // defpackage.uh1
        public void addOnTrimMemoryListener(dw dwVar) {
            FragmentActivity.this.addOnTrimMemoryListener(dwVar);
        }

        @Override // defpackage.xg0
        public View c(int i) {
            return FragmentActivity.this.findViewById(i);
        }

        @Override // defpackage.xg0
        public boolean d() {
            Window window = FragmentActivity.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // defpackage.v2
        public ActivityResultRegistry getActivityResultRegistry() {
            return FragmentActivity.this.getActivityResultRegistry();
        }

        @Override // androidx.lifecycle.LifecycleOwner
        public Lifecycle getLifecycle() {
            return FragmentActivity.this.mFragmentLifecycleRegistry;
        }

        @Override // defpackage.og1
        public OnBackPressedDispatcher getOnBackPressedDispatcher() {
            return FragmentActivity.this.getOnBackPressedDispatcher();
        }

        @Override // defpackage.wz1
        public androidx.savedstate.a getSavedStateRegistry() {
            return FragmentActivity.this.getSavedStateRegistry();
        }

        @Override // androidx.lifecycle.ViewModelStoreOwner
        public ViewModelStore getViewModelStore() {
            return FragmentActivity.this.getViewModelStore();
        }

        @Override // defpackage.zg0
        public void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            FragmentActivity.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // defpackage.zg0
        public LayoutInflater j() {
            return FragmentActivity.this.getLayoutInflater().cloneInContext(FragmentActivity.this);
        }

        @Override // defpackage.zg0
        public boolean l(String str) {
            return l2.t(FragmentActivity.this, str);
        }

        @Override // defpackage.zg0
        public void o() {
            p();
        }

        public void p() {
            FragmentActivity.this.invalidateOptionsMenu();
        }

        @Override // defpackage.zg0
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public FragmentActivity i() {
            return FragmentActivity.this;
        }

        @Override // defpackage.ea1
        public void removeMenuProvider(ma1 ma1Var) {
            FragmentActivity.this.removeMenuProvider(ma1Var);
        }

        @Override // defpackage.rg1
        public void removeOnConfigurationChangedListener(dw dwVar) {
            FragmentActivity.this.removeOnConfigurationChangedListener(dwVar);
        }

        @Override // defpackage.zg1
        public void removeOnMultiWindowModeChangedListener(dw dwVar) {
            FragmentActivity.this.removeOnMultiWindowModeChangedListener(dwVar);
        }

        @Override // defpackage.dh1
        public void removeOnPictureInPictureModeChangedListener(dw dwVar) {
            FragmentActivity.this.removeOnPictureInPictureModeChangedListener(dwVar);
        }

        @Override // defpackage.uh1
        public void removeOnTrimMemoryListener(dw dwVar) {
            FragmentActivity.this.removeOnTrimMemoryListener(dwVar);
        }
    }

    public FragmentActivity() {
        y();
    }

    public static boolean D(FragmentManager fragmentManager, Lifecycle.State state) {
        boolean zD = false;
        for (Fragment fragment : fragmentManager.u0()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    zD |= D(fragment.getChildFragmentManager(), state);
                }
                l lVar = fragment.mViewLifecycleOwner;
                if (lVar != null && lVar.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                    fragment.mViewLifecycleOwner.f(state);
                    zD = true;
                }
                if (fragment.mLifecycleRegistry.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                    fragment.mLifecycleRegistry.setCurrentState(state);
                    zD = true;
                }
            }
        }
        return zD;
    }

    private void y() {
        getSavedStateRegistry().h(LIFECYCLE_TAG, new a.c() { // from class: tg0
            @Override // androidx.savedstate.a.c
            public final Bundle saveState() {
                return this.a.z();
            }
        });
        addOnConfigurationChangedListener(new dw() { // from class: ug0
            @Override // defpackage.dw
            public final void accept(Object obj) {
                this.a.A((Configuration) obj);
            }
        });
        addOnNewIntentListener(new dw() { // from class: vg0
            @Override // defpackage.dw
            public final void accept(Object obj) {
                this.a.B((Intent) obj);
            }
        });
        addOnContextAvailableListener(new sg1() { // from class: wg0
            @Override // defpackage.sg1
            public final void a(Context context) {
                this.a.C(context);
            }
        });
    }

    public final /* synthetic */ void A(Configuration configuration) {
        this.mFragments.m();
    }

    public final /* synthetic */ void B(Intent intent) {
        this.mFragments.m();
    }

    public final /* synthetic */ void C(Context context) {
        this.mFragments.a(null);
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.n(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                y21.b(this).a(str2, fileDescriptor, printWriter, strArr);
            }
            this.mFragments.l().W(str, fileDescriptor, printWriter, strArr);
        }
    }

    public FragmentManager getSupportFragmentManager() {
        return this.mFragments.l();
    }

    @Deprecated
    public y21 getSupportLoaderManager() {
        return y21.b(this);
    }

    public void markFragmentsCreated() {
        while (D(getSupportFragmentManager(), Lifecycle.State.CREATED)) {
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.mFragments.m();
        super.onActivityResult(i, i2, intent);
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        this.mFragments.e();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.f();
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return this.mFragments.d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.g();
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.mFragments.m();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mFragments.m();
        super.onResume();
        this.mResumed = true;
        this.mFragments.k();
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        this.mFragments.h();
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.m();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            this.mFragments.c();
        }
        this.mFragments.k();
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_START);
        this.mFragments.i();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.m();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        this.mFragments.j();
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    }

    public void setEnterSharedElementCallback(q32 q32Var) {
        l2.r(this, q32Var);
    }

    public void setExitSharedElementCallback(q32 q32Var) {
        l2.s(this, q32Var);
    }

    public void startActivityFromFragment(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        startActivityFromFragment(fragment, intent, i, (Bundle) null);
    }

    @Deprecated
    public void startIntentSenderFromFragment(Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (i == -1) {
            l2.v(this, intentSender, i, intent, i2, i3, i4, bundle);
        } else {
            fragment.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        l2.m(this);
    }

    public void supportPostponeEnterTransition() {
        l2.o(this);
    }

    public void supportStartPostponedEnterTransition() {
        l2.w(this);
    }

    @Override // l2.d
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i) {
    }

    public final /* synthetic */ Bundle z() {
        markFragmentsCreated();
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        return new Bundle();
    }

    public void startActivityFromFragment(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        if (i == -1) {
            l2.u(this, intent, -1, bundle);
        } else {
            fragment.startActivityForResult(intent, i, bundle);
        }
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }
}

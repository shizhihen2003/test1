package com.cofbro.hymvvmutils.base;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.cofbro.hymvvmutils.base.BaseFragment;
import com.cofbro.hymvvmutils.base.BaseViewModel;
import com.cofbro.hymvvmutils.lean.LeanCloudUtils;
import defpackage.a11;
import defpackage.af2;
import defpackage.f11;
import defpackage.pi2;
import defpackage.ql2;
import defpackage.rt0;
import defpackage.u01;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public abstract class BaseFragment<VM extends BaseViewModel<?>, VB extends ql2> extends Fragment {
    private ViewGroup container;
    private Context mContext;
    private final a11 viewModel$delegate = f11.a(new BaseFragment$viewModel$2(this));
    private final a11 binding$delegate = f11.a(new BaseFragment$binding$2(this));

    /* renamed from: com.cofbro.hymvvmutils.base.BaseFragment$onViewCreated$1, reason: invalid class name */
    public static final class AnonymousClass1 extends u01 implements Function1<LoadingState, pi2> {
        final /* synthetic */ BaseFragment<VM, VB> this$0;

        /* renamed from: com.cofbro.hymvvmutils.base.BaseFragment$onViewCreated$1$WhenMappings */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DataState.values().length];
                try {
                    iArr[DataState.STATE_LOADING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BaseFragment<VM, VB> baseFragment) {
            super(1);
            this.this$0 = baseFragment;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ pi2 invoke(LoadingState loadingState) {
            invoke2(loadingState);
            return pi2.a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(LoadingState loadingState) {
            if (WhenMappings.$EnumSwitchMapping$0[loadingState.getState().ordinal()] == 1) {
                this.this$0.showLoading(loadingState.getMsg());
            } else {
                this.this$0.dismissLoading(loadingState.getMsg());
            }
        }
    }

    /* renamed from: com.cofbro.hymvvmutils.base.BaseFragment$onViewCreated$2, reason: invalid class name */
    public static final class AnonymousClass2 extends u01 implements Function1<LoadingState, pi2> {
        final /* synthetic */ BaseFragment<VM, VB> this$0;

        /* renamed from: com.cofbro.hymvvmutils.base.BaseFragment$onViewCreated$2$WhenMappings */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DataState.values().length];
                try {
                    iArr[DataState.STATE_INITIALIZE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DataState.STATE_LOADING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DataState.STATE_SUCCESS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(BaseFragment<VM, VB> baseFragment) {
            super(1);
            this.this$0 = baseFragment;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ pi2 invoke(LoadingState loadingState) {
            invoke2(loadingState);
            return pi2.a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(LoadingState loadingState) {
            int i = WhenMappings.$EnumSwitchMapping$0[loadingState.getState().ordinal()];
            if (i == 2) {
                this.this$0.showLoading(loadingState.getMsg());
            } else {
                if (i != 3) {
                    return;
                }
                this.this$0.dismissLoading(loadingState.getMsg());
            }
        }
    }

    public static /* synthetic */ void dismissLoading$default(BaseFragment baseFragment, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dismissLoading");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        baseFragment.dismissLoading(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(Function1 function1, Object obj) {
        rt0.f(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(Function1 function1, Object obj) {
        rt0.f(function1, "$tmp0");
        function1.invoke(obj);
    }

    public static /* synthetic */ void showLoading$default(BaseFragment baseFragment, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showLoading");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        baseFragment.showLoading(str);
    }

    public VB createViewBinding() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class clsFindActualGenericsClass = UtilsKt.findActualGenericsClass(this, ql2.class);
        if (clsFindActualGenericsClass == null) {
            throw new NullPointerException("Can not find a ViewBinding Generics in " + getClass().getSimpleName());
        }
        try {
            Object objInvoke = clsFindActualGenericsClass.getDeclaredMethod("inflate", LayoutInflater.class).invoke(null, getLayoutInflater());
            rt0.d(objInvoke, "null cannot be cast to non-null type VB of com.cofbro.hymvvmutils.base.BaseFragment");
            return (VB) objInvoke;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public VM createViewModel() {
        Class clsFindActualGenericsClass = UtilsKt.findActualGenericsClass(this, BaseViewModel.class);
        if (clsFindActualGenericsClass == null) {
            throw new NullPointerException("Can not find a ViewModel Generics in " + getClass().getSimpleName());
        }
        if (!Modifier.isAbstract(clsFindActualGenericsClass.getModifiers())) {
            return (VM) new ViewModelProvider(this).get(clsFindActualGenericsClass);
        }
        throw new IllegalStateException(clsFindActualGenericsClass + " is an abstract class,abstract ViewModel class can not create a instance!");
    }

    public void dismissLoading(String str) {
        af2.g(str);
    }

    public final VB getBinding() {
        return (VB) this.binding$delegate.getValue();
    }

    public final ViewGroup getContainer() {
        return this.container;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final VM getViewModel() {
        return (VM) this.viewModel$delegate.getValue();
    }

    public boolean isUsedLeanCloud() {
        return true;
    }

    public abstract void onAllViewCreated(Bundle bundle);

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        rt0.f(context, "context");
        super.onAttach(context);
        if (context instanceof Activity) {
            this.mContext = context;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        rt0.f(layoutInflater, "inflater");
        this.container = viewGroup;
        ql2 binding = getBinding();
        if (binding != null) {
            return binding.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getViewModel().getLeanCloudLiveData().setValue(new LoadingState(null, DataState.STATE_INITIALIZE));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.mContext = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        rt0.f(view, "view");
        super.onViewCreated(view, bundle);
        LiveData<LoadingState> loadingDataState = getViewModel().getLoadingDataState();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        loadingDataState.observe(fragmentActivityRequireActivity, new Observer() { // from class: hc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaseFragment.onViewCreated$lambda$0(anonymousClass1, obj);
            }
        });
        if (LeanCloudUtils.Companion.isUsed() && isUsedLeanCloud()) {
            MutableLiveData<LoadingState> leanCloudLiveData = getViewModel().getLeanCloudLiveData();
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            final AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
            leanCloudLiveData.observe(fragmentActivityRequireActivity2, new Observer() { // from class: ic
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    BaseFragment.onViewCreated$lambda$1(anonymousClass2, obj);
                }
            });
        }
        onAllViewCreated(bundle);
    }

    public final void setContainer(ViewGroup viewGroup) {
        this.container = viewGroup;
    }

    public final void setMContext(Context context) {
        this.mContext = context;
    }

    public void showLoading(String str) {
        af2.g("请求中");
    }
}

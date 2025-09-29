package com.cofbro.hymvvmutils.base;

import androidx.lifecycle.MutableLiveData;
import cn.leancloud.command.BlacklistCommandPacket;
import com.cofbro.hymvvmutils.lean.LeanCloudUtils;
import defpackage.a11;
import defpackage.f11;
import defpackage.fx;
import defpackage.hx;
import defpackage.pi2;
import defpackage.rt0;
import defpackage.vz;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public class BaseRepository {
    private final a11 loadingStateLiveData$delegate = f11.a(BaseRepository$loadingStateLiveData$2.INSTANCE);
    private final a11 leanCloudLiveData$delegate = f11.a(new BaseRepository$leanCloudLiveData$2(this));
    private final a11 leanCloudUtils$delegate = f11.a(BaseRepository$leanCloudUtils$2.INSTANCE);

    @vz(c = "com.cofbro.hymvvmutils.base.BaseRepository", f = "BaseRepository.kt", l = {44}, m = "executeRequest")
    /* renamed from: com.cofbro.hymvvmutils.base.BaseRepository$executeRequest$1, reason: invalid class name */
    public static final class AnonymousClass1<T> extends hx {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(fx fxVar) {
            super(fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BaseRepository.this.executeRequest(null, false, null, null, this);
        }
    }

    public static /* synthetic */ Object executeRequest$default(BaseRepository baseRepository, ResponseMutableLiveData responseMutableLiveData, boolean z, String str, Function1 function1, fx fxVar, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: executeRequest");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i & 4) != 0) {
            str = null;
        }
        return baseRepository.executeRequest(responseMutableLiveData, z2, str, function1, fxVar);
    }

    private final <T> boolean isEmptyData(T t) {
        return t == null || ((t instanceof List) && ((List) t).isEmpty());
    }

    public final void executeLCRequest(Function0<pi2> function0) {
        rt0.f(function0, BlacklistCommandPacket.BlacklistCommandOp.BLOCK);
        function0.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00af A[Catch: all -> 0x00bf, Exception -> 0x00c3, TryCatch #8 {Exception -> 0x00c3, all -> 0x00bf, blocks: (B:35:0x00a9, B:37:0x00af, B:39:0x00b9, B:44:0x00c6, B:45:0x00cc), top: B:85:0x00a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cc A[Catch: all -> 0x00bf, Exception -> 0x00c3, TRY_LEAVE, TryCatch #8 {Exception -> 0x00c3, all -> 0x00bf, blocks: (B:35:0x00a9, B:37:0x00af, B:39:0x00b9, B:44:0x00c6, B:45:0x00cc), top: B:85:0x00a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <T> java.lang.Object executeRequest(com.cofbro.hymvvmutils.base.ResponseMutableLiveData<T> r18, boolean r19, java.lang.String r20, kotlin.jvm.functions.Function1<? super defpackage.fx, ? extends java.lang.Object> r21, defpackage.fx r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cofbro.hymvvmutils.base.BaseRepository.executeRequest(com.cofbro.hymvvmutils.base.ResponseMutableLiveData, boolean, java.lang.String, kotlin.jvm.functions.Function1, fx):java.lang.Object");
    }

    public final MutableLiveData<LoadingState> getLeanCloudLiveData() {
        return (MutableLiveData) this.leanCloudLiveData$delegate.getValue();
    }

    public final LeanCloudUtils getLeanCloudUtils() {
        return (LeanCloudUtils) this.leanCloudUtils$delegate.getValue();
    }

    public final MutableLiveData<LoadingState> getLoadingStateLiveData() {
        return (MutableLiveData) this.loadingStateLiveData$delegate.getValue();
    }
}

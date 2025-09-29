package com.cofbro.qian.wrapper.task;

import com.cofbro.hymvvmutils.base.BaseRepository;
import com.cofbro.hymvvmutils.base.ResponseMutableLiveData;
import defpackage.fx;
import defpackage.pi2;
import defpackage.ut0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class TaskRepository extends BaseRepository {
    public static /* synthetic */ Object queryActiveTaskList$default(TaskRepository taskRepository, ResponseMutableLiveData responseMutableLiveData, boolean z, String str, Function1 function1, fx fxVar, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i & 4) != 0) {
            str = null;
        }
        return taskRepository.queryActiveTaskList(responseMutableLiveData, z2, str, function1, fxVar);
    }

    public static /* synthetic */ Object request$default(TaskRepository taskRepository, ResponseMutableLiveData responseMutableLiveData, boolean z, String str, Function1 function1, fx fxVar, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i & 4) != 0) {
            str = null;
        }
        return taskRepository.request(responseMutableLiveData, z2, str, function1, fxVar);
    }

    public final <T> Object queryActiveTaskList(ResponseMutableLiveData<T> responseMutableLiveData, boolean z, String str, Function1<? super fx, ? extends Object> function1, fx fxVar) throws Throwable {
        Object objExecuteRequest = executeRequest(responseMutableLiveData, z, str, function1, fxVar);
        return objExecuteRequest == ut0.c() ? objExecuteRequest : pi2.a;
    }

    public final <T> Object request(ResponseMutableLiveData<T> responseMutableLiveData, boolean z, String str, Function1<? super fx, ? extends Object> function1, fx fxVar) throws Throwable {
        Object objExecuteRequest = executeRequest(responseMutableLiveData, z, str, function1, fxVar);
        return objExecuteRequest == ut0.c() ? objExecuteRequest : pi2.a;
    }
}

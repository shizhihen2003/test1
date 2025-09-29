package cn.leancloud.callback;

import cn.leancloud.LCException;

/* loaded from: classes.dex */
public abstract class ProgressCallback extends LCCallback<Integer> {
    public abstract void done(Integer num);

    @Override // cn.leancloud.callback.LCCallback
    public final void internalDone0(Integer num, LCException lCException) {
        done(num);
    }
}

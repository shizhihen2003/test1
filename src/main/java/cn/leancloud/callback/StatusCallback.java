package cn.leancloud.callback;

import cn.leancloud.LCException;
import cn.leancloud.LCStatus;

/* loaded from: classes.dex */
public abstract class StatusCallback extends LCCallback<LCStatus> {
    public abstract void done(LCStatus lCStatus, LCException lCException);

    @Override // cn.leancloud.callback.LCCallback
    public final void internalDone0(LCStatus lCStatus, LCException lCException) {
        done(lCStatus, lCException);
    }
}

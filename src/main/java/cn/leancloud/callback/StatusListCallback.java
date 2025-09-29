package cn.leancloud.callback;

import cn.leancloud.LCException;
import cn.leancloud.LCStatus;
import java.util.List;

/* loaded from: classes.dex */
public abstract class StatusListCallback extends LCCallback<List<LCStatus>> {
    public abstract void done(List<LCStatus> list, LCException lCException);

    @Override // cn.leancloud.callback.LCCallback
    public final void internalDone0(List<LCStatus> list, LCException lCException) {
        done(list, lCException);
    }
}

package cn.leancloud.im.v2.callback;

import cn.leancloud.LCException;
import cn.leancloud.callback.LCCallback;
import cn.leancloud.im.v2.LCIMException;
import cn.leancloud.im.v2.LCIMMessage;

/* loaded from: classes.dex */
public abstract class LCIMSingleMessageQueryCallback extends LCCallback<LCIMMessage> {
    public abstract void done(LCIMMessage lCIMMessage, LCIMException lCIMException);

    @Override // cn.leancloud.callback.LCCallback
    public final void internalDone0(LCIMMessage lCIMMessage, LCException lCException) {
        done(lCIMMessage, LCIMException.wrapperException(lCException));
    }
}

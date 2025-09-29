package cn.leancloud.im.v2.callback;

import cn.leancloud.LCException;
import cn.leancloud.callback.LCCallback;
import cn.leancloud.im.v2.LCIMMessage;

/* loaded from: classes.dex */
public abstract class LCIMMessageUpdatedCallback extends LCCallback<LCIMMessage> {
    public abstract void done(LCIMMessage lCIMMessage, LCException lCException);

    @Override // cn.leancloud.callback.LCCallback
    public void internalDone0(LCIMMessage lCIMMessage, LCException lCException) {
        done(lCIMMessage, lCException);
    }
}

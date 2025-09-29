package cn.leancloud.im.v2.callback;

import cn.leancloud.LCException;
import cn.leancloud.callback.LCCallback;
import cn.leancloud.im.v2.messages.LCIMRecalledMessage;

/* loaded from: classes.dex */
public abstract class LCIMMessageRecalledCallback extends LCCallback<LCIMRecalledMessage> {
    public abstract void done(LCIMRecalledMessage lCIMRecalledMessage, LCException lCException);

    @Override // cn.leancloud.callback.LCCallback
    public void internalDone0(LCIMRecalledMessage lCIMRecalledMessage, LCException lCException) {
        done(lCIMRecalledMessage, lCException);
    }
}

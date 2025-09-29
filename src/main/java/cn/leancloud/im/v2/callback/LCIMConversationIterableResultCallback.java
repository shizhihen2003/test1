package cn.leancloud.im.v2.callback;

import cn.leancloud.LCException;
import cn.leancloud.callback.LCCallback;
import cn.leancloud.im.v2.LCIMException;

/* loaded from: classes.dex */
public abstract class LCIMConversationIterableResultCallback extends LCCallback<LCIMConversationIterableResult> {
    public abstract void done(LCIMConversationIterableResult lCIMConversationIterableResult, LCIMException lCIMException);

    @Override // cn.leancloud.callback.LCCallback
    public final void internalDone0(LCIMConversationIterableResult lCIMConversationIterableResult, LCException lCException) {
        done(lCIMConversationIterableResult, LCIMException.wrapperException(lCException));
    }
}

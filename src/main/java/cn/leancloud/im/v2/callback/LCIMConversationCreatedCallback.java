package cn.leancloud.im.v2.callback;

import cn.leancloud.LCException;
import cn.leancloud.callback.LCCallback;
import cn.leancloud.im.v2.LCIMConversation;
import cn.leancloud.im.v2.LCIMException;

/* loaded from: classes.dex */
public abstract class LCIMConversationCreatedCallback extends LCCallback<LCIMConversation> {
    public abstract void done(LCIMConversation lCIMConversation, LCIMException lCIMException);

    @Override // cn.leancloud.callback.LCCallback
    public final void internalDone0(LCIMConversation lCIMConversation, LCException lCException) {
        done(lCIMConversation, LCIMException.wrapperException(lCException));
    }
}

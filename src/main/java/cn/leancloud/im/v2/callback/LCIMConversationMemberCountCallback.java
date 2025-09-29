package cn.leancloud.im.v2.callback;

import cn.leancloud.LCException;
import cn.leancloud.callback.LCCallback;
import cn.leancloud.im.v2.LCIMException;

/* loaded from: classes.dex */
public abstract class LCIMConversationMemberCountCallback extends LCCallback<Integer> {
    public abstract void done(Integer num, LCIMException lCIMException);

    @Override // cn.leancloud.callback.LCCallback
    public final void internalDone0(Integer num, LCException lCException) {
        done(num, LCIMException.wrapperException(lCException));
    }
}

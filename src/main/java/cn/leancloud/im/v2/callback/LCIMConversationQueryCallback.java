package cn.leancloud.im.v2.callback;

import cn.leancloud.LCException;
import cn.leancloud.callback.LCCallback;
import cn.leancloud.im.v2.LCIMConversation;
import cn.leancloud.im.v2.LCIMException;
import java.util.List;

/* loaded from: classes.dex */
public abstract class LCIMConversationQueryCallback extends LCCallback<List<LCIMConversation>> {
    public abstract void done(List<LCIMConversation> list, LCIMException lCIMException);

    @Override // cn.leancloud.callback.LCCallback
    public final void internalDone0(List<LCIMConversation> list, LCException lCException) {
        done(list, LCIMException.wrapperException(lCException));
    }
}

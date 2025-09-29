package cn.leancloud.im.v2.callback;

import cn.leancloud.LCException;
import cn.leancloud.callback.LCCallback;
import cn.leancloud.im.v2.LCIMException;
import cn.leancloud.im.v2.LCIMMessage;
import java.util.List;

/* loaded from: classes.dex */
public abstract class LCIMMessagesQueryCallback extends LCCallback<List<LCIMMessage>> {
    public abstract void done(List<LCIMMessage> list, LCIMException lCIMException);

    @Override // cn.leancloud.callback.LCCallback
    public final void internalDone0(List<LCIMMessage> list, LCException lCException) {
        done(list, LCIMException.wrapperException(lCException));
    }
}

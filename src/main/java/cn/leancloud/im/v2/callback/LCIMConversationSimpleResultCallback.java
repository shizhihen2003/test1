package cn.leancloud.im.v2.callback;

import cn.leancloud.LCException;
import cn.leancloud.callback.LCCallback;
import cn.leancloud.im.v2.LCIMException;
import java.util.List;

/* loaded from: classes.dex */
public abstract class LCIMConversationSimpleResultCallback extends LCCallback<List<String>> {
    public abstract void done(List<String> list, LCIMException lCIMException);

    @Override // cn.leancloud.callback.LCCallback
    public final void internalDone0(List<String> list, LCException lCException) {
        done(list, LCIMException.wrapperException(lCException));
    }
}

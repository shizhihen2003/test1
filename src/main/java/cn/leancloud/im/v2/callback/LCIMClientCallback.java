package cn.leancloud.im.v2.callback;

import cn.leancloud.LCException;
import cn.leancloud.callback.LCCallback;
import cn.leancloud.im.v2.LCIMClient;
import cn.leancloud.im.v2.LCIMException;

/* loaded from: classes.dex */
public abstract class LCIMClientCallback extends LCCallback<LCIMClient> {
    public abstract void done(LCIMClient lCIMClient, LCIMException lCIMException);

    @Override // cn.leancloud.callback.LCCallback
    public void internalDone0(LCIMClient lCIMClient, LCException lCException) {
        done(lCIMClient, LCIMException.wrapperException(lCException));
    }
}

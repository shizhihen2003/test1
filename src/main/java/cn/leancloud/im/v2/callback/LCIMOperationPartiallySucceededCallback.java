package cn.leancloud.im.v2.callback;

import cn.leancloud.LCException;
import cn.leancloud.callback.LCCallback;
import cn.leancloud.im.v2.Conversation;
import cn.leancloud.im.v2.LCIMException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class LCIMOperationPartiallySucceededCallback extends LCCallback<Map<String, Object>> {
    public abstract void done(LCIMException lCIMException, List<String> list, List<LCIMOperationFailure> list2);

    @Override // cn.leancloud.callback.LCCallback
    public final void internalDone0(Map<String, Object> map, LCException lCException) {
        if (lCException != null) {
            done(LCIMException.wrapperException(lCException), null, null);
        } else {
            if (map == null) {
                done(null, null, null);
                return;
            }
            String[] strArr = (String[]) map.get(Conversation.callbackConvMemberPartial_SUCC);
            done(null, Arrays.asList(strArr), (ArrayList) map.get(Conversation.callbackConvMemberPartial_FAIL));
        }
    }
}

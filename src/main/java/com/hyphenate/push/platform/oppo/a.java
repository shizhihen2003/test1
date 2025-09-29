package com.hyphenate.push.platform.oppo;

import android.content.Context;
import com.heytap.msp.push.HeytapPushManager;
import com.heytap.msp.push.callback.ICallBackResultService;
import com.hyphenate.push.EMPushConfig;
import com.hyphenate.push.EMPushHelper;
import com.hyphenate.push.EMPushType;

/* loaded from: classes2.dex */
public class a extends com.hyphenate.push.platform.a {
    private static final String a = "EMOppoPush";

    @Override // com.hyphenate.push.platform.a
    public String a(EMPushConfig eMPushConfig) {
        return eMPushConfig.getOppoAppKey();
    }

    @Override // com.hyphenate.push.platform.a
    public EMPushType b() {
        return EMPushType.OPPOPUSH;
    }

    @Override // com.hyphenate.push.platform.a
    public void b(Context context) {
    }

    @Override // com.hyphenate.push.platform.a
    public void b(Context context, EMPushConfig eMPushConfig) {
        if (HeytapPushManager.isSupportPush()) {
            HeytapPushManager.register(context, eMPushConfig.getOppoAppKey(), eMPushConfig.getOppoAppSecret(), new ICallBackResultService() { // from class: com.hyphenate.push.platform.oppo.EMOppoPush$1
                public void onGetNotificationStatus(int i, int i2) {
                }

                public void onGetPushStatus(int i, int i2) {
                }

                public void onRegister(int i, String str) {
                    if (i == 0) {
                        EMPushHelper.getInstance().onReceiveToken(this.this$0.b(), str);
                    } else {
                        EMPushHelper.getInstance().onErrorResponse(this.this$0.b(), i);
                    }
                }

                public void onSetPushTime(int i, String str) {
                }

                public void onUnRegister(int i) {
                }
            });
        } else {
            EMPushHelper.getInstance().onErrorResponse(b(), 900L);
        }
    }
}

package com.hyphenate.push.platform.vivo;

import android.content.Context;
import com.hyphenate.push.EMPushConfig;
import com.hyphenate.push.EMPushHelper;
import com.hyphenate.push.EMPushType;
import com.vivo.push.IPushActionListener;
import com.vivo.push.PushClient;

/* loaded from: classes2.dex */
public class a extends com.hyphenate.push.platform.a {
    private static final String a = "EMVivoPush";

    @Override // com.hyphenate.push.platform.a
    public String a(EMPushConfig eMPushConfig) {
        return eMPushConfig.getVivoAppId() + "#" + eMPushConfig.getVivoAppKey();
    }

    @Override // com.hyphenate.push.platform.a
    public EMPushType b() {
        return EMPushType.VIVOPUSH;
    }

    @Override // com.hyphenate.push.platform.a
    public void b(Context context) {
    }

    @Override // com.hyphenate.push.platform.a
    public void b(final Context context, EMPushConfig eMPushConfig) {
        if (!PushClient.getInstance(context).isSupport()) {
            EMPushHelper.getInstance().onErrorResponse(b(), 900L);
        } else {
            PushClient.getInstance(context).initialize();
            PushClient.getInstance(context).turnOnPush(new IPushActionListener() { // from class: com.hyphenate.push.platform.vivo.EMVivoPush$1
                public void onStateChanged(int i) {
                    if (i != 0) {
                        EMPushHelper.getInstance().onErrorResponse(this.this$0.b(), i);
                    } else {
                        EMPushHelper.getInstance().onReceiveToken(this.this$0.b(), PushClient.getInstance(context).getRegId());
                    }
                }
            });
        }
    }
}

package com.hyphenate.push.platform.meizu;

import android.content.Context;
import com.hyphenate.push.EMPushHelper;
import com.hyphenate.push.EMPushType;
import com.meizu.cloud.pushsdk.MzPushMessageReceiver;
import com.meizu.cloud.pushsdk.handler.MzPushMessage;
import com.meizu.cloud.pushsdk.platform.message.PushSwitchStatus;
import com.meizu.cloud.pushsdk.platform.message.RegisterStatus;
import com.meizu.cloud.pushsdk.platform.message.SubAliasStatus;
import com.meizu.cloud.pushsdk.platform.message.SubTagsStatus;
import com.meizu.cloud.pushsdk.platform.message.UnRegisterStatus;

/* loaded from: classes2.dex */
public class EMMzMsgReceiver extends MzPushMessageReceiver {
    public void onNotificationClicked(Context context, MzPushMessage mzPushMessage) {
        StringBuilder sb = new StringBuilder();
        sb.append("onNotificationClicked: ");
        sb.append(mzPushMessage.toString());
    }

    public void onNotificationDeleted(Context context, MzPushMessage mzPushMessage) {
        StringBuilder sb = new StringBuilder();
        sb.append("onNotificationDeleted: ");
        sb.append(mzPushMessage.toString());
    }

    public void onPushStatus(Context context, PushSwitchStatus pushSwitchStatus) {
    }

    public void onRegister(Context context, String str) {
    }

    public void onRegisterStatus(Context context, RegisterStatus registerStatus) {
        String pushId = registerStatus.getPushId();
        StringBuilder sb = new StringBuilder();
        sb.append("pushId: ");
        sb.append(pushId);
        EMPushHelper.getInstance().onReceiveToken(EMPushType.MEIZUPUSH, pushId);
    }

    public void onSubAliasStatus(Context context, SubAliasStatus subAliasStatus) {
    }

    public void onSubTagsStatus(Context context, SubTagsStatus subTagsStatus) {
    }

    public void onUnRegister(Context context, boolean z) {
    }

    public void onUnRegisterStatus(Context context, UnRegisterStatus unRegisterStatus) {
    }
}

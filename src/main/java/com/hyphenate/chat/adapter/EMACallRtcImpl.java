package com.hyphenate.chat.adapter;

import com.hyphenate.chat.EMCallManager;
import com.hyphenate.util.EMLog;
import com.superrtc.sdk.RtcConnection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class EMACallRtcImpl implements EMACallRtcInterface {
    public static final String TAG = "EMACallRtcImpl";
    EMCallManager callManager;
    RtcConnection rtcConnection;

    @Override // com.hyphenate.chat.adapter.EMACallRtcInterface
    public void answer() {
        this.rtcConnection.answer();
    }

    @Override // com.hyphenate.chat.adapter.EMACallRtcInterface
    public void createOffer() {
        this.rtcConnection.createOffer();
    }

    public RtcConnection getConnection() {
        return this.rtcConnection;
    }

    @Override // com.hyphenate.chat.adapter.EMACallRtcInterface
    public String getDefaultConfig(int i) {
        new JSONObject();
        return "{}";
    }

    @Override // com.hyphenate.chat.adapter.EMACallRtcInterface
    public String getRtcId() {
        return this.rtcConnection.getName();
    }

    @Override // com.hyphenate.chat.adapter.EMACallRtcInterface
    public String getRtcReport() {
        RtcConnection rtcConnection = this.rtcConnection;
        if (rtcConnection == null) {
            return "";
        }
        try {
            return rtcConnection.getReportString();
        } catch (JSONException e) {
            e.printStackTrace();
            return e.toString();
        }
    }

    @Override // com.hyphenate.chat.adapter.EMACallRtcInterface
    public String getSubConfig() {
        return "{}";
    }

    @Override // com.hyphenate.chat.adapter.EMACallRtcInterface
    public void hangup() {
        EMLog.d(TAG, "hangup");
        RtcConnection rtcConnection = this.rtcConnection;
        if (rtcConnection == null) {
            EMLog.d(TAG, "Inactive call! Do need not hangup!");
        } else {
            rtcConnection.hangup();
            this.rtcConnection = null;
        }
    }

    @Override // com.hyphenate.chat.adapter.EMACallRtcInterface
    public void setConfigJson(String str) {
        this.rtcConnection.setConfigure(str);
    }

    @Override // com.hyphenate.chat.adapter.EMACallRtcInterface
    public void setRemoteJson(String str) {
        try {
            this.rtcConnection.setRemoteJson(new String(str));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setRtcConnection(EMCallManager eMCallManager, RtcConnection rtcConnection) {
        this.callManager = eMCallManager;
        this.rtcConnection = rtcConnection;
    }

    @Override // com.hyphenate.chat.adapter.EMACallRtcInterface
    public void setStatsEnable(boolean z) {
        this.rtcConnection.setStatsEnable(z);
    }
}

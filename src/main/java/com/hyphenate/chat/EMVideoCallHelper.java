package com.hyphenate.chat;

import com.hyphenate.chat.adapter.EMACallRtcListenerDelegate;
import com.superrtc.sdk.RtcConnection;

/* loaded from: classes2.dex */
public class EMVideoCallHelper {

    public enum CallType {
        audio,
        video
    }

    @Deprecated
    public int getLocalAudioBitrate() {
        RtcConnection.RtcStatistics statistics;
        RtcConnection.Listener listener = EMClient.getInstance().callManager().mRtcListener;
        if (listener == null || !(listener instanceof EMACallRtcListenerDelegate) || (statistics = ((EMACallRtcListenerDelegate) listener).getStatistics()) == null) {
            return 0;
        }
        return statistics.localAudioBps;
    }

    @Deprecated
    public int getLocalBitrate() {
        RtcConnection.RtcStatistics statistics;
        RtcConnection.Listener listener = EMClient.getInstance().callManager().mRtcListener;
        if (listener == null || !(listener instanceof EMACallRtcListenerDelegate) || (statistics = ((EMACallRtcListenerDelegate) listener).getStatistics()) == null) {
            return 0;
        }
        return statistics.localVideoActualBps;
    }

    @Deprecated
    public int getRemoteAudioBitrate() {
        RtcConnection.RtcStatistics statistics;
        RtcConnection.Listener listener = EMClient.getInstance().callManager().mRtcListener;
        if (listener == null || !(listener instanceof EMACallRtcListenerDelegate) || (statistics = ((EMACallRtcListenerDelegate) listener).getStatistics()) == null) {
            return 0;
        }
        return statistics.remoteAudioBps;
    }

    @Deprecated
    public int getRemoteBitrate() {
        RtcConnection.RtcStatistics statistics;
        RtcConnection.Listener listener = EMClient.getInstance().callManager().mRtcListener;
        if (listener == null || !(listener instanceof EMACallRtcListenerDelegate) || (statistics = ((EMACallRtcListenerDelegate) listener).getStatistics()) == null) {
            return 0;
        }
        return statistics.remoteVideoBps;
    }

    @Deprecated
    public int getVideoFrameRate() {
        RtcConnection.RtcStatistics statistics;
        RtcConnection.Listener listener = EMClient.getInstance().callManager().mRtcListener;
        if (listener == null || !(listener instanceof EMACallRtcListenerDelegate) || (statistics = ((EMACallRtcListenerDelegate) listener).getStatistics()) == null) {
            return 0;
        }
        return statistics.remoteFps;
    }

    public int getVideoHeight() {
        RtcConnection.RtcStatistics statistics;
        RtcConnection.Listener listener = EMClient.getInstance().callManager().mRtcListener;
        if (listener == null || !(listener instanceof EMACallRtcListenerDelegate) || (statistics = ((EMACallRtcListenerDelegate) listener).getStatistics()) == null) {
            return 0;
        }
        return statistics.remoteHeight;
    }

    @Deprecated
    public int getVideoLatency() {
        RtcConnection.RtcStatistics statistics;
        RtcConnection.Listener listener = EMClient.getInstance().callManager().mRtcListener;
        if (listener == null || !(listener instanceof EMACallRtcListenerDelegate) || (statistics = ((EMACallRtcListenerDelegate) listener).getStatistics()) == null) {
            return 0;
        }
        return statistics.localVideoRtt;
    }

    @Deprecated
    public int getVideoLostRate() {
        RtcConnection.RtcStatistics statistics;
        RtcConnection.Listener listener = EMClient.getInstance().callManager().mRtcListener;
        if (listener == null || !(listener instanceof EMACallRtcListenerDelegate) || (statistics = ((EMACallRtcListenerDelegate) listener).getStatistics()) == null) {
            return 0;
        }
        return statistics.remoteVideoPacketsLostrate;
    }

    public int getVideoWidth() {
        RtcConnection.RtcStatistics statistics;
        RtcConnection.Listener listener = EMClient.getInstance().callManager().mRtcListener;
        if (listener == null || !(listener instanceof EMACallRtcListenerDelegate) || (statistics = ((EMACallRtcListenerDelegate) listener).getStatistics()) == null) {
            return 0;
        }
        return statistics.remoteWidth;
    }

    public void setPreferMovFormatEnable(boolean z) {
        RtcConnection.setGlobalVideoCodec(z ? "H264" : null);
    }
}

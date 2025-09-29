package com.hyphenate.chat;

import com.hyphenate.chat.EMConferenceManager;

/* loaded from: classes2.dex */
public class EMRoomConfig {
    EMConferenceManager.EMConferenceType confrTyp;
    private String ext;
    private boolean isMergeRecord;
    private boolean isRecord;
    private boolean isSupportMiniProgram;
    private EMLiveConfig liveConfig;
    private int maxAudienceCount;
    private int maxPubDesktopCount;
    private int maxTalkerCount;
    private int maxVideoCount;
    private String nickName;

    public EMRoomConfig() {
        this.confrTyp = EMConferenceManager.EMConferenceType.SmallCommunication;
        this.isSupportMiniProgram = false;
        this.isRecord = false;
        this.isMergeRecord = false;
        this.nickName = null;
        this.ext = null;
        this.maxTalkerCount = -1;
        this.maxVideoCount = -1;
        this.maxAudienceCount = -1;
        this.maxPubDesktopCount = -1;
        this.liveConfig = null;
    }

    public EMConferenceManager.EMConferenceType getConfrTyp() {
        return this.confrTyp;
    }

    public String getExt() {
        return this.ext;
    }

    public EMLiveConfig getLiveConfig() {
        return this.liveConfig;
    }

    public int getMaxAudienceCount() {
        return this.maxAudienceCount;
    }

    public int getMaxPubDesktopCount() {
        return this.maxPubDesktopCount;
    }

    public int getMaxTalkerCount() {
        return this.maxTalkerCount;
    }

    public int getMaxVideoCount() {
        return this.maxVideoCount;
    }

    public String getNickName() {
        return this.nickName;
    }

    public boolean isMergeRecord() {
        return this.isMergeRecord;
    }

    public boolean isRecord() {
        return this.isRecord;
    }

    public boolean isSupportMiniProgram() {
        return this.isSupportMiniProgram;
    }

    public void setConfrTyp(EMConferenceManager.EMConferenceType eMConferenceType) {
        this.confrTyp = eMConferenceType;
    }

    public void setExt(String str) {
        this.ext = str;
    }

    public void setLiveConfig(EMLiveConfig eMLiveConfig) {
        this.liveConfig = eMLiveConfig;
    }

    public void setMaxAudienceCount(int i) {
        this.maxAudienceCount = i;
    }

    public void setMaxPubDesktopCount(int i) {
        this.maxPubDesktopCount = i;
    }

    public void setMaxTalkerCount(int i) {
        this.maxTalkerCount = i;
    }

    public void setMaxVideoCount(int i) {
        this.maxVideoCount = i;
    }

    public void setMergeRecord(boolean z) {
        this.isMergeRecord = z;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }

    public void setRecord(boolean z) {
        this.isRecord = z;
    }

    public void setSupportMiniProgram(boolean z) {
        this.isSupportMiniProgram = z;
    }

    public EMRoomConfig(EMConferenceManager.EMConferenceType eMConferenceType, boolean z, boolean z2, boolean z3, String str, String str2, int i, int i2, int i3, int i4) {
        EMConferenceManager.EMConferenceType eMConferenceType2 = EMConferenceManager.EMConferenceType.SmallCommunication;
        this.liveConfig = null;
        this.confrTyp = eMConferenceType;
        this.isSupportMiniProgram = z;
        this.isRecord = z2;
        this.isMergeRecord = z3;
        this.nickName = str;
        this.ext = str2;
        this.maxTalkerCount = i;
        this.maxVideoCount = i2;
        this.maxAudienceCount = i3;
        this.maxPubDesktopCount = i4;
    }
}

package com.hyphenate.chat.adapter;

import java.util.List;

/* loaded from: classes2.dex */
public interface EMAChatRoomManagerListenerInterface {
    void onAddAdmin(EMAChatRoom eMAChatRoom, String str);

    void onAddMuteList(EMAChatRoom eMAChatRoom, List<String> list, long j);

    void onAllMemberMuteStateChanged(EMAChatRoom eMAChatRoom, boolean z);

    void onAnnouncementChanged(EMAChatRoom eMAChatRoom, String str);

    void onLeaveChatRoom(EMAChatRoom eMAChatRoom, int i);

    void onMemberJoinedChatRoom(EMAChatRoom eMAChatRoom, String str);

    void onMemberLeftChatRoom(EMAChatRoom eMAChatRoom, String str);

    void onOwnerChanged(EMAChatRoom eMAChatRoom, String str, String str2);

    void onRemoveAdmin(EMAChatRoom eMAChatRoom, String str);

    void onRemoveMutes(EMAChatRoom eMAChatRoom, List<String> list);

    void onWhiteListAdded(EMAChatRoom eMAChatRoom, List<String> list);

    void onWhiteListRemoved(EMAChatRoom eMAChatRoom, List<String> list);
}

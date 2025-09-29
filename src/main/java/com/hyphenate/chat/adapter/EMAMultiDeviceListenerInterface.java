package com.hyphenate.chat.adapter;

import java.util.List;

/* loaded from: classes2.dex */
public interface EMAMultiDeviceListenerInterface {
    void onContactEvent(int i, String str, String str2);

    void onGroupEvent(int i, String str, List<String> list);
}

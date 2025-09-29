package com.hyphenate.chat;

import android.util.Pair;
import cn.leancloud.im.v2.Conversation;
import com.hyphenate.cloud.EMHttpClient;
import com.hyphenate.cloud.HttpClientConfig;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.util.EMLog;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
class EMExtraService {
    private static final String TAG = "EMExtraService";
    private static final EMExtraService me = new EMExtraService();

    public static EMExtraService getInstance() {
        return me;
    }

    public List<EMContact> getRobotsFromServer() throws HyphenateException, JSONException {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        try {
            Pair<Integer, String> pairSendRequestWithToken = EMHttpClient.getInstance().sendRequestWithToken(HttpClientConfig.getBaseUrlByAppKey() + "/robots", null, EMHttpClient.GET);
            if (pairSendRequestWithToken == null || ((Integer) pairSendRequestWithToken.first).intValue() != 200) {
                if (pairSendRequestWithToken != null) {
                    str = TAG;
                    str2 = "getRobotUsers resp statusCode:" + pairSendRequestWithToken.first;
                } else {
                    str = TAG;
                    str2 = "getRobotUsers resp result is null";
                }
                EMLog.e(str, str2);
            } else {
                JSONObject jSONObject = new JSONObject((String) pairSendRequestWithToken.second);
                if (jSONObject.has("entities")) {
                    JSONArray jSONArray = jSONObject.getJSONArray("entities");
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        EMContact eMContact = new EMContact();
                        eMContact.username = jSONObject2.getString("username").toLowerCase();
                        if (jSONObject2.has(Conversation.NAME)) {
                            eMContact.nick = jSONObject2.getString(Conversation.NAME);
                        }
                        if (jSONObject2.has("activated") && jSONObject2.getBoolean("activated")) {
                            arrayList.add(eMContact);
                        }
                    }
                }
            }
            return arrayList;
        } catch (HyphenateException e) {
            throw e;
        } catch (JSONException e2) {
            throw new HyphenateException(e2.getMessage());
        }
    }
}

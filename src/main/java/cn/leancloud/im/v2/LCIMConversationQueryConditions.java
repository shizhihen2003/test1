package cn.leancloud.im.v2;

import cn.leancloud.query.QueryConditions;
import cn.leancloud.utils.StringUtil;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class LCIMConversationQueryConditions extends QueryConditions {
    private static final int Flag_Compact = 1;
    private static final int Flag_WithLastMessage = 2;
    private boolean isWithLastMessageRefreshed = false;
    private boolean isCompact = false;
    private List<String> tempConvIds = null;

    @Override // cn.leancloud.query.QueryConditions
    public Map<String, String> assembleParameters() {
        Map<String, String> mapAssembleParameters = super.assembleParameters();
        List<String> list = this.tempConvIds;
        if (list != null && !list.isEmpty()) {
            mapAssembleParameters.put(Conversation.QUERY_PARAM_TEMPCONV, StringUtil.join(",", this.tempConvIds));
        }
        int i = this.isWithLastMessageRefreshed ? 2 : 0;
        if (this.isCompact) {
            i++;
        }
        return assembleParameters(mapAssembleParameters, i);
    }

    public boolean isWithLastMessagesRefreshed() {
        return this.isWithLastMessageRefreshed;
    }

    public void setCompact(boolean z) {
        this.isCompact = z;
    }

    public void setTempConversationIds(List<String> list) {
        this.tempConvIds = list;
    }

    public void setWithLastMessagesRefreshed(boolean z) {
        this.isWithLastMessageRefreshed = z;
    }

    public static boolean isWithLastMessagesRefreshed(int i) {
        return (i & 2) == 2;
    }

    public static Map<String, String> assembleParameters(Map<String, String> map, int i) {
        if (map == null) {
            return null;
        }
        if ((i & 1) == 1) {
            map.put(Conversation.QUERY_PARAM_COMPACT, Boolean.toString(true));
        } else {
            map.remove(Conversation.QUERY_PARAM_COMPACT);
        }
        if ((i & 2) == 2) {
            map.put("last_message", Boolean.toString(true));
        } else {
            map.remove("last_message");
        }
        return map;
    }
}

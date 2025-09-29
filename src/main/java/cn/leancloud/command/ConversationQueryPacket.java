package cn.leancloud.command;

import cn.leancloud.Messages;
import cn.leancloud.im.v2.Conversation;
import cn.leancloud.im.v2.LCIMClient;
import cn.leancloud.json.JSON;
import cn.leancloud.utils.StringUtil;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes.dex */
public class ConversationQueryPacket extends PeerBasedCommandPacket {
    Map<String, Object> queryParams;

    public ConversationQueryPacket() {
        setCmd(ConversationControlPacket.CONVERSATION_CMD);
    }

    public static ConversationQueryPacket getConversationQueryPacket(String str, Map<String, Object> map, int i) {
        ConversationQueryPacket conversationQueryPacket = new ConversationQueryPacket();
        if (LCIMClient.getClientsCount() > 1) {
            conversationQueryPacket.setPeerId(str);
        }
        conversationQueryPacket.queryParams = map;
        conversationQueryPacket.setRequestId(i);
        return conversationQueryPacket;
    }

    public Messages.ConvCommand getConvCommand() {
        Messages.ConvCommand.Builder builderNewBuilder = Messages.ConvCommand.newBuilder();
        Map<String, Object> map = this.queryParams;
        if (map != null && !map.isEmpty()) {
            Object obj = this.queryParams.get(Conversation.QUERY_PARAM_TEMPCONV);
            if (obj != null && !StringUtil.isEmpty(obj.toString())) {
                builderNewBuilder.addAllTempConvIds(Arrays.asList(obj.toString().split(",")));
            }
            Object obj2 = this.queryParams.get("order");
            if (obj2 != null && !StringUtil.isEmpty(obj2.toString())) {
                builderNewBuilder.setSort(obj2.toString());
            }
            Object obj3 = this.queryParams.get(Conversation.QUERY_PARAM_OFFSET);
            if (obj3 != null && !StringUtil.isEmpty(obj3.toString())) {
                builderNewBuilder.setSkip(Integer.parseInt(obj3.toString()));
            }
            Object obj4 = this.queryParams.get("limit");
            if (obj4 != null && !StringUtil.isEmpty(obj4.toString())) {
                builderNewBuilder.setLimit(Integer.parseInt(obj4.toString()));
            }
            Object obj5 = this.queryParams.get(Conversation.QUERY_PARAM_WHERE);
            if (obj5 != null && !StringUtil.isEmpty(obj5.toString())) {
                Messages.JsonObjectMessage.Builder builderNewBuilder2 = Messages.JsonObjectMessage.newBuilder();
                if (obj5 instanceof String) {
                    builderNewBuilder2.setData((String) obj5);
                } else {
                    builderNewBuilder2.setData(JSON.toJSONString(obj5));
                }
                builderNewBuilder.setWhere(builderNewBuilder2);
            }
            Object obj6 = this.queryParams.get("last_message");
            int i = (obj6 == null || StringUtil.isEmpty(obj6.toString()) || !Boolean.parseBoolean(obj6.toString())) ? 0 : 2;
            Object obj7 = this.queryParams.get(Conversation.QUERY_PARAM_COMPACT);
            if (obj7 != null && !StringUtil.isEmpty(obj7.toString()) && Boolean.parseBoolean(obj7.toString())) {
                i |= 1;
            }
            if (i > 0) {
                builderNewBuilder.setFlag(i);
            }
        }
        return builderNewBuilder.build();
    }

    @Override // cn.leancloud.command.PeerBasedCommandPacket, cn.leancloud.command.CommandPacket
    public Messages.GenericCommand.Builder getGenericCommandBuilder() {
        Messages.GenericCommand.Builder genericCommandBuilder = super.getGenericCommandBuilder();
        genericCommandBuilder.setConvMessage(getConvCommand());
        genericCommandBuilder.setOp(Messages.OpType.valueOf("query"));
        return genericCommandBuilder;
    }
}

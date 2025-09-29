package cn.leancloud.command;

import cn.leancloud.Messages;
import cn.leancloud.im.v2.Conversation;
import cn.leancloud.im.v2.LCIMClient;
import cn.leancloud.im.v2.LCIMMessageOption;
import cn.leancloud.utils.StringUtil;
import com.google.protobuf.ByteString;
import java.util.List;

/* loaded from: classes.dex */
public class ConversationDirectMessagePacket extends PeerBasedCommandPacket {
    String conversationId;
    LCIMMessageOption messageOption;
    String message = null;
    boolean mentionAll = false;
    List<String> mentionList = null;
    String messageToken = null;
    ByteString binaryMessage = null;

    public ConversationDirectMessagePacket() {
        setCmd(Conversation.PARAM_MESSAGE_QUERY_DIRECT);
    }

    public static ConversationDirectMessagePacket getConversationMessagePacket(String str, String str2, String str3, byte[] bArr, boolean z, List<String> list, LCIMMessageOption lCIMMessageOption, int i) {
        ConversationDirectMessagePacket conversationDirectMessagePacket = new ConversationDirectMessagePacket();
        if (LCIMClient.getClientsCount() > 1) {
            conversationDirectMessagePacket.setPeerId(str);
        }
        conversationDirectMessagePacket.setConversationId(str2);
        conversationDirectMessagePacket.setRequestId(i);
        conversationDirectMessagePacket.setMessageOption(lCIMMessageOption);
        conversationDirectMessagePacket.setMessage(str3);
        conversationDirectMessagePacket.setMentionAll(z);
        conversationDirectMessagePacket.setMentionList(list);
        conversationDirectMessagePacket.setBinaryMessage(bArr);
        return conversationDirectMessagePacket;
    }

    private void setMessageOption(LCIMMessageOption lCIMMessageOption) {
        this.messageOption = lCIMMessageOption;
    }

    public String getConversationId() {
        return this.conversationId;
    }

    public Messages.DirectCommand getDirectCommand() {
        Messages.DirectCommand.Builder builderNewBuilder = Messages.DirectCommand.newBuilder();
        String str = this.message;
        if (str != null) {
            builderNewBuilder.setMsg(str);
        }
        builderNewBuilder.setCid(this.conversationId);
        boolean z = this.mentionAll;
        if (z) {
            builderNewBuilder.setMentionAll(z);
        }
        List<String> list = this.mentionList;
        if (list != null && list.size() > 0) {
            builderNewBuilder.addAllMentionPids(this.mentionList);
        }
        LCIMMessageOption lCIMMessageOption = this.messageOption;
        if (lCIMMessageOption != null) {
            if (lCIMMessageOption.isReceipt()) {
                builderNewBuilder.setR(true);
            }
            if (this.messageOption.isTransient()) {
                builderNewBuilder.setTransient(true);
            }
            String pushData = this.messageOption.getPushData();
            if (!StringUtil.isEmpty(pushData)) {
                builderNewBuilder.setPushData(pushData);
            }
            if (this.messageOption.isWill()) {
                builderNewBuilder.setWill(true);
            }
        }
        if (!StringUtil.isEmpty(this.messageToken)) {
            builderNewBuilder.setDt(this.messageToken);
        }
        ByteString byteString = this.binaryMessage;
        if (byteString != null) {
            builderNewBuilder.setBinaryMsg(byteString);
        }
        return builderNewBuilder.build();
    }

    @Override // cn.leancloud.command.PeerBasedCommandPacket, cn.leancloud.command.CommandPacket
    public Messages.GenericCommand.Builder getGenericCommandBuilder() {
        Messages.GenericCommand.Builder genericCommandBuilder = super.getGenericCommandBuilder();
        genericCommandBuilder.setDirectMessage(getDirectCommand());
        LCIMMessageOption lCIMMessageOption = this.messageOption;
        if (lCIMMessageOption != null && lCIMMessageOption.getPriority() != null) {
            genericCommandBuilder.setPriority(this.messageOption.getPriority().getNumber());
        }
        return genericCommandBuilder;
    }

    public List<String> getMentionList() {
        return this.mentionList;
    }

    public String getMessage() {
        return this.message;
    }

    public boolean isMentionAll() {
        return this.mentionAll;
    }

    public void setBinaryMessage(byte[] bArr) {
        if (bArr == null) {
            this.binaryMessage = null;
        } else {
            this.binaryMessage = ByteString.copyFrom(bArr);
        }
    }

    public void setConversationId(String str) {
        this.conversationId = str;
    }

    public void setMentionAll(boolean z) {
        this.mentionAll = z;
    }

    public void setMentionList(List<String> list) {
        this.mentionList = list;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public static ConversationDirectMessagePacket getConversationMessagePacket(String str, String str2, String str3, byte[] bArr, boolean z, List<String> list, String str4, LCIMMessageOption lCIMMessageOption, int i) {
        ConversationDirectMessagePacket conversationMessagePacket = getConversationMessagePacket(str, str2, str3, bArr, z, list, lCIMMessageOption, i);
        conversationMessagePacket.messageToken = str4;
        return conversationMessagePacket;
    }
}

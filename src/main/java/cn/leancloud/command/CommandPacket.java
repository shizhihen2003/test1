package cn.leancloud.command;

import cn.leancloud.Messages;
import cn.leancloud.utils.StringUtil;

/* loaded from: classes.dex */
public class CommandPacket {
    public static final int UNSUPPORTED_OPERATION = -65537;
    private String appId;
    private String cmd;
    private String installationId;
    private int requestId = UNSUPPORTED_OPERATION;

    public String getAppId() {
        return this.appId;
    }

    public String getCmd() {
        return this.cmd;
    }

    public Messages.GenericCommand getGenericCommand() {
        return getGenericCommandBuilder().build();
    }

    public Messages.GenericCommand.Builder getGenericCommandBuilder() {
        Messages.GenericCommand.Builder builderNewBuilder = Messages.GenericCommand.newBuilder();
        if (!StringUtil.isEmpty(this.appId)) {
            builderNewBuilder.setAppId(this.appId);
        }
        builderNewBuilder.setCmd(Messages.CommandType.valueOf(getCmd()));
        if (getInstallationId() != null) {
            builderNewBuilder.setInstallationId(getInstallationId());
        }
        int i = this.requestId;
        if (i > -65537) {
            builderNewBuilder.setI(i);
        }
        return builderNewBuilder;
    }

    public String getInstallationId() {
        return this.installationId;
    }

    public int getLength() {
        return getGenericCommandBuilder().build().getSerializedSize();
    }

    public int getRequestId() {
        return this.requestId;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setCmd(String str) {
        this.cmd = str;
    }

    public void setInstallationId(String str) {
        this.installationId = str;
    }

    public void setRequestId(int i) {
        this.requestId = i;
    }
}

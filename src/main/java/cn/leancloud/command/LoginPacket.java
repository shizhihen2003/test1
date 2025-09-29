package cn.leancloud.command;

import cn.leancloud.Messages;
import cn.leancloud.im.SystemReporter;

/* loaded from: classes.dex */
public class LoginPacket extends CommandPacket {
    private SystemReporter.SystemInfo systemInfo = null;

    public LoginPacket() {
        setCmd("login");
    }

    @Override // cn.leancloud.command.CommandPacket
    public Messages.GenericCommand.Builder getGenericCommandBuilder() {
        Messages.GenericCommand.Builder genericCommandBuilder = super.getGenericCommandBuilder();
        genericCommandBuilder.setCmd(Messages.CommandType.login);
        if (this.systemInfo != null) {
            Messages.LoginCommand.Builder builderNewBuilder = Messages.LoginCommand.newBuilder();
            Messages.SystemInfo.Builder builderNewBuilder2 = Messages.SystemInfo.newBuilder();
            builderNewBuilder2.setIsEmulator(this.systemInfo.isRunOnEmulator()).setDeviceType(Messages.DeviceType.android);
            builderNewBuilder2.setAndroidVersion(Messages.AndroidVersion.newBuilder().setApiLevel(String.valueOf(this.systemInfo.getOsAPILevel())).setCodename(this.systemInfo.getOsCodeName()));
            builderNewBuilder2.setOsVersion(Messages.SemanticVersion.newBuilder().setBuild(this.systemInfo.getManufacturer() + "/" + this.systemInfo.getBrand() + "/" + this.systemInfo.getModel()).build());
            builderNewBuilder.setSystemInfo(builderNewBuilder2.build());
            genericCommandBuilder.setLoginMessage(builderNewBuilder);
        }
        return genericCommandBuilder;
    }

    public void setSystemInfo(SystemReporter.SystemInfo systemInfo) {
        this.systemInfo = systemInfo;
    }
}

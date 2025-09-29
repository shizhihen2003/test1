package cn.leancloud.livequery;

import cn.leancloud.LCLogger;
import cn.leancloud.Messages;
import cn.leancloud.im.InternalConfiguration;
import cn.leancloud.im.v2.LCIMException;
import cn.leancloud.session.LCConnectionListener;
import cn.leancloud.utils.LogUtil;
import com.google.protobuf.ProtocolStringList;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
class LiveQueryConnectionListener implements LCConnectionListener {
    private static final LCLogger LOGGER = LogUtil.getLogger(LiveQueryConnectionListener.class);
    private volatile boolean connectionIsOpen = false;
    private LCLiveQueryConnectionHandler connectionHandler = null;

    private void processErrorCommand(String str, Integer num, Messages.ErrorCommand errorCommand) {
        if (num == null || num.intValue() == -65537) {
            return;
        }
        InternalConfiguration.getOperationTube().onOperationCompleted(str, null, num.intValue(), null, new LCIMException(errorCommand.getCode(), errorCommand.hasAppCode() ? errorCommand.getAppCode() : 0, errorCommand.getReason()));
    }

    private void processLiveQueryData(Messages.DataCommand dataCommand) {
        ProtocolStringList idsList = dataCommand.getIdsList();
        List<Messages.JsonObjectMessage> msgList = dataCommand.getMsgList();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < msgList.size() && i < idsList.size(); i++) {
            Messages.JsonObjectMessage jsonObjectMessage = msgList.get(i);
            if (jsonObjectMessage != null) {
                arrayList.add(jsonObjectMessage.getData());
            }
        }
        LCLiveQuery.processData(arrayList);
    }

    private void processLoggedinCommand(Integer num) {
        if (num == null) {
            LOGGER.d("request key is null, ignore.");
            return;
        }
        this.connectionIsOpen = true;
        LiveQueryOperationDelegate.getInstance().ackOperationReplied(num.intValue());
        InternalConfiguration.getOperationTube().onLiveQueryCompleted(num.intValue(), null);
    }

    public boolean connectionIsOpen() {
        return this.connectionIsOpen;
    }

    @Override // cn.leancloud.session.LCConnectionListener
    public void onError(Integer num, Messages.ErrorCommand errorCommand) {
        LOGGER.e("encounter error.");
        this.connectionIsOpen = false;
        LCLiveQueryConnectionHandler lCLiveQueryConnectionHandler = this.connectionHandler;
        if (lCLiveQueryConnectionHandler != null) {
            if (errorCommand == null) {
                lCLiveQueryConnectionHandler.onConnectionError(-1, "");
            } else {
                this.connectionHandler.onConnectionError(errorCommand.hasCode() ? errorCommand.getCode() : -1, errorCommand.hasReason() ? errorCommand.getReason() : "");
            }
        }
    }

    @Override // cn.leancloud.session.LCConnectionListener
    public void onMessageArriving(String str, Integer num, Messages.GenericCommand genericCommand) {
        if (genericCommand == null || !genericCommand.hasService()) {
            LOGGER.w("GenericCommand is null or hasn't service field.");
            return;
        }
        int service = genericCommand.getService();
        if (1 != service) {
            LOGGER.w("service field is invalid. expected=1, result=" + service);
            return;
        }
        int number = genericCommand.getCmd().getNumber();
        LCLogger lCLogger = LOGGER;
        lCLogger.d("new message arriving. peerId=" + str + ", requestKey=" + num + ", commandCode=" + number);
        if (number == 15) {
            processLoggedinCommand(num);
            return;
        }
        if (number == 9) {
            processLiveQueryData(genericCommand.getDataMessage());
        } else if (number == 7) {
            processErrorCommand(str, num, genericCommand.getErrorMessage());
        } else {
            lCLogger.w("command isn't recognized.");
        }
    }

    @Override // cn.leancloud.session.LCConnectionListener
    public void onWebSocketClose() {
        LOGGER.d("livequery connection closed.");
        this.connectionIsOpen = false;
        LCLiveQueryConnectionHandler lCLiveQueryConnectionHandler = this.connectionHandler;
        if (lCLiveQueryConnectionHandler != null) {
            lCLiveQueryConnectionHandler.onConnectionClose();
        }
    }

    @Override // cn.leancloud.session.LCConnectionListener
    public void onWebSocketOpen() {
        LOGGER.d("livequery connection opened, ready to send packet");
        LCLiveQueryConnectionHandler lCLiveQueryConnectionHandler = this.connectionHandler;
        if (lCLiveQueryConnectionHandler != null) {
            lCLiveQueryConnectionHandler.onConnectionOpen();
        }
    }

    public void setConnectionHandler(LCLiveQueryConnectionHandler lCLiveQueryConnectionHandler) {
        this.connectionHandler = lCLiveQueryConnectionHandler;
    }
}

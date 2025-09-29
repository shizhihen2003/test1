package defpackage;

import java.net.InetSocketAddress;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public interface ko2 {
    InetSocketAddress getLocalSocketAddress(go2 go2Var);

    InetSocketAddress getRemoteSocketAddress(go2 go2Var);

    bm1 onPreparePing(go2 go2Var);

    void onWebsocketClose(go2 go2Var, int i, String str, boolean z);

    void onWebsocketCloseInitiated(go2 go2Var, int i, String str);

    void onWebsocketClosing(go2 go2Var, int i, String str, boolean z);

    void onWebsocketError(go2 go2Var, Exception exc);

    void onWebsocketHandshakeReceivedAsClient(go2 go2Var, ns nsVar, e22 e22Var);

    f22 onWebsocketHandshakeReceivedAsServer(go2 go2Var, f60 f60Var, ns nsVar);

    void onWebsocketHandshakeSentAsClient(go2 go2Var, ns nsVar);

    void onWebsocketMessage(go2 go2Var, String str);

    void onWebsocketMessage(go2 go2Var, ByteBuffer byteBuffer);

    void onWebsocketOpen(go2 go2Var, fl0 fl0Var);

    void onWebsocketPing(go2 go2Var, th0 th0Var);

    void onWebsocketPong(go2 go2Var, th0 th0Var);

    void onWriteDemand(go2 go2Var);
}

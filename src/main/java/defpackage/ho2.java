package defpackage;

/* loaded from: classes2.dex */
public abstract class ho2 implements ko2 {
    private bm1 pingFrame;

    @Override // defpackage.ko2
    public bm1 onPreparePing(go2 go2Var) {
        if (this.pingFrame == null) {
            this.pingFrame = new bm1();
        }
        return this.pingFrame;
    }

    @Override // defpackage.ko2
    public void onWebsocketHandshakeReceivedAsClient(go2 go2Var, ns nsVar, e22 e22Var) throws vt0 {
    }

    @Override // defpackage.ko2
    public f22 onWebsocketHandshakeReceivedAsServer(go2 go2Var, f60 f60Var, ns nsVar) throws vt0 {
        return new dl0();
    }

    @Override // defpackage.ko2
    public void onWebsocketHandshakeSentAsClient(go2 go2Var, ns nsVar) throws vt0 {
    }

    @Override // defpackage.ko2
    public void onWebsocketPing(go2 go2Var, th0 th0Var) {
        go2Var.sendFrame(new vm1((bm1) th0Var));
    }

    @Override // defpackage.ko2
    public void onWebsocketPong(go2 go2Var, th0 th0Var) {
    }
}

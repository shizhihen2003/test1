package defpackage;

import cn.leancloud.websocket.OKWebSocketClient;
import java.nio.ByteBuffer;
import okhttp3.internal.ws.WebSocketProtocol;

/* loaded from: classes2.dex */
public class qs extends lx {
    public int h;
    public String i;

    public qs() {
        super(bi1.CLOSING);
        r("");
        q(OKWebSocketClient.CODE.NORMAL_CLOSE);
    }

    @Override // defpackage.uh0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        qs qsVar = (qs) obj;
        if (this.h != qsVar.h) {
            return false;
        }
        String str = this.i;
        String str2 = qsVar.i;
        return str != null ? str.equals(str2) : str2 == null;
    }

    @Override // defpackage.uh0, defpackage.th0
    public ByteBuffer f() {
        return this.h == 1005 ? bh.a() : super.f();
    }

    @Override // defpackage.lx, defpackage.uh0
    public void h() throws vt0 {
        super.h();
        if (this.h == 1007 && this.i.isEmpty()) {
            throw new vt0(1007, "Received text is no valid utf8 string!");
        }
        if (this.h == 1005 && this.i.length() > 0) {
            throw new vt0(1002, "A close frame must have a closecode if it has a reason");
        }
        int i = this.h;
        if (i > 1015 && i < 3000) {
            throw new vt0(1002, "Trying to send an illegal close code!");
        }
        if (i == 1006 || i == 1015 || i == 1005 || i > 4999 || i < 1000 || i == 1004) {
            throw new xt0("closecode must not be sent over the wire: " + this.h);
        }
    }

    @Override // defpackage.uh0
    public int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + this.h) * 31;
        String str = this.i;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // defpackage.uh0
    public void j(ByteBuffer byteBuffer) {
        this.h = WebSocketProtocol.CLOSE_NO_STATUS_CODE;
        this.i = "";
        byteBuffer.mark();
        if (byteBuffer.remaining() == 0) {
            this.h = OKWebSocketClient.CODE.NORMAL_CLOSE;
            return;
        }
        if (byteBuffer.remaining() == 1) {
            this.h = 1002;
            return;
        }
        if (byteBuffer.remaining() >= 2) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.position(2);
            byteBufferAllocate.putShort(byteBuffer.getShort());
            byteBufferAllocate.position(0);
            this.h = byteBufferAllocate.getInt();
        }
        byteBuffer.reset();
        try {
            t(byteBuffer, byteBuffer.position());
        } catch (vt0 unused) {
            this.h = 1007;
            this.i = null;
        }
    }

    public int o() {
        return this.h;
    }

    public String p() {
        return this.i;
    }

    public void q(int i) {
        this.h = i;
        if (i == 1015) {
            this.h = WebSocketProtocol.CLOSE_NO_STATUS_CODE;
            this.i = "";
        }
        s();
    }

    public void r(String str) {
        if (str == null) {
            str = "";
        }
        this.i = str;
        s();
    }

    public final void s() {
        byte[] bArrF = mr.f(this.i);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(this.h);
        byteBufferAllocate.position(2);
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bArrF.length + 2);
        byteBufferAllocate2.put(byteBufferAllocate);
        byteBufferAllocate2.put(bArrF);
        byteBufferAllocate2.rewind();
        super.j(byteBufferAllocate2);
    }

    public final void t(ByteBuffer byteBuffer, int i) {
        try {
            try {
                byteBuffer.position(byteBuffer.position() + 2);
                this.i = mr.e(byteBuffer);
            } catch (IllegalArgumentException unused) {
                throw new vt0(1007);
            }
        } finally {
            byteBuffer.position(i);
        }
    }

    @Override // defpackage.uh0
    public String toString() {
        return super.toString() + "code: " + this.h;
    }
}

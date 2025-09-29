package defpackage;

import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public abstract class uh0 implements th0 {
    public bi1 b;
    public ByteBuffer c = bh.a();
    public boolean a = true;
    public boolean d = false;
    public boolean e = false;
    public boolean f = false;
    public boolean g = false;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[bi1.values().length];
            a = iArr;
            try {
                iArr[bi1.PING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[bi1.PONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[bi1.TEXT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[bi1.BINARY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[bi1.CLOSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[bi1.CONTINUOUS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public uh0(bi1 bi1Var) {
        this.b = bi1Var;
    }

    public static uh0 g(bi1 bi1Var) {
        if (bi1Var == null) {
            throw new IllegalArgumentException("Supplied opcode cannot be null");
        }
        switch (a.a[bi1Var.ordinal()]) {
            case 1:
                return new bm1();
            case 2:
                return new vm1();
            case 3:
                return new rc2();
            case 4:
                return new nd();
            case 5:
                return new qs();
            case 6:
                return new kx();
            default:
                throw new IllegalArgumentException("Supplied opcode is invalid");
        }
    }

    @Override // defpackage.th0
    public boolean a() {
        return this.e;
    }

    @Override // defpackage.th0
    public boolean b() {
        return this.f;
    }

    @Override // defpackage.th0
    public bi1 c() {
        return this.b;
    }

    @Override // defpackage.th0
    public boolean d() {
        return this.g;
    }

    @Override // defpackage.th0
    public boolean e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        uh0 uh0Var = (uh0) obj;
        if (this.a != uh0Var.a || this.d != uh0Var.d || this.e != uh0Var.e || this.f != uh0Var.f || this.g != uh0Var.g || this.b != uh0Var.b) {
            return false;
        }
        ByteBuffer byteBuffer = this.c;
        ByteBuffer byteBuffer2 = uh0Var.c;
        return byteBuffer != null ? byteBuffer.equals(byteBuffer2) : byteBuffer2 == null;
    }

    @Override // defpackage.th0
    public ByteBuffer f() {
        return this.c;
    }

    public abstract void h();

    public int hashCode() {
        int iHashCode = (((this.a ? 1 : 0) * 31) + this.b.hashCode()) * 31;
        ByteBuffer byteBuffer = this.c;
        return ((((((((iHashCode + (byteBuffer != null ? byteBuffer.hashCode() : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0);
    }

    public void i(boolean z) {
        this.a = z;
    }

    public void j(ByteBuffer byteBuffer) {
        this.c = byteBuffer;
    }

    public void k(boolean z) {
        this.e = z;
    }

    public void l(boolean z) {
        this.f = z;
    }

    public void m(boolean z) {
        this.g = z;
    }

    public void n(boolean z) {
        this.d = z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Framedata{ optcode:");
        sb.append(c());
        sb.append(", fin:");
        sb.append(e());
        sb.append(", rsv1:");
        sb.append(a());
        sb.append(", rsv2:");
        sb.append(b());
        sb.append(", rsv3:");
        sb.append(d());
        sb.append(", payloadlength:[pos:");
        sb.append(this.c.position());
        sb.append(", len:");
        sb.append(this.c.remaining());
        sb.append("], payload:");
        sb.append(this.c.remaining() > 1000 ? "(too big to display)" : new String(this.c.array()));
        sb.append('}');
        return sb.toString();
    }
}

package defpackage;

/* loaded from: classes.dex */
public class fh implements px1 {
    public final byte[] a;

    public fh(byte[] bArr) {
        this.a = (byte[]) qn1.d(bArr);
    }

    @Override // defpackage.px1
    public Class a() {
        return byte[].class;
    }

    @Override // defpackage.px1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.a;
    }

    @Override // defpackage.px1
    public int getSize() {
        return this.a.length;
    }

    @Override // defpackage.px1
    public void recycle() {
    }
}

package defpackage;

/* loaded from: classes.dex */
public final class pg implements i8 {
    @Override // defpackage.i8
    public int a() {
        return 1;
    }

    @Override // defpackage.i8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public int b(byte[] bArr) {
        return bArr.length;
    }

    @Override // defpackage.i8
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public byte[] newArray(int i) {
        return new byte[i];
    }

    @Override // defpackage.i8
    public String getTag() {
        return "ByteArrayPool";
    }
}

package defpackage;

import com.hyphenate.util.HanziToPinyin;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

/* loaded from: classes.dex */
public final class zx2 extends ay2 {
    public zx2(ay2 ay2Var) {
        super(ay2Var);
    }

    @Override // defpackage.ay2
    public final byte[] b(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(new SimpleDateFormat("yyyyMMdd HHmmss").format(new Date()));
        stringBuffer.append(HanziToPinyin.Token.SEPARATOR);
        stringBuffer.append(UUID.randomUUID().toString());
        stringBuffer.append(HanziToPinyin.Token.SEPARATOR);
        if (stringBuffer.length() != 53) {
            return new byte[0];
        }
        byte[] bArrO = mv2.o(stringBuffer.toString());
        byte[] bArr2 = new byte[bArrO.length + bArr.length];
        System.arraycopy(bArrO, 0, bArr2, 0, bArrO.length);
        System.arraycopy(bArr, 0, bArr2, bArrO.length, bArr.length);
        return bArr2;
    }
}

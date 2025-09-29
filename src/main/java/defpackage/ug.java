package defpackage;

import cn.leancloud.LCException;
import com.facebook.react.uimanager.ViewProps;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class ug implements zf1, vf1 {
    public static final ug a = new ug();

    public static class a {
    }

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        byte[] bArrArray = byteBuffer.array();
        c22 c22Var = ev0Var.k;
        c22Var.write(123);
        c22Var.o("array");
        c22Var.l(bArrArray);
        c22Var.r(',', "limit", byteBuffer.limit());
        c22Var.r(',', ViewProps.POSITION, byteBuffer.position());
        c22Var.write(LCException.INVALID_EMAIL_ADDRESS);
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        df2.a(r00Var.F(a.class));
        throw null;
    }

    @Override // defpackage.vf1
    public int c() {
        return 14;
    }
}

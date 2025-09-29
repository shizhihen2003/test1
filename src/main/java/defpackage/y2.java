package defpackage;

import cn.leancloud.LCException;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.DoubleAdder;
import java.util.concurrent.atomic.LongAdder;

/* loaded from: classes.dex */
public class y2 implements zf1 {
    public static final y2 a = new y2();

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) throws IOException {
        c22 c22Var = ev0Var.k;
        if (obj instanceof LongAdder) {
            c22Var.s('{', "value", ((LongAdder) obj).longValue());
            c22Var.write(LCException.INVALID_EMAIL_ADDRESS);
        } else if (obj instanceof DoubleAdder) {
            c22Var.q('{', "value", ((DoubleAdder) obj).doubleValue());
            c22Var.write(LCException.INVALID_EMAIL_ADDRESS);
        }
    }
}

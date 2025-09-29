package defpackage;

import com.facebook.hermes.intl.Constants;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* loaded from: classes.dex */
public class x9 implements zf1, vf1 {
    public static final x9 a = new x9();

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) throws IOException {
        c22 c22Var = ev0Var.k;
        if (obj instanceof AtomicInteger) {
            c22Var.A(((AtomicInteger) obj).get());
            return;
        }
        if (obj instanceof AtomicLong) {
            c22Var.C(((AtomicLong) obj).get());
            return;
        }
        if (obj instanceof AtomicBoolean) {
            c22Var.append(((AtomicBoolean) obj).get() ? "true" : Constants.CASEFIRST_FALSE);
            return;
        }
        if (obj == null) {
            c22Var.F(d22.WriteNullListAsEmpty);
            return;
        }
        int i2 = 0;
        if (obj instanceof AtomicIntegerArray) {
            AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
            int length = atomicIntegerArray.length();
            c22Var.write(91);
            while (i2 < length) {
                int i3 = atomicIntegerArray.get(i2);
                if (i2 != 0) {
                    c22Var.write(44);
                }
                c22Var.A(i3);
                i2++;
            }
            c22Var.write(93);
            return;
        }
        AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
        int length2 = atomicLongArray.length();
        c22Var.write(91);
        while (i2 < length2) {
            long j = atomicLongArray.get(i2);
            if (i2 != 0) {
                c22Var.write(44);
            }
            c22Var.C(j);
            i2++;
        }
        c22Var.write(93);
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        if (r00Var.f.A() == 8) {
            r00Var.f.o(16);
            return null;
        }
        ku0 ku0Var = new ku0();
        r00Var.B(ku0Var);
        int i = 0;
        if (type == AtomicIntegerArray.class) {
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(ku0Var.size());
            while (i < ku0Var.size()) {
                atomicIntegerArray.set(i, ku0Var.y(i).intValue());
                i++;
            }
            return atomicIntegerArray;
        }
        AtomicLongArray atomicLongArray = new AtomicLongArray(ku0Var.size());
        while (i < ku0Var.size()) {
            atomicLongArray.set(i, ku0Var.z(i).longValue());
            i++;
        }
        return atomicLongArray;
    }

    @Override // defpackage.vf1
    public int c() {
        return 14;
    }
}

package defpackage;

import java.lang.reflect.Type;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;

/* loaded from: classes.dex */
public class ii1 implements zf1, vf1 {
    public static ii1 a = new ii1();

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) {
        if (obj == null) {
            ev0Var.z();
            return;
        }
        if (obj instanceof Optional) {
            Optional optional = (Optional) obj;
            ev0Var.x(optional.isPresent() ? optional.get() : null);
            return;
        }
        if (obj instanceof OptionalDouble) {
            OptionalDouble optionalDouble = (OptionalDouble) obj;
            if (optionalDouble.isPresent()) {
                ev0Var.x(Double.valueOf(optionalDouble.getAsDouble()));
                return;
            } else {
                ev0Var.z();
                return;
            }
        }
        if (obj instanceof OptionalInt) {
            OptionalInt optionalInt = (OptionalInt) obj;
            if (optionalInt.isPresent()) {
                ev0Var.k.A(optionalInt.getAsInt());
                return;
            } else {
                ev0Var.z();
                return;
            }
        }
        if (!(obj instanceof OptionalLong)) {
            throw new ou0("not support optional : " + obj.getClass());
        }
        OptionalLong optionalLong = (OptionalLong) obj;
        if (optionalLong.isPresent()) {
            ev0Var.k.C(optionalLong.getAsLong());
        } else {
            ev0Var.z();
        }
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        if (type == OptionalInt.class) {
            Integer numT = bh2.t(r00Var.F(Integer.class));
            return numT == null ? OptionalInt.empty() : OptionalInt.of(numT.intValue());
        }
        if (type == OptionalLong.class) {
            Long lW = bh2.w(r00Var.F(Long.class));
            return lW == null ? OptionalLong.empty() : OptionalLong.of(lW.longValue());
        }
        if (type == OptionalDouble.class) {
            Double dQ = bh2.q(r00Var.F(Double.class));
            return dQ == null ? OptionalDouble.empty() : OptionalDouble.of(dQ.doubleValue());
        }
        Object objG = r00Var.G(bh2.O0(type));
        return objG == null ? Optional.empty() : Optional.of(objG);
    }

    @Override // defpackage.vf1
    public int c() {
        return 12;
    }
}

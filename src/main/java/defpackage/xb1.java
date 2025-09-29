package defpackage;

import cn.leancloud.LCException;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import javax.money.Monetary;
import org.javamoney.moneta.Money;

/* loaded from: classes.dex */
public class xb1 implements zf1, vf1 {
    public static final xb1 a = new xb1();

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) {
        Money money = (Money) obj;
        if (money == null) {
            ev0Var.z();
            return;
        }
        c22 c22Var = ev0Var.k;
        c22Var.u('{', "numberStripped", money.getNumberStripped());
        c22Var.t(',', "currency", money.getCurrency().getCurrencyCode());
        c22Var.write(LCException.INVALID_EMAIL_ADDRESS);
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        su0 su0VarE = r00Var.E();
        Object obj2 = su0VarE.get("currency");
        String strD = obj2 instanceof su0 ? ((su0) obj2).D("currencyCode") : obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = su0VarE.get("numberStripped");
        if ((obj3 instanceof BigDecimal) || (obj3 instanceof Integer) || (obj3 instanceof BigInteger)) {
            return Money.of((Number) obj3, Monetary.getCurrency(strD, new String[0]));
        }
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.vf1
    public int c() {
        return 0;
    }
}

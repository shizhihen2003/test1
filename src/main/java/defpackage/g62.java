package defpackage;

import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.Date;

/* loaded from: classes.dex */
public class g62 extends t {
    public static final g62 b = new g62();
    public static final g62 c = new g62(true);
    public boolean a = false;

    public g62() {
    }

    @Override // defpackage.vf1
    public int c() {
        return 2;
    }

    @Override // defpackage.t
    public Object f(r00 r00Var, Type type, Object obj, Object obj2) {
        long timeInMillis;
        if (this.a) {
            return g(r00Var, type, obj, obj2);
        }
        if (obj2 == null) {
            return null;
        }
        if (obj2 instanceof Date) {
            return new java.sql.Date(((Date) obj2).getTime());
        }
        if (obj2 instanceof BigDecimal) {
            return new java.sql.Date(bh2.D0((BigDecimal) obj2));
        }
        if (obj2 instanceof Number) {
            return new java.sql.Date(((Number) obj2).longValue());
        }
        if (!(obj2 instanceof String)) {
            throw new ou0("parse error : " + obj2);
        }
        String str = (String) obj2;
        if (str.length() == 0) {
            return null;
        }
        bv0 bv0Var = new bv0(str);
        try {
            if (bv0Var.M0()) {
                timeInMillis = bv0Var.Z().getTimeInMillis();
            } else {
                try {
                    java.sql.Date date = new java.sql.Date(r00Var.l().parse(str).getTime());
                    bv0Var.close();
                    return date;
                } catch (ParseException unused) {
                    timeInMillis = Long.parseLong(str);
                }
            }
            bv0Var.close();
            return new java.sql.Date(timeInMillis);
        } catch (Throwable th) {
            bv0Var.close();
            throw th;
        }
    }

    public Object g(r00 r00Var, Type type, Object obj, Object obj2) {
        long timeInMillis;
        if (obj2 == null) {
            return null;
        }
        if (obj2 instanceof Date) {
            return new Timestamp(((Date) obj2).getTime());
        }
        if (obj2 instanceof BigDecimal) {
            return new Timestamp(bh2.D0((BigDecimal) obj2));
        }
        if (obj2 instanceof Number) {
            return new Timestamp(((Number) obj2).longValue());
        }
        if (!(obj2 instanceof String)) {
            throw new ou0("parse error");
        }
        String str = (String) obj2;
        if (str.length() == 0) {
            return null;
        }
        bv0 bv0Var = new bv0(str);
        try {
            if (str.length() > 19 && str.charAt(4) == '-' && str.charAt(7) == '-' && str.charAt(10) == ' ' && str.charAt(13) == ':' && str.charAt(16) == ':' && str.charAt(19) == '.') {
                String strK = r00Var.k();
                if (strK.length() != str.length() && strK == ju0.e) {
                    return Timestamp.valueOf(str);
                }
            }
            if (bv0Var.N0(false)) {
                timeInMillis = bv0Var.Z().getTimeInMillis();
            } else {
                try {
                    return new Timestamp(r00Var.l().parse(str).getTime());
                } catch (ParseException unused) {
                    timeInMillis = Long.parseLong(str);
                }
            }
            bv0Var.close();
            return new Timestamp(timeInMillis);
        } finally {
            bv0Var.close();
        }
    }

    public g62(boolean z) {
    }
}

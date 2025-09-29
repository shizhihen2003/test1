package defpackage;

import cn.leancloud.LCException;
import com.google.android.material.timepicker.TimeModel;
import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.TimeZone;

/* loaded from: classes.dex */
public class oz extends t implements zf1 {
    public static final oz a = new oz();

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) throws IOException {
        char[] charArray;
        c22 c22Var = ev0Var.k;
        if (obj == null) {
            c22Var.D();
            return;
        }
        Class<?> cls = obj.getClass();
        if (cls == Date.class && !c22Var.i(d22.WriteDateUseDateFormat)) {
            if ((((Date) obj).getTime() + ev0Var.s.getOffset(r7)) % 86400000 == 0 && !d22.b(c22Var.c, i, d22.WriteClassName)) {
                c22Var.G(obj.toString());
                return;
            }
        }
        if (cls == Time.class) {
            long time = ((Time) obj).getTime();
            if ("unixtime".equals(ev0Var.m())) {
                c22Var.C(time / 1000);
                return;
            } else if ("millis".equals(ev0Var.m())) {
                c22Var.C(time);
                return;
            } else if (time < 86400000) {
                c22Var.G(obj.toString());
                return;
            }
        }
        int nanos = cls == Timestamp.class ? ((Timestamp) obj).getNanos() : 0;
        java.util.Date dateO = obj instanceof java.util.Date ? (java.util.Date) obj : bh2.o(obj);
        if ("unixtime".equals(ev0Var.m())) {
            c22Var.C(dateO.getTime() / 1000);
            return;
        }
        if ("millis".equals(ev0Var.m())) {
            c22Var.C(dateO.getTime());
            return;
        }
        if (c22Var.i(d22.WriteDateUseDateFormat)) {
            DateFormat dateFormatL = ev0Var.l();
            if (dateFormatL == null) {
                String strN = ev0Var.n();
                if (strN == null) {
                    strN = ju0.e;
                }
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(strN, ev0Var.t);
                simpleDateFormat.setTimeZone(ev0Var.s);
                dateFormatL = simpleDateFormat;
            }
            c22Var.G(dateFormatL.format(dateO));
            return;
        }
        if (c22Var.i(d22.WriteClassName) && cls != type) {
            if (cls == java.util.Date.class) {
                c22Var.write("new Date(");
                c22Var.C(((java.util.Date) obj).getTime());
                c22Var.write(41);
                return;
            } else {
                c22Var.write(123);
                c22Var.o(ju0.c);
                ev0Var.y(cls.getName());
                c22Var.s(',', "val", ((java.util.Date) obj).getTime());
                c22Var.write(LCException.INVALID_EMAIL_ADDRESS);
                return;
            }
        }
        long time2 = dateO.getTime();
        if (!c22Var.i(d22.UseISO8601DateFormat)) {
            c22Var.C(time2);
            return;
        }
        int i2 = c22Var.i(d22.UseSingleQuotes) ? 39 : 34;
        c22Var.write(i2);
        Calendar calendar = Calendar.getInstance(ev0Var.s, ev0Var.t);
        calendar.setTimeInMillis(time2);
        int i3 = calendar.get(1);
        int i4 = calendar.get(2) + 1;
        int i5 = calendar.get(5);
        int i6 = calendar.get(11);
        int i7 = calendar.get(12);
        int i8 = calendar.get(13);
        int i9 = calendar.get(14);
        if (nanos > 0) {
            charArray = "0000-00-00 00:00:00.000000000".toCharArray();
            pn0.e(nanos, 29, charArray);
            pn0.e(i8, 19, charArray);
            pn0.e(i7, 16, charArray);
            pn0.e(i6, 13, charArray);
            pn0.e(i5, 10, charArray);
            pn0.e(i4, 7, charArray);
            pn0.e(i3, 4, charArray);
        } else if (i9 != 0) {
            char[] charArray2 = "0000-00-00T00:00:00.000".toCharArray();
            pn0.e(i9, 23, charArray2);
            pn0.e(i8, 19, charArray2);
            pn0.e(i7, 16, charArray2);
            pn0.e(i6, 13, charArray2);
            pn0.e(i5, 10, charArray2);
            pn0.e(i4, 7, charArray2);
            pn0.e(i3, 4, charArray2);
            charArray = charArray2;
        } else if (i8 == 0 && i7 == 0 && i6 == 0) {
            char[] charArray3 = "0000-00-00".toCharArray();
            pn0.e(i5, 10, charArray3);
            pn0.e(i4, 7, charArray3);
            pn0.e(i3, 4, charArray3);
            charArray = charArray3;
        } else {
            charArray = "0000-00-00T00:00:00".toCharArray();
            pn0.e(i8, 19, charArray);
            pn0.e(i7, 16, charArray);
            pn0.e(i6, 13, charArray);
            pn0.e(i5, 10, charArray);
            pn0.e(i4, 7, charArray);
            pn0.e(i3, 4, charArray);
        }
        if (nanos > 0) {
            int i10 = 0;
            while (i10 < 9 && charArray[(charArray.length - i10) - 1] == '0') {
                i10++;
            }
            c22Var.write(charArray, 0, charArray.length - i10);
            c22Var.write(i2);
            return;
        }
        c22Var.write(charArray);
        float offset = calendar.getTimeZone().getOffset(calendar.getTimeInMillis()) / 3600000.0f;
        int i11 = (int) offset;
        if (i11 == 0.0d) {
            c22Var.write(90);
        } else {
            if (i11 > 9) {
                c22Var.write(43);
                c22Var.A(i11);
            } else if (i11 > 0) {
                c22Var.write(43);
                c22Var.write(48);
                c22Var.A(i11);
            } else if (i11 < -9) {
                c22Var.write(45);
                c22Var.A(-i11);
            } else if (i11 < 0) {
                c22Var.write(45);
                c22Var.write(48);
                c22Var.A(-i11);
            }
            c22Var.write(58);
            c22Var.append(String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf((int) (Math.abs(offset - i11) * 60.0f))));
        }
        c22Var.write(i2);
    }

    @Override // defpackage.vf1
    public int c() {
        return 2;
    }

    @Override // defpackage.t
    public Object f(r00 r00Var, Type type, Object obj, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (obj2 instanceof java.util.Date) {
            return obj2;
        }
        if (obj2 instanceof BigDecimal) {
            return new java.util.Date(bh2.D0((BigDecimal) obj2));
        }
        if (obj2 instanceof Number) {
            return new java.util.Date(((Number) obj2).longValue());
        }
        if (!(obj2 instanceof String)) {
            throw new ou0("parse error");
        }
        String strSubstring = (String) obj2;
        if (strSubstring.length() == 0) {
            return null;
        }
        if (strSubstring.length() == 23 && strSubstring.endsWith(" 000")) {
            strSubstring = strSubstring.substring(0, 19);
        }
        bv0 bv0Var = new bv0(strSubstring);
        try {
            if (bv0Var.N0(false)) {
                Calendar calendarZ = bv0Var.Z();
                return type == Calendar.class ? calendarZ : calendarZ.getTime();
            }
            bv0Var.close();
            String strK = r00Var.k();
            if (strSubstring.length() == strK.length() || ((strSubstring.length() == 22 && strK.equals("yyyyMMddHHmmssSSSZ")) || (strSubstring.indexOf(84) != -1 && strK.contains("'T'") && strSubstring.length() + 2 == strK.length()))) {
                try {
                    return r00Var.l().parse(strSubstring);
                } catch (ParseException unused) {
                }
            }
            if (strSubstring.startsWith("/Date(") && strSubstring.endsWith(")/")) {
                strSubstring = strSubstring.substring(6, strSubstring.length() - 2);
            }
            if ("0000-00-00".equals(strSubstring) || "0000-00-00T00:00:00".equalsIgnoreCase(strSubstring) || "0001-01-01T00:00:00+08:00".equalsIgnoreCase(strSubstring)) {
                return null;
            }
            int iLastIndexOf = strSubstring.lastIndexOf(124);
            if (iLastIndexOf > 20) {
                TimeZone timeZone = TimeZone.getTimeZone(strSubstring.substring(iLastIndexOf + 1));
                if (!"GMT".equals(timeZone.getID())) {
                    bv0Var = new bv0(strSubstring.substring(0, iLastIndexOf));
                    try {
                        if (bv0Var.N0(false)) {
                            Calendar calendarZ2 = bv0Var.Z();
                            calendarZ2.setTimeZone(timeZone);
                            return type == Calendar.class ? calendarZ2 : calendarZ2.getTime();
                        }
                    } finally {
                    }
                }
            }
            return new java.util.Date(Long.parseLong(strSubstring));
        } finally {
        }
    }
}

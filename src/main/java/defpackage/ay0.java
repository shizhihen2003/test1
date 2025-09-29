package defpackage;

import com.cofbro.hymvvmutils.base.RetrofitCreator;
import java.lang.reflect.Type;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.Locale;
import java.util.TimeZone;
import okhttp3.internal.connection.RealConnection;

/* loaded from: classes.dex */
public class ay0 extends zw implements zf1, ax {
    public static final ay0 a = new ay0();
    public static final DateTimeFormatter b = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    public static final DateTimeFormatter c = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
    public static final DateTimeFormatter d = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
    public static final DateTimeFormatter e = DateTimeFormatter.ofPattern("yyyy年M月d日 HH:mm:ss");
    public static final DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy年M月d日 H时m分s秒");
    public static final DateTimeFormatter g = DateTimeFormatter.ofPattern("yyyy년M월d일 HH:mm:ss");
    public static final DateTimeFormatter h = DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss");
    public static final DateTimeFormatter i = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    public static final DateTimeFormatter j = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
    public static final DateTimeFormatter k = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
    public static final DateTimeFormatter l = DateTimeFormatter.ofPattern("yyyyMMdd");
    public static final DateTimeFormatter m = DateTimeFormatter.ofPattern("yyyy/MM/dd");
    public static final DateTimeFormatter n = DateTimeFormatter.ofPattern("yyyy年M月d日");
    public static final DateTimeFormatter o = DateTimeFormatter.ofPattern("yyyy년M월d일");
    public static final DateTimeFormatter p = DateTimeFormatter.ofPattern("MM/dd/yyyy");
    public static final DateTimeFormatter q = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    public static final DateTimeFormatter r = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    public static final DateTimeFormatter s = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    public static final DateTimeFormatter t = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").withZone(ZoneId.systemDefault());
    public static final DateTimeFormatter u = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

    public static Object f(Object obj, String str) {
        if (obj == null) {
            return null;
        }
        if (str == null) {
            str = "yyyy-MM-dd HH:mm:ss";
        }
        return LocalDateTime.parse(obj.toString(), DateTimeFormatter.ofPattern(str));
    }

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i2) {
        c22 c22Var = ev0Var.k;
        if (obj == null) {
            c22Var.D();
            return;
        }
        if (type == null) {
            type = obj.getClass();
        }
        if (type != lx0.a()) {
            c22Var.G(obj.toString());
            return;
        }
        d22 d22Var = d22.UseISO8601DateFormat;
        int iA = d22Var.a();
        LocalDateTime localDateTimeA = vx0.a(obj);
        String strM = ev0Var.m();
        if (strM == null) {
            strM = "yyyy-MM-dd'T'HH:mm:ss";
            if ((i2 & iA) == 0 && !ev0Var.r(d22Var)) {
                if (ev0Var.r(d22.WriteDateUseDateFormat)) {
                    strM = ju0.e;
                } else {
                    int nano = localDateTimeA.getNano();
                    if (nano != 0) {
                        strM = nano % 1000000 == 0 ? "yyyy-MM-dd'T'HH:mm:ss.SSS" : "yyyy-MM-dd'T'HH:mm:ss.SSSSSSSSS";
                    }
                }
            }
        }
        if (strM != null) {
            j(c22Var, localDateTimeA, strM);
        } else {
            c22Var.C(localDateTimeA.atZone(ju0.a.toZoneId()).toInstant().toEpochMilli());
        }
    }

    @Override // defpackage.vf1
    public int c() {
        return 4;
    }

    @Override // defpackage.ax
    public void d(ev0 ev0Var, Object obj, gd gdVar) {
        j(ev0Var.k, uv0.a(obj), gdVar.b());
    }

    @Override // defpackage.zw
    public Object e(r00 r00Var, Type type, Object obj, String str, int i2) {
        qu0 qu0Var = r00Var.f;
        if (qu0Var.A() == 8) {
            qu0Var.i();
            return null;
        }
        if (qu0Var.A() == 4) {
            String strT = qu0Var.t();
            qu0Var.i();
            DateTimeFormatter dateTimeFormatterOfPattern = str != null ? "yyyy-MM-dd HH:mm:ss".equals(str) ? b : DateTimeFormatter.ofPattern(str) : null;
            if ("".equals(strT)) {
                return null;
            }
            if (type == lx0.a()) {
                return (strT.length() == 10 || strT.length() == 8) ? LocalDateTime.of(h(strT, str, dateTimeFormatterOfPattern), LocalTime.MIN) : g(strT, dateTimeFormatterOfPattern);
            }
            if (type == zw0.a()) {
                if (strT.length() != 23) {
                    return h(strT, str, dateTimeFormatterOfPattern);
                }
                LocalDateTime localDateTime = LocalDateTime.parse(strT);
                return LocalDate.of(localDateTime.getYear(), localDateTime.getMonthValue(), localDateTime.getDayOfMonth());
            }
            int i3 = 0;
            if (type == vv0.a()) {
                if (strT.length() == 23) {
                    LocalDateTime localDateTime2 = LocalDateTime.parse(strT);
                    return LocalTime.of(localDateTime2.getHour(), localDateTime2.getMinute(), localDateTime2.getSecond(), localDateTime2.getNano());
                }
                while (true) {
                    if (i3 < strT.length()) {
                        char cCharAt = strT.charAt(i3);
                        if (cCharAt < '0' || cCharAt > '9') {
                            break;
                        }
                        i3++;
                    } else if (strT.length() > 8 && strT.length() < 19) {
                        return LocalDateTime.ofInstant(Instant.ofEpochMilli(Long.parseLong(strT)), ju0.a.toZoneId()).toLocalTime();
                    }
                }
                return LocalTime.parse(strT);
            }
            if (type == gw0.a()) {
                if (dateTimeFormatterOfPattern == b) {
                    dateTimeFormatterOfPattern = t;
                }
                if (dateTimeFormatterOfPattern == null && strT.length() <= 19) {
                    bv0 bv0Var = new bv0(strT);
                    TimeZone timeZoneU = r00Var.f.u();
                    bv0Var.E0(timeZoneU);
                    if (bv0Var.N0(false)) {
                        return ZonedDateTime.ofInstant(bv0Var.Z().getTime().toInstant(), timeZoneU.toZoneId());
                    }
                }
                return i(strT, dateTimeFormatterOfPattern);
            }
            if (type == jw0.a()) {
                return OffsetDateTime.parse(strT);
            }
            if (type == lw0.a()) {
                return OffsetTime.parse(strT);
            }
            if (type == ow0.a()) {
                return ZoneId.of(strT);
            }
            if (type == rw0.a()) {
                return Period.parse(strT);
            }
            if (type == tw0.a()) {
                return Duration.parse(strT);
            }
            if (type == vw0.a()) {
                while (true) {
                    if (i3 < strT.length()) {
                        char cCharAt2 = strT.charAt(i3);
                        if (cCharAt2 < '0' || cCharAt2 > '9') {
                            break;
                        }
                        i3++;
                    } else if (strT.length() > 8 && strT.length() < 19) {
                        return Instant.ofEpochMilli(Long.parseLong(strT));
                    }
                }
                return Instant.parse(strT);
            }
        } else {
            if (qu0Var.A() == 2) {
                long jE = qu0Var.e();
                qu0Var.i();
                if ("unixtime".equals(str)) {
                    jE *= 1000;
                } else if ("yyyyMMddHHmmss".equals(str)) {
                    int i4 = (int) (jE / RealConnection.IDLE_CONNECTION_HEALTHY_NS);
                    int i5 = (int) ((jE / 100000000) % 100);
                    int i6 = (int) ((jE / 1000000) % 100);
                    int i7 = (int) ((jE / RetrofitCreator.Config.DEFAULT_TIMEOUT) % 100);
                    int i8 = (int) ((jE / 100) % 100);
                    int i9 = (int) (jE % 100);
                    if (type == lx0.a()) {
                        return LocalDateTime.of(i4, i5, i6, i7, i8, i9);
                    }
                }
                if (type == lx0.a()) {
                    return LocalDateTime.ofInstant(Instant.ofEpochMilli(jE), ju0.a.toZoneId());
                }
                if (type == zw0.a()) {
                    return LocalDateTime.ofInstant(Instant.ofEpochMilli(jE), ju0.a.toZoneId()).toLocalDate();
                }
                if (type == vv0.a()) {
                    return LocalDateTime.ofInstant(Instant.ofEpochMilli(jE), ju0.a.toZoneId()).toLocalTime();
                }
                if (type == gw0.a()) {
                    return ZonedDateTime.ofInstant(Instant.ofEpochMilli(jE), ju0.a.toZoneId());
                }
                if (type == vw0.a()) {
                    return Instant.ofEpochMilli(jE);
                }
                throw new UnsupportedOperationException();
            }
            if (qu0Var.A() != 12) {
                throw new UnsupportedOperationException();
            }
            su0 su0VarE = r00Var.E();
            if (type == vw0.a()) {
                Object obj2 = su0VarE.get("epochSecond");
                Object obj3 = su0VarE.get("nano");
                boolean z = obj2 instanceof Number;
                if (z && (obj3 instanceof Number)) {
                    return Instant.ofEpochSecond(bh2.C0((Number) obj2), bh2.C0((Number) obj3));
                }
                if (z) {
                    return Instant.ofEpochSecond(bh2.C0((Number) obj2));
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.time.LocalDateTime g(java.lang.String r17, java.time.format.DateTimeFormatter r18) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ay0.g(java.lang.String, java.time.format.DateTimeFormatter):java.time.LocalDateTime");
    }

    public LocalDate h(String str, String str2, DateTimeFormatter dateTimeFormatter) {
        DateTimeFormatter dateTimeFormatter2;
        DateTimeFormatter dateTimeFormatter3;
        if (dateTimeFormatter == null) {
            if (str.length() == 8) {
                dateTimeFormatter = l;
            }
            int i2 = 0;
            if (str.length() == 10) {
                char cCharAt = str.charAt(4);
                char cCharAt2 = str.charAt(7);
                if (cCharAt == '/' && cCharAt2 == '/') {
                    dateTimeFormatter = m;
                }
                char cCharAt3 = str.charAt(0);
                char cCharAt4 = str.charAt(1);
                char cCharAt5 = str.charAt(2);
                char cCharAt6 = str.charAt(3);
                char cCharAt7 = str.charAt(5);
                if (cCharAt5 == '/' && cCharAt7 == '/') {
                    int i3 = ((cCharAt6 - '0') * 10) + (cCharAt - '0');
                    if (((cCharAt3 - '0') * 10) + (cCharAt4 - '0') > 12) {
                        dateTimeFormatter3 = q;
                    } else if (i3 > 12) {
                        dateTimeFormatter3 = p;
                    } else {
                        String country = Locale.getDefault().getCountry();
                        if (country.equals("US")) {
                            dateTimeFormatter3 = p;
                        } else if (country.equals("BR") || country.equals("AU")) {
                            dateTimeFormatter3 = q;
                        }
                    }
                    dateTimeFormatter = dateTimeFormatter3;
                } else if (cCharAt5 == '.' && cCharAt7 == '.') {
                    dateTimeFormatter = r;
                } else if (cCharAt5 == '-' && cCharAt7 == '-') {
                    dateTimeFormatter = s;
                }
            }
            if (str.length() >= 9) {
                char cCharAt8 = str.charAt(4);
                if (cCharAt8 == 24180) {
                    dateTimeFormatter2 = n;
                } else if (cCharAt8 == 45380) {
                    dateTimeFormatter2 = o;
                }
                dateTimeFormatter = dateTimeFormatter2;
            }
            while (true) {
                if (i2 < str.length()) {
                    char cCharAt9 = str.charAt(i2);
                    if (cCharAt9 < '0' || cCharAt9 > '9') {
                        break;
                    }
                    i2++;
                } else if (str.length() > 8 && str.length() < 19) {
                    return LocalDateTime.ofInstant(Instant.ofEpochMilli(Long.parseLong(str)), ju0.a.toZoneId()).toLocalDate();
                }
            }
        }
        return dateTimeFormatter == null ? LocalDate.parse(str) : LocalDate.parse(str, dateTimeFormatter);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.time.ZonedDateTime i(java.lang.String r16, java.time.format.DateTimeFormatter r17) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ay0.i(java.lang.String, java.time.format.DateTimeFormatter):java.time.ZonedDateTime");
    }

    public final void j(c22 c22Var, TemporalAccessor temporalAccessor, String str) {
        if ("unixtime".equals(str)) {
            if (mx0.a(temporalAccessor)) {
                c22Var.A((int) px0.a(temporalAccessor).toEpochSecond());
                return;
            } else if (nx0.a(temporalAccessor)) {
                c22Var.A((int) vx0.a(temporalAccessor).atZone(ju0.a.toZoneId()).toEpochSecond());
                return;
            }
        }
        if ("millis".equals(str)) {
            Instant instant = mx0.a(temporalAccessor) ? px0.a(temporalAccessor).toInstant() : nx0.a(temporalAccessor) ? vx0.a(temporalAccessor).atZone(ju0.a.toZoneId()).toInstant() : null;
            if (instant != null) {
                c22Var.C(instant.toEpochMilli());
                return;
            }
        }
        c22Var.G((str == "yyyy-MM-dd'T'HH:mm:ss" ? u : DateTimeFormatter.ofPattern(str)).format(temporalAccessor));
    }
}

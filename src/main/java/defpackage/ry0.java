package defpackage;

import java.lang.reflect.Type;
import java.util.Locale;
import java.util.TimeZone;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.Duration;
import org.joda.time.Instant;
import org.joda.time.LocalDate;
import org.joda.time.LocalDateTime;
import org.joda.time.LocalTime;
import org.joda.time.Period;
import org.joda.time.ReadablePartial;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

/* loaded from: classes.dex */
public class ry0 implements zf1, ax, vf1 {
    public static final ry0 a = new ry0();
    public static final DateTimeFormatter b = DateTimeFormat.forPattern("yyyy-MM-dd HH:mm:ss");
    public static final DateTimeFormatter c = DateTimeFormat.forPattern("yyyy-MM-dd HH:mm:ss.SSS");
    public static final DateTimeFormatter d = DateTimeFormat.forPattern("yyyy/MM/dd HH:mm:ss");
    public static final DateTimeFormatter e = DateTimeFormat.forPattern("yyyy年M月d日 HH:mm:ss");
    public static final DateTimeFormatter f = DateTimeFormat.forPattern("yyyy年M月d日 H时m分s秒");
    public static final DateTimeFormatter g = DateTimeFormat.forPattern("yyyy년M월d일 HH:mm:ss");
    public static final DateTimeFormatter h = DateTimeFormat.forPattern("MM/dd/yyyy HH:mm:ss");
    public static final DateTimeFormatter i = DateTimeFormat.forPattern("dd/MM/yyyy HH:mm:ss");
    public static final DateTimeFormatter j = DateTimeFormat.forPattern("dd.MM.yyyy HH:mm:ss");
    public static final DateTimeFormatter k = DateTimeFormat.forPattern("dd-MM-yyyy HH:mm:ss");
    public static final DateTimeFormatter l = DateTimeFormat.forPattern("yyyyMMdd");
    public static final DateTimeFormatter m = DateTimeFormat.forPattern("yyyy/MM/dd");
    public static final DateTimeFormatter n = DateTimeFormat.forPattern("yyyy年M月d日");
    public static final DateTimeFormatter o = DateTimeFormat.forPattern("yyyy년M월d일");
    public static final DateTimeFormatter p = DateTimeFormat.forPattern("MM/dd/yyyy");
    public static final DateTimeFormatter q = DateTimeFormat.forPattern("dd/MM/yyyy");
    public static final DateTimeFormatter r = DateTimeFormat.forPattern("dd.MM.yyyy");
    public static final DateTimeFormatter s = DateTimeFormat.forPattern("dd-MM-yyyy");
    public static final DateTimeFormatter t = DateTimeFormat.forPattern("yyyy-MM-dd HH:mm:ss").withZone(DateTimeZone.getDefault());
    public static final DateTimeFormatter u = DateTimeFormat.forPattern("yyyy-MM-dd'T'HH:mm:ss");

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
        if (type != LocalDateTime.class) {
            c22Var.G(obj.toString());
            return;
        }
        d22 d22Var = d22.UseISO8601DateFormat;
        int iA = d22Var.a();
        LocalDateTime localDateTime = (LocalDateTime) obj;
        String strM = ev0Var.m();
        if (strM == null) {
            strM = ((i2 & iA) != 0 || ev0Var.r(d22Var)) ? "yyyy-MM-dd'T'HH:mm:ss" : ev0Var.r(d22.WriteDateUseDateFormat) ? ju0.e : localDateTime.getMillisOfSecond() == 0 ? "yyyy-MM-dd'T'HH:mm:ss.SSS" : "yyyy-MM-dd'T'HH:mm:ss.SSSSSSSSS";
        }
        if (strM != null) {
            i(c22Var, localDateTime, strM);
        } else {
            c22Var.C(localDateTime.toDateTime(DateTimeZone.forTimeZone(ju0.a)).toInstant().getMillis());
        }
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        return e(r00Var, type, obj, null, 0);
    }

    @Override // defpackage.vf1
    public int c() {
        return 4;
    }

    @Override // defpackage.ax
    public void d(ev0 ev0Var, Object obj, gd gdVar) {
        i(ev0Var.k, (ReadablePartial) obj, gdVar.b());
    }

    public Object e(r00 r00Var, Type type, Object obj, String str, int i2) {
        qu0 qu0Var = r00Var.f;
        if (qu0Var.A() == 8) {
            qu0Var.i();
            return null;
        }
        if (qu0Var.A() == 4) {
            String strT = qu0Var.t();
            qu0Var.i();
            DateTimeFormatter dateTimeFormatterForPattern = str != null ? "yyyy-MM-dd HH:mm:ss".equals(str) ? b : DateTimeFormat.forPattern(str) : null;
            if ("".equals(strT)) {
                return null;
            }
            if (type == LocalDateTime.class) {
                return (strT.length() == 10 || strT.length() == 8) ? g(strT, str, dateTimeFormatterForPattern).toLocalDateTime(LocalTime.MIDNIGHT) : f(strT, dateTimeFormatterForPattern);
            }
            if (type == LocalDate.class) {
                return strT.length() == 23 ? LocalDateTime.parse(strT).toLocalDate() : g(strT, str, dateTimeFormatterForPattern);
            }
            if (type == LocalTime.class) {
                return strT.length() == 23 ? LocalDateTime.parse(strT).toLocalTime() : LocalTime.parse(strT);
            }
            if (type == DateTime.class) {
                if (dateTimeFormatterForPattern == b) {
                    dateTimeFormatterForPattern = t;
                }
                return h(strT, dateTimeFormatterForPattern);
            }
            if (type == DateTimeZone.class) {
                return DateTimeZone.forID(strT);
            }
            if (type == Period.class) {
                return Period.parse(strT);
            }
            if (type == Duration.class) {
                return Duration.parse(strT);
            }
            if (type == Instant.class) {
                int i3 = 0;
                while (true) {
                    if (i3 < strT.length()) {
                        char cCharAt = strT.charAt(i3);
                        if (cCharAt < '0' || cCharAt > '9') {
                            break;
                        }
                        i3++;
                    } else if (strT.length() > 8 && strT.length() < 19) {
                        return new Instant(Long.parseLong(strT));
                    }
                }
                return Instant.parse(strT);
            }
            if (type == DateTimeFormatter.class) {
                return DateTimeFormat.forPattern(strT);
            }
        } else {
            if (qu0Var.A() == 2) {
                long jE = qu0Var.e();
                qu0Var.i();
                TimeZone timeZone = ju0.a;
                if (timeZone == null) {
                    timeZone = TimeZone.getDefault();
                }
                if (type == DateTime.class) {
                    return new DateTime(jE, DateTimeZone.forTimeZone(timeZone));
                }
                LocalDateTime localDateTime = new LocalDateTime(jE, DateTimeZone.forTimeZone(timeZone));
                if (type == LocalDateTime.class) {
                    return localDateTime;
                }
                if (type == LocalDate.class) {
                    return localDateTime.toLocalDate();
                }
                if (type == LocalTime.class) {
                    return localDateTime.toLocalTime();
                }
                if (type == Instant.class) {
                    return new Instant(jE);
                }
                throw new UnsupportedOperationException();
            }
            if (qu0Var.A() != 12) {
                throw new UnsupportedOperationException();
            }
            su0 su0VarE = r00Var.E();
            if (type == Instant.class) {
                Object obj2 = su0VarE.get("epochSecond");
                if (obj2 instanceof Number) {
                    return Instant.ofEpochSecond(bh2.C0((Number) obj2));
                }
                Object obj3 = su0VarE.get("millis");
                if (obj3 instanceof Number) {
                    return Instant.ofEpochMilli(bh2.C0((Number) obj3));
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0128 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.joda.time.LocalDateTime f(java.lang.String r17, org.joda.time.format.DateTimeFormatter r18) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ry0.f(java.lang.String, org.joda.time.format.DateTimeFormatter):org.joda.time.LocalDateTime");
    }

    public LocalDate g(String str, String str2, DateTimeFormatter dateTimeFormatter) {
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
                    return new LocalDateTime(Long.parseLong(str), DateTimeZone.forTimeZone(ju0.a)).toLocalDate();
                }
            }
        }
        return dateTimeFormatter == null ? LocalDate.parse(str) : LocalDate.parse(str, dateTimeFormatter);
    }

    public DateTime h(String str, DateTimeFormatter dateTimeFormatter) {
        if (dateTimeFormatter == null) {
            if (str.length() == 19) {
                char cCharAt = str.charAt(4);
                char cCharAt2 = str.charAt(7);
                char cCharAt3 = str.charAt(10);
                char cCharAt4 = str.charAt(13);
                char cCharAt5 = str.charAt(16);
                if (cCharAt4 == ':' && cCharAt5 == ':') {
                    if (cCharAt == '-' && cCharAt2 == '-') {
                        if (cCharAt3 == 'T') {
                            dateTimeFormatter = u;
                        } else if (cCharAt3 == ' ') {
                            dateTimeFormatter = b;
                        }
                    } else if (cCharAt == '/' && cCharAt2 == '/') {
                        dateTimeFormatter = d;
                    } else {
                        char cCharAt6 = str.charAt(0);
                        char cCharAt7 = str.charAt(1);
                        char cCharAt8 = str.charAt(2);
                        char cCharAt9 = str.charAt(3);
                        char cCharAt10 = str.charAt(5);
                        if (cCharAt8 == '/' && cCharAt10 == '/') {
                            int i2 = ((cCharAt9 - '0') * 10) + (cCharAt - '0');
                            if (((cCharAt6 - '0') * 10) + (cCharAt7 - '0') > 12) {
                                dateTimeFormatter = i;
                            } else if (i2 > 12) {
                                dateTimeFormatter = h;
                            } else {
                                String country = Locale.getDefault().getCountry();
                                if (country.equals("US")) {
                                    dateTimeFormatter = h;
                                } else if (country.equals("BR") || country.equals("AU")) {
                                    dateTimeFormatter = i;
                                }
                            }
                        } else if (cCharAt8 == '.' && cCharAt10 == '.') {
                            dateTimeFormatter = j;
                        } else if (cCharAt8 == '-' && cCharAt10 == '-') {
                            dateTimeFormatter = k;
                        }
                    }
                }
            }
            if (str.length() >= 17) {
                char cCharAt11 = str.charAt(4);
                if (cCharAt11 == 24180) {
                    dateTimeFormatter = str.charAt(str.length() - 1) == 31186 ? f : e;
                } else if (cCharAt11 == 45380) {
                    dateTimeFormatter = g;
                }
            }
        }
        return dateTimeFormatter == null ? DateTime.parse(str) : DateTime.parse(str, dateTimeFormatter);
    }

    public final void i(c22 c22Var, ReadablePartial readablePartial, String str) {
        c22Var.G((str.equals("yyyy-MM-dd'T'HH:mm:ss") ? u : DateTimeFormat.forPattern(str)).print(readablePartial));
    }
}

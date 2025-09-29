package defpackage;

import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class t extends zw {
    @Override // defpackage.zw, defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        return e(r00Var, type, obj, null, 0);
    }

    @Override // defpackage.zw
    public Object e(r00 r00Var, Type type, Object obj, String str, int i) {
        Object objU;
        SimpleDateFormat simpleDateFormat;
        Date date;
        SimpleDateFormat simpleDateFormat2;
        qu0 qu0Var = r00Var.f;
        if (qu0Var.A() == 2) {
            long jE = qu0Var.e();
            qu0Var.o(16);
            if ("unixtime".equals(str)) {
                jE *= 1000;
            }
            objU = Long.valueOf(jE);
        } else {
            Date date2 = null;
            if (qu0Var.A() == 4) {
                String strT = qu0Var.t();
                if (str != null) {
                    if ("yyyy-MM-dd HH:mm:ss.SSSSSSSSS".equals(str) && (type instanceof Class) && ((Class) type).getName().equals("java.sql.Timestamp")) {
                        return bh2.B(strT);
                    }
                    try {
                        simpleDateFormat = new SimpleDateFormat(str, r00Var.f.getLocale());
                    } catch (IllegalArgumentException e) {
                        if (str.contains("T")) {
                            try {
                                simpleDateFormat = new SimpleDateFormat(str.replaceAll("T", "'T'"), r00Var.f.getLocale());
                            } catch (IllegalArgumentException unused) {
                                throw e;
                            }
                        } else {
                            simpleDateFormat = null;
                        }
                    }
                    if (ju0.a != null) {
                        simpleDateFormat.setTimeZone(r00Var.f.u());
                    }
                    try {
                        date = simpleDateFormat.parse(strT);
                    } catch (ParseException unused2) {
                        date = null;
                    }
                    if (date == null && ju0.b == Locale.CHINA) {
                        try {
                            simpleDateFormat2 = new SimpleDateFormat(str, Locale.US);
                        } catch (IllegalArgumentException e2) {
                            simpleDateFormat2 = simpleDateFormat;
                            if (str.contains("T")) {
                                try {
                                    simpleDateFormat2 = new SimpleDateFormat(str.replaceAll("T", "'T'"), r00Var.f.getLocale());
                                } catch (IllegalArgumentException unused3) {
                                    throw e2;
                                }
                            }
                        }
                        simpleDateFormat2.setTimeZone(r00Var.f.u());
                        try {
                            date = simpleDateFormat2.parse(strT);
                        } catch (ParseException unused4) {
                            date = null;
                        }
                    }
                    if (date != null) {
                        date2 = date;
                    } else if (str.equals("yyyy-MM-dd'T'HH:mm:ss.SSS") && strT.length() == 19) {
                        try {
                            SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", ju0.b);
                            simpleDateFormat3.setTimeZone(ju0.a);
                            date2 = simpleDateFormat3.parse(strT);
                        } catch (ParseException unused5) {
                        }
                    }
                }
                if (date2 == null) {
                    qu0Var.o(16);
                    Object obj2 = strT;
                    if (qu0Var.B(cc0.AllowISO8601DateFormat)) {
                        bv0 bv0Var = new bv0(strT);
                        Object time = strT;
                        if (bv0Var.M0()) {
                            time = bv0Var.Z().getTime();
                        }
                        bv0Var.close();
                        obj2 = time;
                    }
                    objU = obj2;
                } else {
                    objU = date2;
                }
            } else if (qu0Var.A() == 8) {
                qu0Var.i();
                objU = date2;
            } else if (qu0Var.A() == 12) {
                qu0Var.i();
                if (qu0Var.A() != 4) {
                    throw new ou0("syntax error");
                }
                if (ju0.c.equals(qu0Var.t())) {
                    qu0Var.i();
                    r00Var.a(17);
                    Class clsI = r00Var.h().i(qu0Var.t(), null, qu0Var.D());
                    if (clsI != null) {
                        type = clsI;
                    }
                    r00Var.a(4);
                    r00Var.a(16);
                }
                qu0Var.s(2);
                if (qu0Var.A() != 2) {
                    throw new ou0("syntax error : " + qu0Var.O());
                }
                long jE2 = qu0Var.e();
                qu0Var.i();
                objU = Long.valueOf(jE2);
                r00Var.a(13);
            } else if (r00Var.q() == 2) {
                r00Var.T(0);
                r00Var.a(16);
                if (qu0Var.A() != 4) {
                    throw new ou0("syntax error");
                }
                if (!"val".equals(qu0Var.t())) {
                    throw new ou0("syntax error");
                }
                qu0Var.i();
                r00Var.a(17);
                objU = r00Var.u();
                r00Var.a(13);
            } else {
                objU = r00Var.u();
            }
        }
        return f(r00Var, type, obj, objU);
    }

    public abstract Object f(r00 r00Var, Type type, Object obj, Object obj2);
}

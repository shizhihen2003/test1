package defpackage;

import com.google.android.material.timepicker.TimeModel;
import java.io.IOException;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

/* loaded from: classes.dex */
public class jh extends zw implements zf1, ax {
    public static final jh b = new jh();
    public DatatypeFactory a;

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) throws IOException {
        char[] charArray;
        c22 c22Var = ev0Var.k;
        if (obj == null) {
            c22Var.D();
            return;
        }
        Calendar gregorianCalendar = obj instanceof XMLGregorianCalendar ? ((XMLGregorianCalendar) obj).toGregorianCalendar() : (Calendar) obj;
        if (!c22Var.i(d22.UseISO8601DateFormat)) {
            ev0Var.x(gregorianCalendar.getTime());
            return;
        }
        char c = c22Var.i(d22.UseSingleQuotes) ? '\'' : '\"';
        c22Var.append(c);
        int i2 = gregorianCalendar.get(1);
        int i3 = gregorianCalendar.get(2) + 1;
        int i4 = gregorianCalendar.get(5);
        int i5 = gregorianCalendar.get(11);
        int i6 = gregorianCalendar.get(12);
        int i7 = gregorianCalendar.get(13);
        int i8 = gregorianCalendar.get(14);
        if (i8 != 0) {
            charArray = "0000-00-00T00:00:00.000".toCharArray();
            pn0.e(i8, 23, charArray);
            pn0.e(i7, 19, charArray);
            pn0.e(i6, 16, charArray);
            pn0.e(i5, 13, charArray);
            pn0.e(i4, 10, charArray);
            pn0.e(i3, 7, charArray);
            pn0.e(i2, 4, charArray);
        } else if (i7 == 0 && i6 == 0 && i5 == 0) {
            charArray = "0000-00-00".toCharArray();
            pn0.e(i4, 10, charArray);
            pn0.e(i3, 7, charArray);
            pn0.e(i2, 4, charArray);
        } else {
            charArray = "0000-00-00T00:00:00".toCharArray();
            pn0.e(i7, 19, charArray);
            pn0.e(i6, 16, charArray);
            pn0.e(i5, 13, charArray);
            pn0.e(i4, 10, charArray);
            pn0.e(i3, 7, charArray);
            pn0.e(i2, 4, charArray);
        }
        c22Var.write(charArray);
        float offset = gregorianCalendar.getTimeZone().getOffset(gregorianCalendar.getTimeInMillis()) / 3600000.0f;
        int i9 = (int) offset;
        if (i9 == 0.0d) {
            c22Var.write(90);
        } else {
            if (i9 > 9) {
                c22Var.write(43);
                c22Var.A(i9);
            } else if (i9 > 0) {
                c22Var.write(43);
                c22Var.write(48);
                c22Var.A(i9);
            } else if (i9 < -9) {
                c22Var.write(45);
                c22Var.A(i9);
            } else if (i9 < 0) {
                c22Var.write(45);
                c22Var.write(48);
                c22Var.A(-i9);
            }
            c22Var.write(58);
            c22Var.append(String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf((int) ((offset - i9) * 60.0f))));
        }
        c22Var.append(c);
    }

    @Override // defpackage.zw, defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        return e(r00Var, type, obj, null, 0);
    }

    @Override // defpackage.vf1
    public int c() {
        return 2;
    }

    @Override // defpackage.ax
    public void d(ev0 ev0Var, Object obj, gd gdVar) {
        c22 c22Var = ev0Var.k;
        String strB = gdVar.b();
        Calendar calendar = (Calendar) obj;
        if (strB.equals("unixtime")) {
            c22Var.A((int) (calendar.getTimeInMillis() / 1000));
            return;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(strB);
        simpleDateFormat.setTimeZone(ev0Var.s);
        c22Var.G(simpleDateFormat.format(calendar.getTime()));
    }

    @Override // defpackage.zw
    public Object e(r00 r00Var, Type type, Object obj, String str, int i) {
        Object objE = oz.a.e(r00Var, type, obj, str, i);
        if (objE instanceof Calendar) {
            return objE;
        }
        Date date = (Date) objE;
        if (date == null) {
            return null;
        }
        qu0 qu0Var = r00Var.f;
        Calendar calendar = Calendar.getInstance(qu0Var.u(), qu0Var.getLocale());
        calendar.setTime(date);
        return type == XMLGregorianCalendar.class ? f((GregorianCalendar) calendar) : calendar;
    }

    public XMLGregorianCalendar f(Calendar calendar) {
        if (this.a == null) {
            try {
                this.a = DatatypeFactory.newInstance();
            } catch (DatatypeConfigurationException e) {
                throw new IllegalStateException("Could not obtain an instance of DatatypeFactory.", e);
            }
        }
        return this.a.newXMLGregorianCalendar((GregorianCalendar) calendar);
    }
}

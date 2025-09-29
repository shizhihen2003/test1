package defpackage;

import com.alibaba.idst.nui.DateUtil;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* loaded from: classes.dex */
public abstract class pr2 {
    public static double a(String str, String str2) throws ParseException {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateUtil.DEFAULT_FORMAT_DATE);
            return (simpleDateFormat.parse(str2).getTime() - simpleDateFormat.parse(str).getTime()) / 86400000;
        } catch (ParseException e) {
            e.printStackTrace();
            return -1.0d;
        }
    }

    public static String b() {
        return c(Calendar.getInstance());
    }

    public static String c(Calendar calendar) {
        return d(calendar.getTime(), DateUtil.DEFAULT_FORMAT_DATE);
    }

    public static String d(Date date, String str) {
        return new SimpleDateFormat(str).format(date);
    }
}

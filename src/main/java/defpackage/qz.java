package defpackage;

import android.content.Context;
import com.luck.picture.lib.R$string;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes2.dex */
public abstract class qz {
    public static final SimpleDateFormat a = new SimpleDateFormat("yyyyMMddHHmmssSSS");
    public static final SimpleDateFormat b = new SimpleDateFormat("yyyy-MM");
    public static final SimpleDateFormat c = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public static int a(long j) {
        try {
            return (int) Math.abs(d() - j);
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public static String b(long j) {
        String str = j < 0 ? "-" : "";
        long jAbs = Math.abs(j) / 1000;
        long j2 = jAbs % 60;
        long j3 = (jAbs / 60) % 60;
        long j4 = jAbs / 3600;
        return j4 > 0 ? String.format(Locale.getDefault(), "%s%d:%02d:%02d", str, Long.valueOf(j4), Long.valueOf(j3), Long.valueOf(j2)) : String.format(Locale.getDefault(), "%s%02d:%02d", str, Long.valueOf(j3), Long.valueOf(j2));
    }

    public static String c(String str) {
        return str + a.format(Long.valueOf(System.currentTimeMillis()));
    }

    public static long d() {
        String strG = lk2.g(Long.valueOf(System.currentTimeMillis()));
        if (strG.length() > 10) {
            strG = strG.substring(0, 10);
        }
        return lk2.e(strG);
    }

    public static String e(Context context, long j) {
        if (String.valueOf(j).length() <= 10) {
            j *= 1000;
        }
        return h(j) ? context.getString(R$string.ps_current_week) : g(j) ? context.getString(R$string.ps_current_month) : b.format(Long.valueOf(j));
    }

    public static String f(long j) {
        if (String.valueOf(j).length() <= 10) {
            j *= 1000;
        }
        return c.format(Long.valueOf(j));
    }

    public static boolean g(long j) {
        Date date = new Date(j);
        SimpleDateFormat simpleDateFormat = b;
        return simpleDateFormat.format(date).equals(simpleDateFormat.format(new Date()));
    }

    public static boolean h(long j) {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(3);
        calendar.setTime(new Date(j));
        return calendar.get(3) == i;
    }

    public static long i(long j) {
        return (j / 1000) * 1000;
    }
}

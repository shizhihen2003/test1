package defpackage;

import android.content.Context;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes.dex */
public final class a42 {
    public static final a42 a = new a42();
    public static su0 b;

    public final void a(Context context) {
        w50.a.c(new File(context.getFilesDir().getPath() + File.separatorChar + n72.a("8DXILoLYz5nsLss=\n", "g1yvQN2qqvo=\n")));
    }

    public final String b() {
        String str = new SimpleDateFormat(n72.a("ZtpijXvI6+p7xzu8Hr/LqiXQaA==\n", "H6Mb9FaFpsc=\n")).format(new Date());
        rt0.e(str, n72.a("9s5guQp0EAa+jzs=\n", "kKES1GsAOCg=\n"));
        return str;
    }

    public final void c(Context context) {
        rt0.f(context, n72.a("TMKAHwcPRw==\n", "L63ua2J3MxE=\n"));
        su0 su0VarE = e(context);
        b = su0VarE;
        if (su0VarE == null || bb0.c(su0VarE, n72.a("ejz16w==\n", "CVWPjkG8kpE=\n")) < 50) {
            return;
        }
        b = new su0();
        a(context);
    }

    public final void d(Context context, su0 su0Var) throws IOException {
        ku0 ku0Var;
        File file = new File(context.getFilesDir().getPath() + File.separatorChar + n72.a("b9RCCtoMr61zz0E=\n", "HL0lZIV+ys4=\n"));
        if (!file.exists()) {
            file.createNewFile();
            b = new su0();
            ku0 ku0Var2 = new ku0();
            ku0Var2.set(0, su0Var);
            su0 su0Var2 = b;
            if (su0Var2 != null) {
                su0Var2.put(n72.a("5fkxHA==\n", "lpBLeaslUzE=\n"), 1);
            }
            su0 su0Var3 = b;
            if (su0Var3 != null) {
                su0Var3.put(n72.a("FAZpVFBpWA==\n", "ZmMKOyINK30=\n"), ku0Var2);
                return;
            }
            return;
        }
        su0 su0Var4 = b;
        Integer numValueOf = su0Var4 != null ? Integer.valueOf(bb0.c(su0Var4, n72.a("ysjdAg==\n", "uaGnZ8hUjds=\n"))) : null;
        Integer num = (numValueOf == null || numValueOf.intValue() != -1) ? numValueOf : null;
        int iIntValue = num != null ? num.intValue() : 0;
        su0 su0Var5 = b;
        if (su0Var5 == null || (ku0Var = bb0.d(su0Var5, n72.a("DRAsgvj2fg==\n", "f3VP7YqSDVM=\n"))) == null) {
            ku0Var = new ku0();
        }
        ku0Var.set(iIntValue, su0Var);
        su0 su0Var6 = b;
        if (su0Var6 != null) {
            su0Var6.put(n72.a("ttWDqfX1tw==\n", "xLDgxoeRxP8=\n"), ku0Var);
        }
        su0 su0Var7 = b;
        if (su0Var7 != null) {
            su0Var7.put(n72.a("6ZZ3UA==\n", "mv8NNVTqmkg=\n"), Integer.valueOf(iIntValue + 1));
        }
    }

    public final su0 e(Context context) {
        rt0.f(context, n72.a("UDoRGRpqVg==\n", "M1V/bX8SIgY=\n"));
        return bb0.i(w50.a.a(context, n72.a("hJqZrKw5vLmYgZo=\n", "9/P+wvNL2do=\n")));
    }

    public final void f(Context context, String str, String str2, String str3) throws IOException {
        rt0.f(context, n72.a("eO6IGiXd7g==\n", "G4HmbkClmq0=\n"));
        rt0.f(str, n72.a("0lfoco8gpKM=\n", "pySNAOFBycY=\n"));
        rt0.f(str2, n72.a("LkQRTFtKrO8gTg==\n", "TStkPigv4o4=\n"));
        rt0.f(str3, n72.a("pbYOM4lu\n", "1sJvR/wd/M0=\n"));
        String strB = b();
        su0 su0Var = new su0();
        su0Var.put(n72.a("yW1b\n", "vAQ/7HEbiyY=\n"), str);
        su0Var.put(n72.a("+a30fpfjC+73pw==\n", "msKBDOSGRY8=\n"), str2);
        su0Var.put(n72.a("7zMm9Q==\n", "m1pLkKKEd8Y=\n"), strB);
        su0Var.put(n72.a("Yz5YMMr6\n", "EEo5RL+J3go=\n"), str3);
        d(context, su0Var);
    }

    public final void g(Context context) throws IOException {
        rt0.f(context, n72.a("FnhNIs0lug==\n", "dRcjVqhdzu4=\n"));
        try {
            if (b != null) {
                FileWriter fileWriter = new FileWriter(context.getFilesDir().getPath() + File.separatorChar + n72.a("dP4Yz8oWEn9o5Rs=\n", "B5d/oZVkdxw=\n"));
                su0 su0Var = b;
                if (su0Var != null) {
                    su0Var.d(fileWriter);
                }
                fileWriter.close();
            }
        } catch (Exception unused) {
        }
    }
}

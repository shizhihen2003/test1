package defpackage;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public abstract class gw2 {
    public static volatile fw2 a;
    public static Properties b = f();

    public static fw2 a() {
        if (a == null) {
            synchronized (gw2.class) {
                try {
                    if (a == null) {
                        fw2 fw2VarB = b(Build.MANUFACTURER);
                        if ("".equals(fw2VarB.a())) {
                            Iterator it = Arrays.asList(fw2.MIUI.a(), fw2.Flyme.a(), fw2.RH.a(), fw2.ColorOS.a(), fw2.FuntouchOS.a(), fw2.SmartisanOS.a(), fw2.AmigoOS.a(), fw2.Sense.a(), fw2.LG.a(), fw2.Google.a(), fw2.NubiaUI.a()).iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    fw2VarB = fw2.Other;
                                    break;
                                }
                                fw2 fw2VarB2 = b((String) it.next());
                                if (!"".equals(fw2VarB2.a())) {
                                    fw2VarB = fw2VarB2;
                                    break;
                                }
                            }
                        }
                        a = fw2VarB;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
                }
            }
        }
        return a;
    }

    public static fw2 b(String str) {
        if (str == null || str.length() <= 0) {
            return fw2.Other;
        }
        fw2 fw2Var = fw2.MIUI;
        if (!str.equals(fw2Var.a())) {
            fw2 fw2Var2 = fw2.Flyme;
            if (!str.equals(fw2Var2.a())) {
                fw2 fw2Var3 = fw2.RH;
                if (!str.equals(fw2Var3.a())) {
                    fw2 fw2Var4 = fw2.ColorOS;
                    if (!str.equals(fw2Var4.a())) {
                        fw2 fw2Var5 = fw2.FuntouchOS;
                        if (!str.equals(fw2Var5.a())) {
                            fw2 fw2Var6 = fw2.SmartisanOS;
                            if (!str.equals(fw2Var6.a())) {
                                fw2 fw2Var7 = fw2.AmigoOS;
                                if (!str.equals(fw2Var7.a())) {
                                    fw2 fw2Var8 = fw2.EUI;
                                    if (!str.equals(fw2Var8.a())) {
                                        fw2 fw2Var9 = fw2.Sense;
                                        if (!str.equals(fw2Var9.a())) {
                                            fw2 fw2Var10 = fw2.LG;
                                            if (!str.equals(fw2Var10.a())) {
                                                fw2 fw2Var11 = fw2.Google;
                                                if (!str.equals(fw2Var11.a())) {
                                                    fw2 fw2Var12 = fw2.NubiaUI;
                                                    if (str.equals(fw2Var12.a()) && r(fw2Var12)) {
                                                        return fw2Var12;
                                                    }
                                                } else if (q(fw2Var11)) {
                                                    return fw2Var11;
                                                }
                                            } else if (p(fw2Var10)) {
                                                return fw2Var10;
                                            }
                                        } else if (o(fw2Var9)) {
                                            return fw2Var9;
                                        }
                                    } else if (n(fw2Var8)) {
                                        return fw2Var8;
                                    }
                                } else if (m(fw2Var7)) {
                                    return fw2Var7;
                                }
                            } else if (l(fw2Var6)) {
                                return fw2Var6;
                            }
                        } else if (k(fw2Var5)) {
                            return fw2Var5;
                        }
                    } else if (j(fw2Var4)) {
                        return fw2Var4;
                    }
                } else if (i(fw2Var3)) {
                    return fw2Var3;
                }
            } else if (g(fw2Var2)) {
                return fw2Var2;
            }
        } else if (d(fw2Var)) {
            return fw2Var;
        }
        return fw2.Other;
    }

    public static void c(fw2 fw2Var, String str) {
        Matcher matcher = Pattern.compile("([\\d.]+)[^\\d]*").matcher(str);
        if (matcher.find()) {
            try {
                String strGroup = matcher.group(1);
                fw2Var.c(strGroup);
                fw2Var.b(Integer.parseInt(strGroup.split("\\.")[0]));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static boolean d(fw2 fw2Var) {
        if (TextUtils.isEmpty(e("ro.miui.ui.version.name"))) {
            return false;
        }
        String strE = e("ro.build.version.incremental");
        c(fw2Var, strE);
        fw2Var.e(strE);
        return true;
    }

    public static String e(String str) {
        String property = b.getProperty("[" + str + "]", null);
        return TextUtils.isEmpty(property) ? h(str) : property.replace("[", "").replace("]", "");
    }

    public static Properties f() throws IOException {
        Properties properties = new Properties();
        try {
            properties.load(Runtime.getRuntime().exec("getprop").getInputStream());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return properties;
    }

    public static boolean g(fw2 fw2Var) {
        String strE = e("ro.flyme.published");
        String strE2 = e("ro.meizu.setupwizard.flyme");
        if (TextUtils.isEmpty(strE) && TextUtils.isEmpty(strE2)) {
            return false;
        }
        String strE3 = e("ro.build.display.id");
        c(fw2Var, strE3);
        fw2Var.e(strE3);
        return true;
    }

    public static String h(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str))).getInputStream()), 1024);
        } catch (IOException unused) {
            bufferedReader = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            String line = bufferedReader.readLine();
            bufferedReader.close();
            try {
                bufferedReader.close();
            } catch (IOException unused2) {
            }
            return line;
        } catch (IOException unused3) {
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException unused4) {
                }
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (IOException unused5) {
                }
            }
            throw th;
        }
    }

    public static boolean i(fw2 fw2Var) {
        String strE = e("ro.build.version.emui");
        if (TextUtils.isEmpty(strE)) {
            return false;
        }
        c(fw2Var, strE);
        fw2Var.e(strE);
        return true;
    }

    public static boolean j(fw2 fw2Var) {
        String strE = e("ro.build.version.opporom");
        if (TextUtils.isEmpty(strE)) {
            return false;
        }
        c(fw2Var, strE);
        fw2Var.e(strE);
        return true;
    }

    public static boolean k(fw2 fw2Var) {
        String strE = e("ro.vivo.os.build.display.id");
        if (TextUtils.isEmpty(strE)) {
            return false;
        }
        c(fw2Var, strE);
        fw2Var.e(strE);
        return true;
    }

    public static boolean l(fw2 fw2Var) {
        String strE = e("ro.smartisan.version");
        if (TextUtils.isEmpty(strE)) {
            return false;
        }
        c(fw2Var, strE);
        fw2Var.e(strE);
        return true;
    }

    public static boolean m(fw2 fw2Var) {
        String strE = e("ro.build.display.id");
        if (TextUtils.isEmpty(strE) || !strE.matches("amigo([\\d.]+)[a-zA-Z]*")) {
            return false;
        }
        c(fw2Var, strE);
        fw2Var.e(strE);
        return true;
    }

    public static boolean n(fw2 fw2Var) {
        String strE = e("ro.letv.release.version");
        if (TextUtils.isEmpty(strE)) {
            return false;
        }
        c(fw2Var, strE);
        fw2Var.e(strE);
        return true;
    }

    public static boolean o(fw2 fw2Var) {
        String strE = e("ro.build.sense.version");
        if (TextUtils.isEmpty(strE)) {
            return false;
        }
        c(fw2Var, strE);
        fw2Var.e(strE);
        return true;
    }

    public static boolean p(fw2 fw2Var) {
        String strE = e("sys.lge.lgmdm_version");
        if (TextUtils.isEmpty(strE)) {
            return false;
        }
        c(fw2Var, strE);
        fw2Var.e(strE);
        return true;
    }

    public static boolean q(fw2 fw2Var) {
        if (!"android-google".equals(e("ro.com.google.clientidbase"))) {
            return false;
        }
        String strE = e("ro.build.version.release");
        fw2Var.b(Build.VERSION.SDK_INT);
        fw2Var.e(strE);
        return true;
    }

    public static boolean r(fw2 fw2Var) {
        String strE = e("ro.build.nubia.rom.code");
        if (TextUtils.isEmpty(strE)) {
            return false;
        }
        c(fw2Var, strE);
        fw2Var.e(strE);
        return true;
    }
}

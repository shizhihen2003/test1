package defpackage;

import java.text.SimpleDateFormat;

/* loaded from: classes2.dex */
public abstract class rz {
    public static final SimpleDateFormat a = new SimpleDateFormat("yyyyMMddHHmmssSSS");

    public static String a(String str) {
        return str + a.format(Long.valueOf(System.currentTimeMillis()));
    }
}

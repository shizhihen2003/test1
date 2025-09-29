package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes.dex */
public abstract class d8 {
    public static final ConcurrentMap a = new ConcurrentHashMap();

    public static PackageInfo a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append("Cannot resolve info for");
            sb.append(context.getPackageName());
            return null;
        }
    }

    public static String b(PackageInfo packageInfo) {
        return packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString();
    }

    public static oz0 c(Context context) {
        String packageName = context.getPackageName();
        ConcurrentMap concurrentMap = a;
        oz0 oz0Var = (oz0) concurrentMap.get(packageName);
        if (oz0Var != null) {
            return oz0Var;
        }
        oz0 oz0VarD = d(context);
        oz0 oz0Var2 = (oz0) concurrentMap.putIfAbsent(packageName, oz0VarD);
        return oz0Var2 == null ? oz0VarD : oz0Var2;
    }

    public static oz0 d(Context context) {
        return new wf1(b(a(context)));
    }
}

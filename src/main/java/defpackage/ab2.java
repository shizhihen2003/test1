package defpackage;

import android.os.Build;
import defpackage.yr1;

/* loaded from: classes2.dex */
public final class ab2 implements yr1.b {
    @Override // yr1.b
    public String a(String str) {
        return (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }

    @Override // yr1.b
    public String b(String str) {
        return str.substring(3, str.length() - 3);
    }

    @Override // yr1.b
    public String[] c() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        return !cd2.a(str) ? new String[]{Build.CPU_ABI, str} : new String[]{Build.CPU_ABI};
    }

    @Override // yr1.b
    public void d(String str) {
        System.load(str);
    }

    @Override // yr1.b
    public void loadLibrary(String str) {
        System.loadLibrary(str);
    }
}

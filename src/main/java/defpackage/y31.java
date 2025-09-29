package defpackage;

import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class y31 implements c61 {
    public static final Set a = new HashSet();

    @Override // defpackage.c61
    public void a(String str, Throwable th) {
        boolean z = p01.a;
    }

    @Override // defpackage.c61
    public void b(String str) {
        e(str, null);
    }

    @Override // defpackage.c61
    public void c(String str, Throwable th) {
        Set set = a;
        if (set.contains(str)) {
            return;
        }
        set.add(str);
    }

    @Override // defpackage.c61
    public void d(String str) {
        c(str, null);
    }

    public void e(String str, Throwable th) {
        boolean z = p01.a;
    }
}

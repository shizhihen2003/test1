package defpackage;

import com.facebook.common.statfs.StatFsHelper;
import defpackage.dd0;

/* loaded from: classes2.dex */
public class h00 implements dd0.a {
    @Override // dd0.a
    public int a(int i, String str, String str2, long j) {
        if (j < 1048576) {
            return 1;
        }
        if (j < 5242880) {
            return 2;
        }
        if (j < 52428800) {
            return 3;
        }
        return j < StatFsHelper.DEFAULT_DISK_RED_LEVEL_IN_BYTES ? 4 : 5;
    }
}

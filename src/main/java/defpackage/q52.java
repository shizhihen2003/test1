package defpackage;

import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class q52 {
    public static /* synthetic */ int c(LocalMediaFolder localMediaFolder, LocalMediaFolder localMediaFolder2) {
        if (localMediaFolder.d() == null || localMediaFolder2.d() == null) {
            return 0;
        }
        return Integer.compare(localMediaFolder2.h(), localMediaFolder.h());
    }

    public static /* synthetic */ int d(LocalMedia localMedia, LocalMedia localMedia2) {
        return Long.compare(localMedia2.m(), localMedia.m());
    }

    public static void e(List list) {
        Collections.sort(list, new Comparator() { // from class: p52
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return q52.c((LocalMediaFolder) obj, (LocalMediaFolder) obj2);
            }
        });
    }

    public static void f(List list) {
        Collections.sort(list, new Comparator() { // from class: o52
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return q52.d((LocalMedia) obj, (LocalMedia) obj2);
            }
        });
    }
}

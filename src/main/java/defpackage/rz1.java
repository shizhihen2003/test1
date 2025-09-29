package defpackage;

import android.content.Context;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public abstract class rz1 {

    public class a implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.isDirectory();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList a(android.content.Context r24, java.lang.String r25) throws java.security.NoSuchAlgorithmException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz1.a(android.content.Context, java.lang.String):java.util.ArrayList");
    }

    public static LocalMediaFolder b(Context context, String str) throws NoSuchAlgorithmException, IOException {
        ArrayList arrayListA = a(context, str);
        if (arrayListA == null || arrayListA.size() <= 0) {
            return null;
        }
        q52.f(arrayListA);
        LocalMedia localMedia = (LocalMedia) arrayListA.get(0);
        LocalMediaFolder localMediaFolder = new LocalMediaFolder();
        localMediaFolder.p(localMedia.u());
        localMediaFolder.n(localMedia.v());
        localMediaFolder.o(localMedia.r());
        localMediaFolder.k(localMedia.f());
        localMediaFolder.q(arrayListA.size());
        localMediaFolder.m(arrayListA);
        return localMediaFolder;
    }
}

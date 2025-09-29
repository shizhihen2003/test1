package defpackage;

import android.content.Context;
import defpackage.i40;
import java.io.File;

/* loaded from: classes.dex */
public final class qt0 extends i40 {

    public class a implements i40.a {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;

        public a(Context context, String str) {
            this.a = context;
            this.b = str;
        }

        @Override // i40.a
        public File a() {
            File cacheDir = this.a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.b != null ? new File(cacheDir, this.b) : cacheDir;
        }
    }

    public qt0(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public qt0(Context context, String str, long j) {
        super(new a(context, str), j);
    }
}

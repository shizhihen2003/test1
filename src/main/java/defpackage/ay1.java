package defpackage;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import defpackage.rb1;
import java.io.InputStream;

/* loaded from: classes.dex */
public class ay1 implements rb1 {
    public final rb1 a;
    public final Resources b;

    public static final class a implements sb1 {
        public final Resources a;

        public a(Resources resources) {
            this.a = resources;
        }

        @Override // defpackage.sb1
        public rb1 b(hc1 hc1Var) {
            return new ay1(this.a, hc1Var.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class b implements sb1 {
        public final Resources a;

        public b(Resources resources) {
            this.a = resources;
        }

        @Override // defpackage.sb1
        public rb1 b(hc1 hc1Var) {
            return new ay1(this.a, hc1Var.d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static class c implements sb1 {
        public final Resources a;

        public c(Resources resources) {
            this.a = resources;
        }

        @Override // defpackage.sb1
        public rb1 b(hc1 hc1Var) {
            return new ay1(this.a, hc1Var.d(Uri.class, InputStream.class));
        }
    }

    public static class d implements sb1 {
        public final Resources a;

        public d(Resources resources) {
            this.a = resources;
        }

        @Override // defpackage.sb1
        public rb1 b(hc1 hc1Var) {
            return new ay1(this.a, si2.c());
        }
    }

    public ay1(Resources resources, rb1 rb1Var) {
        this.b = resources;
        this.a = rb1Var;
    }

    @Override // defpackage.rb1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rb1.a b(Integer num, int i, int i2, ji1 ji1Var) {
        Uri uriD = d(num);
        if (uriD == null) {
            return null;
        }
        return this.a.b(uriD, i, i2, ji1Var);
    }

    public final Uri d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.b.getResourcePackageName(num.intValue()) + '/' + this.b.getResourceTypeName(num.intValue()) + '/' + this.b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException unused) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Received invalid resource id: ");
            sb.append(num);
            return null;
        }
    }

    @Override // defpackage.rb1
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean a(Integer num) {
        return true;
    }
}

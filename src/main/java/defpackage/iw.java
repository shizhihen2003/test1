package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import cn.leancloud.LCStatus;
import java.util.Objects;

/* loaded from: classes.dex */
public final class iw {
    public final f a;

    public static final class a {
        public final c a;

        public a(ClipData clipData, int i) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.a = new b(clipData, i);
            } else {
                this.a = new d(clipData, i);
            }
        }

        public iw a() {
            return this.a.build();
        }

        public a b(Bundle bundle) {
            this.a.a(bundle);
            return this;
        }

        public a c(int i) {
            this.a.c(i);
            return this;
        }

        public a d(Uri uri) {
            this.a.b(uri);
            return this;
        }
    }

    public static final class b implements c {
        public final ContentInfo.Builder a;

        public b(ClipData clipData, int i) {
            this.a = lw.a(clipData, i);
        }

        @Override // iw.c
        public void a(Bundle bundle) {
            this.a.setExtras(bundle);
        }

        @Override // iw.c
        public void b(Uri uri) {
            this.a.setLinkUri(uri);
        }

        @Override // iw.c
        public iw build() {
            return new iw(new e(this.a.build()));
        }

        @Override // iw.c
        public void c(int i) {
            this.a.setFlags(i);
        }
    }

    public interface c {
        void a(Bundle bundle);

        void b(Uri uri);

        iw build();

        void c(int i);
    }

    public static final class d implements c {
        public ClipData a;
        public int b;
        public int c;
        public Uri d;
        public Bundle e;

        public d(ClipData clipData, int i) {
            this.a = clipData;
            this.b = i;
        }

        @Override // iw.c
        public void a(Bundle bundle) {
            this.e = bundle;
        }

        @Override // iw.c
        public void b(Uri uri) {
            this.d = uri;
        }

        @Override // iw.c
        public iw build() {
            return new iw(new g(this));
        }

        @Override // iw.c
        public void c(int i) {
            this.c = i;
        }
    }

    public static final class e implements f {
        public final ContentInfo a;

        public e(ContentInfo contentInfo) {
            this.a = hw.a(rn1.g(contentInfo));
        }

        @Override // iw.f
        public ClipData a() {
            return this.a.getClip();
        }

        @Override // iw.f
        public int b() {
            return this.a.getFlags();
        }

        @Override // iw.f
        public ContentInfo c() {
            return this.a;
        }

        @Override // iw.f
        public int d() {
            return this.a.getSource();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.a + "}";
        }
    }

    public interface f {
        ClipData a();

        int b();

        ContentInfo c();

        int d();
    }

    public static final class g implements f {
        public final ClipData a;
        public final int b;
        public final int c;
        public final Uri d;
        public final Bundle e;

        public g(d dVar) {
            this.a = (ClipData) rn1.g(dVar.a);
            this.b = rn1.c(dVar.b, 0, 5, LCStatus.ATTR_SOURCE);
            this.c = rn1.f(dVar.c, 1);
            this.d = dVar.d;
            this.e = dVar.e;
        }

        @Override // iw.f
        public ClipData a() {
            return this.a;
        }

        @Override // iw.f
        public int b() {
            return this.c;
        }

        @Override // iw.f
        public ContentInfo c() {
            return null;
        }

        @Override // iw.f
        public int d() {
            return this.b;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("ContentInfoCompat{clip=");
            sb.append(this.a.getDescription());
            sb.append(", source=");
            sb.append(iw.e(this.b));
            sb.append(", flags=");
            sb.append(iw.a(this.c));
            if (this.d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.d.toString().length() + ")";
            }
            sb.append(str);
            sb.append(this.e != null ? ", hasExtras" : "");
            sb.append("}");
            return sb.toString();
        }
    }

    public iw(f fVar) {
        this.a = fVar;
    }

    public static String a(int i) {
        return (i & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i);
    }

    public static String e(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? String.valueOf(i) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP";
    }

    public static iw g(ContentInfo contentInfo) {
        return new iw(new e(contentInfo));
    }

    public ClipData b() {
        return this.a.a();
    }

    public int c() {
        return this.a.b();
    }

    public int d() {
        return this.a.d();
    }

    public ContentInfo f() {
        ContentInfo contentInfoC = this.a.c();
        Objects.requireNonNull(contentInfoC);
        return hw.a(contentInfoC);
    }

    public String toString() {
        return this.a.toString();
    }
}

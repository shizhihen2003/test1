package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* loaded from: classes.dex */
public final class ts0 {
    public final c a;

    public static final class b implements c {
        public final Uri a;
        public final ClipDescription b;
        public final Uri c;

        public b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.a = uri;
            this.b = clipDescription;
            this.c = uri2;
        }

        @Override // ts0.c
        public Uri a() {
            return this.a;
        }

        @Override // ts0.c
        public void b() {
        }

        @Override // ts0.c
        public Uri c() {
            return this.c;
        }

        @Override // ts0.c
        public ClipDescription d() {
            return this.b;
        }

        @Override // ts0.c
        public Object e() {
            return null;
        }
    }

    public interface c {
        Uri a();

        void b();

        Uri c();

        ClipDescription d();

        Object e();
    }

    public ts0(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.a = new a(uri, clipDescription, uri2);
        } else {
            this.a = new b(uri, clipDescription, uri2);
        }
    }

    public static ts0 f(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new ts0(new a(obj));
        }
        return null;
    }

    public Uri a() {
        return this.a.a();
    }

    public ClipDescription b() {
        return this.a.d();
    }

    public Uri c() {
        return this.a.c();
    }

    public void d() {
        this.a.b();
    }

    public Object e() {
        return this.a.e();
    }

    public static final class a implements c {
        public final InputContentInfo a;

        public a(Object obj) {
            this.a = (InputContentInfo) obj;
        }

        @Override // ts0.c
        public Uri a() {
            return this.a.getContentUri();
        }

        @Override // ts0.c
        public void b() {
            this.a.requestPermission();
        }

        @Override // ts0.c
        public Uri c() {
            return this.a.getLinkUri();
        }

        @Override // ts0.c
        public ClipDescription d() {
            return this.a.getDescription();
        }

        @Override // ts0.c
        public Object e() {
            return this.a;
        }

        public a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    public ts0(c cVar) {
        this.a = cVar;
    }
}

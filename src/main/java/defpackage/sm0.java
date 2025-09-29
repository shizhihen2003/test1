package defpackage;

import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import cn.leancloud.im.v2.messages.LCIMFileMessage;
import com.facebook.common.time.Clock;
import java.util.Locale;

/* loaded from: classes2.dex */
public abstract class sm0 {
    public static final Uri c = MediaStore.Files.getContentUri("external");
    public static final String[] d = {"_id", "_data", "mime_type", "width", "height", LCIMFileMessage.DURATION, "_size", "bucket_display_name", "_display_name", "bucket_id", "date_added", "orientation"};
    public static final String[] e = {"_id", "_data", "mime_type", "width", "height", LCIMFileMessage.DURATION, "_size", "bucket_display_name", "_display_name", "bucket_id", "date_added", "orientation", "COUNT(*) AS count"};
    public final Context a;
    public final h12 b;

    public sm0(Context context, h12 h12Var) {
        this.a = context;
        this.b = h12Var;
    }

    public h12 a() {
        return this.b;
    }

    public Context b() {
        return this.a;
    }

    public String c() {
        return String.format(Locale.CHINA, "%d <%s duration and duration <= %d", Long.valueOf(Math.max(0L, a().r)), "=", Long.valueOf(a().q == 0 ? Clock.MAX_TIME : a().q));
    }

    public String d() {
        return String.format(Locale.CHINA, "%d <%s _size and _size <= %d", Long.valueOf(Math.max(0L, a().y)), "=", Long.valueOf(a().x == 0 ? Clock.MAX_TIME : a().x));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String e() {
        /*
            r10 = this;
            h12 r0 = r10.a()
            java.util.List r0 = r0.Q
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>(r0)
            java.util.Iterator r0 = r1.iterator()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r3 = -1
        L15:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L99
            java.lang.Object r4 = r0.next()
            java.lang.String r4 = (java.lang.String) r4
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 == 0) goto L28
            goto L15
        L28:
            h12 r5 = r10.a()
            int r5 = r5.a
            int r6 = defpackage.f12.d()
            java.lang.String r7 = "audio"
            java.lang.String r8 = "image"
            if (r5 != r6) goto L45
            boolean r5 = r4.startsWith(r8)
            if (r5 != 0) goto L15
            boolean r5 = r4.startsWith(r7)
            if (r5 == 0) goto L79
            goto L15
        L45:
            h12 r5 = r10.a()
            int r5 = r5.a
            int r6 = defpackage.f12.c()
            java.lang.String r9 = "video"
            if (r5 != r6) goto L60
            boolean r5 = r4.startsWith(r7)
            if (r5 != 0) goto L15
            boolean r5 = r4.startsWith(r9)
            if (r5 == 0) goto L79
            goto L15
        L60:
            h12 r5 = r10.a()
            int r5 = r5.a
            int r6 = defpackage.f12.b()
            if (r5 != r6) goto L79
            boolean r5 = r4.startsWith(r9)
            if (r5 != 0) goto L15
            boolean r5 = r4.startsWith(r8)
            if (r5 == 0) goto L79
            goto L15
        L79:
            int r3 = r3 + 1
            if (r3 != 0) goto L80
            java.lang.String r5 = " AND "
            goto L82
        L80:
            java.lang.String r5 = " OR "
        L82:
            r2.append(r5)
            java.lang.String r5 = "mime_type"
            r2.append(r5)
            java.lang.String r5 = "='"
            r2.append(r5)
            r2.append(r4)
            java.lang.String r4 = "'"
            r2.append(r4)
            goto L15
        L99:
            h12 r0 = r10.a()
            int r0 = r0.a
            int r3 = defpackage.f12.d()
            if (r0 == r3) goto Lbc
            h12 r0 = r10.a()
            boolean r0 = r0.E
            if (r0 != 0) goto Lbc
            java.lang.String r0 = defpackage.ol1.q()
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto Lbc
            java.lang.String r0 = " AND (mime_type!='image/gif')"
            r2.append(r0)
        Lbc:
            java.lang.String r0 = r2.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sm0.e():java.lang.String");
    }

    public abstract void f(long j, int i, int i2, hh1 hh1Var);

    public abstract void loadAllAlbum(gh1 gh1Var);

    public abstract void loadOnlyInAppDirAllMedia(fh1 fh1Var);
}

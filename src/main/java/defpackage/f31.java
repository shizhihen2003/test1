package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import cn.leancloud.command.ConversationControlPacket;
import com.luck.picture.lib.R$string;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import defpackage.zl1;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import okhttp3.internal.ws.RealWebSocket;

/* loaded from: classes2.dex */
public final class f31 extends sm0 {

    public class a extends zl1.e {
        public final /* synthetic */ long f;
        public final /* synthetic */ int g;
        public final /* synthetic */ int i;
        public final /* synthetic */ hh1 j;

        public a(long j, int i, int i2, hh1 hh1Var) {
            this.f = j;
            this.g = i;
            this.i = i2;
            this.j = hh1Var;
        }

        @Override // zl1.f
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public s91 d() {
            String strE;
            ArrayList arrayListA;
            Cursor cursorQuery = null;
            try {
                try {
                    boolean z = true;
                    if (k02.g()) {
                        String strR = f31.this.r(this.f);
                        String[] strArrS = f31.this.s(this.f);
                        int i = this.g;
                        cursorQuery = f31.this.b().getContentResolver().query(sm0.c, sm0.d, aa1.a(strR, strArrS, i, (this.i - 1) * i, f31.this.E()), null);
                    } else {
                        if (this.i == -1) {
                            strE = f31.this.E();
                        } else {
                            strE = f31.this.E() + " limit " + this.g + " offset " + ((this.i - 1) * this.g);
                        }
                        cursorQuery = f31.this.b().getContentResolver().query(sm0.c, sm0.d, f31.this.r(this.f), f31.this.s(this.f), strE);
                    }
                    if (cursorQuery == null) {
                        if (cursorQuery != null && !cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                        return new s91();
                    }
                    ArrayList arrayList = new ArrayList();
                    if (cursorQuery.getCount() > 0) {
                        cursorQuery.moveToFirst();
                        do {
                            LocalMedia localMediaG = f31.this.G(cursorQuery, false);
                            if (localMediaG != null) {
                                arrayList.add(localMediaG);
                            }
                        } while (cursorQuery.moveToNext());
                    }
                    if (this.f == -1 && this.i == 1 && (arrayListA = rz1.a(f31.this.b(), f31.this.a().Y)) != null) {
                        arrayList.addAll(arrayListA);
                        q52.f(arrayList);
                    }
                    if (cursorQuery.getCount() <= 0) {
                        z = false;
                    }
                    s91 s91Var = new s91(z, arrayList);
                    if (!cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    return s91Var;
                } catch (Exception e) {
                    e.printStackTrace();
                    Uri uri = sm0.c;
                    StringBuilder sb = new StringBuilder();
                    sb.append("loadMedia Page Data Error: ");
                    sb.append(e.getMessage());
                    s91 s91Var2 = new s91();
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    return s91Var2;
                }
            } catch (Throwable th) {
                if (cursorQuery != null && !cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
                throw th;
            }
        }

        @Override // zl1.f
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void i(s91 s91Var) {
            zl1.d(this);
            hh1 hh1Var = this.j;
            if (hh1Var != null) {
                ArrayList arrayList = s91Var.b;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                hh1Var.a(arrayList, s91Var.a);
            }
        }
    }

    public class b extends zl1.e {
        public final /* synthetic */ fh1 f;

        public b(fh1 fh1Var) {
            this.f = fh1Var;
        }

        @Override // zl1.f
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public LocalMediaFolder d() {
            return rz1.b(f31.this.b(), f31.this.a().Y);
        }

        @Override // zl1.f
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void i(LocalMediaFolder localMediaFolder) {
            zl1.d(this);
            fh1 fh1Var = this.f;
            if (fh1Var != null) {
                fh1Var.a(localMediaFolder);
            }
        }
    }

    public class c extends zl1.e {
        public final /* synthetic */ gh1 f;

        public c(gh1 gh1Var) {
            this.f = gh1Var;
        }

        @Override // zl1.f
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public List d() {
            int iH;
            String string;
            Context contextB;
            int i;
            Cursor cursorQuery = f31.this.b().getContentResolver().query(sm0.c, f31.this.F() ? sm0.d : sm0.e, f31.this.x(), f31.this.y(), f31.this.E());
            try {
                if (cursorQuery != null) {
                    try {
                        int count = cursorQuery.getCount();
                        ArrayList<LocalMediaFolder> arrayList = new ArrayList();
                        if (count > 0) {
                            String str = "bucket_id";
                            if (f31.this.F()) {
                                HashMap map = new HashMap();
                                HashSet hashSet = new HashSet();
                                while (cursorQuery.moveToNext()) {
                                    if (f31.this.a().E0) {
                                        LocalMedia localMediaG = f31.this.G(cursorQuery, true);
                                        if (localMediaG != null) {
                                            localMediaG.M();
                                        }
                                    }
                                    long j = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow(str));
                                    Long l = (Long) map.get(Long.valueOf(j));
                                    map.put(Long.valueOf(j), l == null ? 1L : Long.valueOf(l.longValue() + 1));
                                    if (!hashSet.contains(Long.valueOf(j))) {
                                        LocalMediaFolder localMediaFolder = new LocalMediaFolder();
                                        localMediaFolder.k(j);
                                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("bucket_display_name"));
                                        String string3 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("mime_type"));
                                        if (map.containsKey(Long.valueOf(j))) {
                                            long jLongValue = ((Long) map.get(Long.valueOf(j))).longValue();
                                            String str2 = str;
                                            long j2 = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"));
                                            localMediaFolder.p(string2);
                                            localMediaFolder.q(lk2.c(Long.valueOf(jLongValue)));
                                            localMediaFolder.n(aa1.k(j2, string3));
                                            localMediaFolder.o(string3);
                                            arrayList.add(localMediaFolder);
                                            hashSet.add(Long.valueOf(j));
                                            str = str2;
                                        }
                                    }
                                }
                                iH = 0;
                                for (LocalMediaFolder localMediaFolder2 : arrayList) {
                                    int iC = lk2.c(map.get(Long.valueOf(localMediaFolder2.b())));
                                    localMediaFolder2.q(iC);
                                    iH += iC;
                                }
                            } else {
                                String str3 = "bucket_id";
                                cursorQuery.moveToFirst();
                                int i2 = 0;
                                while (true) {
                                    String string4 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                                    String string5 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("bucket_display_name"));
                                    String string6 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("mime_type"));
                                    String str4 = str3;
                                    long j3 = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow(str4));
                                    int i3 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(ConversationControlPacket.ConversationControlOp.COUNT));
                                    LocalMediaFolder localMediaFolder3 = new LocalMediaFolder();
                                    localMediaFolder3.k(j3);
                                    localMediaFolder3.n(string4);
                                    localMediaFolder3.p(string5);
                                    localMediaFolder3.o(string6);
                                    localMediaFolder3.q(i3);
                                    arrayList.add(localMediaFolder3);
                                    i2 += i3;
                                    if (!cursorQuery.moveToNext()) {
                                        break;
                                    }
                                    str3 = str4;
                                }
                                iH = i2;
                            }
                            LocalMediaFolder localMediaFolder4 = new LocalMediaFolder();
                            LocalMediaFolder localMediaFolderB = rz1.b(f31.this.b(), f31.this.a().Y);
                            if (localMediaFolderB != null) {
                                arrayList.add(localMediaFolderB);
                                long jLastModified = new File(localMediaFolderB.e()).lastModified();
                                iH += localMediaFolderB.h();
                                localMediaFolder4.m(new ArrayList());
                                if (cursorQuery.moveToFirst()) {
                                    localMediaFolder4.n(k02.f() ? f31.p(cursorQuery) : f31.q(cursorQuery));
                                    localMediaFolder4.o(f31.o(cursorQuery));
                                    if (jLastModified > (ol1.d(localMediaFolder4.e()) ? new File(il1.i(f31.this.b(), Uri.parse(localMediaFolder4.e()))).lastModified() : new File(localMediaFolder4.e()).lastModified())) {
                                        localMediaFolder4.n(localMediaFolderB.e());
                                        localMediaFolder4.o(localMediaFolderB.f());
                                    }
                                }
                            } else if (cursorQuery.moveToFirst()) {
                                localMediaFolder4.n(k02.f() ? f31.p(cursorQuery) : f31.q(cursorQuery));
                                localMediaFolder4.o(f31.o(cursorQuery));
                            }
                            if (iH == 0) {
                                if (!cursorQuery.isClosed()) {
                                    cursorQuery.close();
                                }
                                return arrayList;
                            }
                            q52.e(arrayList);
                            localMediaFolder4.q(iH);
                            localMediaFolder4.k(-1L);
                            if (TextUtils.isEmpty(f31.this.a().c0)) {
                                if (f31.this.a().a == f12.b()) {
                                    contextB = f31.this.b();
                                    i = R$string.ps_all_audio;
                                } else {
                                    contextB = f31.this.b();
                                    i = R$string.ps_camera_roll;
                                }
                                string = contextB.getString(i);
                            } else {
                                string = f31.this.a().c0;
                            }
                            localMediaFolder4.p(string);
                            arrayList.add(0, localMediaFolder4);
                            if (f31.this.a().m0 && f31.this.a().a == f12.a()) {
                                f31.this.H(arrayList);
                            }
                            if (!cursorQuery.isClosed()) {
                                cursorQuery.close();
                            }
                            return arrayList;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Uri uri = sm0.c;
                        StringBuilder sb = new StringBuilder();
                        sb.append("loadAllMedia Data Error: ");
                        sb.append(e.getMessage());
                        if (!cursorQuery.isClosed()) {
                        }
                    }
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                } else if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return new ArrayList();
            } catch (Throwable th) {
                if (!cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
                throw th;
            }
        }

        @Override // zl1.f
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void i(List list) {
            zl1.d(this);
            LocalMedia.c();
            gh1 gh1Var = this.f;
            if (gh1Var != null) {
                gh1Var.a(list);
            }
        }
    }

    public f31(Context context, h12 h12Var) {
        super(context, h12Var);
    }

    private String A(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (F()) {
            sb.append("media_type");
            sb.append("=?");
            sb.append(str2);
            sb.append(" AND ");
            sb.append(str);
            return sb.toString();
        }
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str2);
        sb.append(") AND ");
        sb.append(str);
        sb.append(")");
        sb.append(" GROUP BY (bucket_id");
        return sb.toString();
    }

    private String B(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (F()) {
            sb.append("media_type");
            sb.append("=?");
            sb.append(str2);
            sb.append(" AND ");
            sb.append(str);
            return sb.toString();
        }
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str2);
        sb.append(") AND ");
        sb.append(str);
        sb.append(")");
        sb.append(" GROUP BY (bucket_id");
        return sb.toString();
    }

    public static String[] C(int i, long j) {
        String strValueOf = String.valueOf(i);
        return j == -1 ? new String[]{strValueOf} : new String[]{strValueOf, lk2.g(Long.valueOf(j))};
    }

    private String D(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (F()) {
            sb.append("media_type");
            sb.append("=?");
            sb.append(str2);
            sb.append(" AND ");
            sb.append(str);
            return sb.toString();
        }
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str2);
        sb.append(") AND ");
        sb.append(str);
        sb.append(")");
        sb.append(" GROUP BY (bucket_id");
        return sb.toString();
    }

    public static String o(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndexOrThrow("mime_type"));
    }

    public static String p(Cursor cursor) {
        return aa1.k(cursor.getLong(cursor.getColumnIndexOrThrow("_id")), cursor.getString(cursor.getColumnIndexOrThrow("mime_type")));
    }

    public static String q(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndexOrThrow("_data"));
    }

    public static String t(long j, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str);
        sb.append(" OR ");
        sb.append("media_type");
        sb.append("=? AND ");
        sb.append(str2);
        sb.append(") AND ");
        if (j == -1) {
            sb.append(str3);
            return sb.toString();
        }
        sb.append("bucket_id");
        sb.append("=? AND ");
        sb.append(str3);
        return sb.toString();
    }

    public static String u(long j, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str);
        sb.append(" AND ");
        sb.append(str2);
        sb.append(") AND ");
        if (j == -1) {
            sb.append(str3);
            return sb.toString();
        }
        sb.append("bucket_id");
        sb.append("=? AND ");
        sb.append(str3);
        return sb.toString();
    }

    public static String v(long j, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        if (j == -1) {
            sb.append(str);
            sb.append(") AND ");
            sb.append(str2);
            return sb.toString();
        }
        sb.append(str);
        sb.append(") AND ");
        sb.append("bucket_id");
        sb.append("=? AND ");
        sb.append(str2);
        return sb.toString();
    }

    public static String w(long j, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str);
        sb.append(" AND ");
        sb.append(str2);
        sb.append(") AND ");
        if (j == -1) {
            sb.append(str3);
            return sb.toString();
        }
        sb.append("bucket_id");
        sb.append("=? AND ");
        sb.append(str3);
        return sb.toString();
    }

    private String z(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str3);
        sb.append(" OR ");
        sb.append("media_type");
        sb.append("=? AND ");
        sb.append(str);
        sb.append(") AND ");
        sb.append(str2);
        if (F()) {
            return sb.toString();
        }
        sb.append(")");
        sb.append(" GROUP BY (bucket_id");
        return sb.toString();
    }

    public String E() {
        return TextUtils.isEmpty(a().b0) ? "date_modified DESC" : a().b0;
    }

    public final boolean F() {
        if (k02.f()) {
            return true;
        }
        return a().E0;
    }

    public LocalMedia G(Cursor cursor, boolean z) throws IllegalArgumentException {
        String str;
        int i;
        long j;
        String[] strArr = sm0.d;
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow(strArr[0]);
        int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow(strArr[1]);
        int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow(strArr[2]);
        int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow(strArr[3]);
        int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow(strArr[4]);
        int columnIndexOrThrow6 = cursor.getColumnIndexOrThrow(strArr[5]);
        int columnIndexOrThrow7 = cursor.getColumnIndexOrThrow(strArr[6]);
        int columnIndexOrThrow8 = cursor.getColumnIndexOrThrow(strArr[7]);
        int columnIndexOrThrow9 = cursor.getColumnIndexOrThrow(strArr[8]);
        int columnIndexOrThrow10 = cursor.getColumnIndexOrThrow(strArr[9]);
        int columnIndexOrThrow11 = cursor.getColumnIndexOrThrow(strArr[10]);
        int columnIndexOrThrow12 = cursor.getColumnIndexOrThrow(strArr[11]);
        long j2 = cursor.getLong(columnIndexOrThrow);
        String string = cursor.getString(columnIndexOrThrow3);
        String string2 = cursor.getString(columnIndexOrThrow2);
        String strK = k02.f() ? aa1.k(j2, string) : string2;
        if (TextUtils.isEmpty(string)) {
            string = ol1.r();
        }
        if (a().f0) {
            if (ol1.i(string)) {
                if (!TextUtils.isEmpty(string2) && !il1.o(string2)) {
                    return null;
                }
            } else if (!il1.m(string2)) {
                return null;
            }
        }
        if (string.endsWith("image/*")) {
            string = aa1.i(string2);
            str = strK;
            if (!a().E && ol1.g(string)) {
                return null;
            }
        } else {
            str = strK;
        }
        if (string.endsWith("image/*")) {
            return null;
        }
        if (!a().F && string.startsWith(ol1.s())) {
            return null;
        }
        if (!a().G && ol1.f(string)) {
            return null;
        }
        int i2 = cursor.getInt(columnIndexOrThrow4);
        int i3 = cursor.getInt(columnIndexOrThrow5);
        int i4 = cursor.getInt(columnIndexOrThrow12);
        if (i4 == 90 || i4 == 270) {
            i = cursor.getInt(columnIndexOrThrow5);
            i3 = cursor.getInt(columnIndexOrThrow4);
        } else {
            i = i2;
        }
        long j3 = cursor.getLong(columnIndexOrThrow6);
        long j4 = cursor.getLong(columnIndexOrThrow7);
        String string3 = cursor.getString(columnIndexOrThrow8);
        String string4 = cursor.getString(columnIndexOrThrow9);
        long j5 = cursor.getLong(columnIndexOrThrow10);
        long j6 = cursor.getLong(columnIndexOrThrow11);
        if (TextUtils.isEmpty(string4)) {
            string4 = ol1.c(string2);
        }
        if (a().D0 && j4 > 0 && j4 < RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            return null;
        }
        if (ol1.j(string) || ol1.e(string)) {
            if (a().r > 0) {
                j = j6;
                if (j3 < a().r) {
                    return null;
                }
            } else {
                j = j6;
            }
            if (a().q > 0 && j3 > a().q) {
                return null;
            }
            if (a().D0 && j3 <= 0) {
                return null;
            }
        } else {
            j = j6;
        }
        LocalMedia localMediaL = z ? LocalMedia.L() : LocalMedia.b();
        localMediaL.h0(j2);
        localMediaL.N(j5);
        localMediaL.o0(str);
        localMediaL.q0(string2);
        localMediaL.e0(string4);
        localMediaL.n0(string3);
        localMediaL.c0(j3);
        localMediaL.Q(a().a);
        localMediaL.j0(string);
        localMediaL.v0(i);
        localMediaL.g0(i3);
        localMediaL.s0(j4);
        localMediaL.b0(j);
        this.b.getClass();
        return localMediaL;
    }

    public final void H(List list) throws Throwable {
        for (int i = 0; i < list.size(); i++) {
            LocalMediaFolder localMediaFolder = (LocalMediaFolder) list.get(i);
            if (localMediaFolder != null) {
                String strN = n(localMediaFolder.b());
                if (!TextUtils.isEmpty(strN)) {
                    localMediaFolder.n(strN);
                }
            }
        }
    }

    @Override // defpackage.sm0
    public void f(long j, int i, int i2, hh1 hh1Var) {
        zl1.h(new a(j, i2, i, hh1Var));
    }

    @Override // defpackage.sm0
    public void loadAllAlbum(gh1 gh1Var) {
        zl1.h(new c(gh1Var));
    }

    @Override // defpackage.sm0
    public void loadOnlyInAppDirAllMedia(fh1 fh1Var) {
        zl1.h(new b(fh1Var));
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x009e: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:159), block:B:23:0x009e */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6 A[PHI: r2
      0x00c6: PHI (r2v4 android.database.Cursor) = (r2v3 android.database.Cursor), (r2v6 android.database.Cursor) binds: [B:42:0x00d3, B:37:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String n(long r17) throws java.lang.Throwable {
        /*
            r16 = this;
            r1 = 0
            boolean r0 = defpackage.k02.g()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            r2 = 2
            r3 = 3
            java.lang.String r4 = "_data"
            java.lang.String r5 = "mime_type"
            java.lang.String r6 = "_id"
            r7 = 0
            r8 = 1
            if (r0 == 0) goto L40
            java.lang.String r0 = r16.r(r17)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            java.lang.String[] r9 = r16.s(r17)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            java.lang.String r10 = r16.E()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            android.os.Bundle r0 = defpackage.aa1.a(r0, r9, r8, r7, r10)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            android.content.Context r9 = r16.b()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            android.content.ContentResolver r9 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            android.net.Uri r10 = defpackage.sm0.c     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            r3[r7] = r6     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            r3[r8] = r5     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            r3[r2] = r4     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            android.database.Cursor r0 = defpackage.e31.a(r9, r10, r3, r0, r1)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
        L37:
            r2 = r0
            goto L74
        L39:
            r0 = move-exception
            goto Ld7
        L3c:
            r0 = move-exception
            r2 = r1
            goto Lca
        L40:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            r0.<init>()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            java.lang.String r9 = r16.E()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            r0.append(r9)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            java.lang.String r9 = " limit 1 offset 0"
            r0.append(r9)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            java.lang.String r15 = r0.toString()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            android.content.Context r0 = r16.b()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            android.content.ContentResolver r10 = r0.getContentResolver()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            android.net.Uri r11 = defpackage.sm0.c     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            java.lang.String[] r12 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            r12[r7] = r6     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            r12[r8] = r5     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            r12[r2] = r4     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            java.lang.String r13 = r16.r(r17)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            java.lang.String[] r14 = r16.s(r17)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            android.database.Cursor r0 = r10.query(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            goto L37
        L74:
            if (r2 == 0) goto Lbe
            int r0 = r2.getCount()     // Catch: java.lang.Throwable -> L9d java.lang.Exception -> La0
            if (r0 <= 0) goto Lbe
            boolean r0 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L9d java.lang.Exception -> La0
            if (r0 == 0) goto Lb4
            int r0 = r2.getColumnIndexOrThrow(r6)     // Catch: java.lang.Throwable -> L9d java.lang.Exception -> La0
            long r6 = r2.getLong(r0)     // Catch: java.lang.Throwable -> L9d java.lang.Exception -> La0
            int r0 = r2.getColumnIndexOrThrow(r5)     // Catch: java.lang.Throwable -> L9d java.lang.Exception -> La0
            java.lang.String r0 = r2.getString(r0)     // Catch: java.lang.Throwable -> L9d java.lang.Exception -> La0
            boolean r3 = defpackage.k02.f()     // Catch: java.lang.Throwable -> L9d java.lang.Exception -> La0
            if (r3 == 0) goto La2
            java.lang.String r0 = defpackage.aa1.k(r6, r0)     // Catch: java.lang.Throwable -> L9d java.lang.Exception -> La0
            goto Laa
        L9d:
            r0 = move-exception
            r1 = r2
            goto Ld7
        La0:
            r0 = move-exception
            goto Lca
        La2:
            int r0 = r2.getColumnIndexOrThrow(r4)     // Catch: java.lang.Throwable -> L9d java.lang.Exception -> La0
            java.lang.String r0 = r2.getString(r0)     // Catch: java.lang.Throwable -> L9d java.lang.Exception -> La0
        Laa:
            boolean r1 = r2.isClosed()
            if (r1 != 0) goto Lb3
            r2.close()
        Lb3:
            return r0
        Lb4:
            boolean r0 = r2.isClosed()
            if (r0 != 0) goto Lbd
            r2.close()
        Lbd:
            return r1
        Lbe:
            if (r2 == 0) goto Ld6
            boolean r0 = r2.isClosed()
            if (r0 != 0) goto Ld6
        Lc6:
            r2.close()
            goto Ld6
        Lca:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L9d
            if (r2 == 0) goto Ld6
            boolean r0 = r2.isClosed()
            if (r0 != 0) goto Ld6
            goto Lc6
        Ld6:
            return r1
        Ld7:
            if (r1 == 0) goto Le2
            boolean r2 = r1.isClosed()
            if (r2 != 0) goto Le2
            r1.close()
        Le2:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f31.n(long):java.lang.String");
    }

    public final String r(long j) {
        String strC = c();
        String strD = d();
        String strE = e();
        int i = a().a;
        if (i == 0) {
            return t(j, strE, strC, strD);
        }
        if (i == 1) {
            return v(j, strE, strD);
        }
        if (i == 2) {
            return w(j, strE, strC, strD);
        }
        if (i != 3) {
            return null;
        }
        return u(j, strE, strC, strD);
    }

    public final String[] s(long j) {
        int i = a().a;
        if (i == 0) {
            return j == -1 ? new String[]{String.valueOf(1), String.valueOf(3)} : new String[]{String.valueOf(1), String.valueOf(3), lk2.g(Long.valueOf(j))};
        }
        if (i == 1) {
            return C(1, j);
        }
        if (i == 2) {
            return C(3, j);
        }
        if (i != 3) {
            return null;
        }
        return C(2, j);
    }

    public String x() {
        String strC = c();
        String strD = d();
        String strE = e();
        int i = a().a;
        if (i == 0) {
            return z(strC, strD, strE);
        }
        if (i == 1) {
            return B(strD, strE);
        }
        if (i == 2) {
            return D(strC, strE);
        }
        if (i != 3) {
            return null;
        }
        return A(strC, strE);
    }

    public String[] y() {
        int i = a().a;
        if (i == 0) {
            return new String[]{String.valueOf(1), String.valueOf(3)};
        }
        if (i == 1) {
            return new String[]{String.valueOf(1)};
        }
        if (i == 2) {
            return new String[]{String.valueOf(3)};
        }
        if (i != 3) {
            return null;
        }
        return new String[]{String.valueOf(2)};
    }
}

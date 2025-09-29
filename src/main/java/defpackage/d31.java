package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.luck.picture.lib.R$string;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import defpackage.zl1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.internal.ws.RealWebSocket;

/* loaded from: classes2.dex */
public final class d31 extends sm0 {

    public class a extends zl1.e {
        public final /* synthetic */ gh1 f;

        public a(gh1 gh1Var) {
            this.f = gh1Var;
        }

        @Override // zl1.f
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public List d() {
            String string;
            Context contextB;
            int i;
            ArrayList arrayList = new ArrayList();
            Cursor cursorQuery = d31.this.b().getContentResolver().query(sm0.c, sm0.d, d31.this.i(), d31.this.j(), d31.this.o());
            try {
                if (cursorQuery != null) {
                    try {
                        LocalMediaFolder localMediaFolder = new LocalMediaFolder();
                        ArrayList arrayList2 = new ArrayList();
                        if (cursorQuery.getCount() > 0) {
                            cursorQuery.moveToFirst();
                            do {
                                LocalMedia localMediaP = d31.this.p(cursorQuery, false);
                                if (localMediaP != null) {
                                    LocalMediaFolder localMediaFolderH = d31.this.h(localMediaP.v(), localMediaP.r(), localMediaP.u(), arrayList);
                                    localMediaFolderH.k(localMediaP.f());
                                    localMediaFolderH.d().add(localMediaP);
                                    localMediaFolderH.q(localMediaFolderH.h() + 1);
                                    localMediaFolderH.k(localMediaP.f());
                                    arrayList2.add(localMediaP);
                                    localMediaFolder.q(localMediaFolder.h() + 1);
                                }
                            } while (cursorQuery.moveToNext());
                            LocalMediaFolder localMediaFolderB = rz1.b(d31.this.b(), d31.this.a().Y);
                            if (localMediaFolderB != null) {
                                arrayList.add(localMediaFolderB);
                                localMediaFolder.q(localMediaFolder.h() + localMediaFolderB.h());
                                localMediaFolder.m(localMediaFolderB.d());
                                arrayList2.addAll(0, localMediaFolderB.d());
                                if (60 > localMediaFolderB.h()) {
                                    if (arrayList2.size() > 60) {
                                        q52.f(arrayList2.subList(0, 60));
                                    } else {
                                        q52.f(arrayList2);
                                    }
                                }
                            }
                            if (arrayList2.size() > 0) {
                                q52.e(arrayList);
                                arrayList.add(0, localMediaFolder);
                                localMediaFolder.n(((LocalMedia) arrayList2.get(0)).v());
                                localMediaFolder.o(((LocalMedia) arrayList2.get(0)).r());
                                if (TextUtils.isEmpty(d31.this.a().c0)) {
                                    if (d31.this.a().a == f12.b()) {
                                        contextB = d31.this.b();
                                        i = R$string.ps_all_audio;
                                    } else {
                                        contextB = d31.this.b();
                                        i = R$string.ps_camera_roll;
                                    }
                                    string = contextB.getString(i);
                                } else {
                                    string = d31.this.a().c0;
                                }
                                localMediaFolder.p(string);
                                localMediaFolder.k(-1L);
                                localMediaFolder.m(arrayList2);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (!cursorQuery.isClosed()) {
                        }
                    }
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                } else if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return arrayList;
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
            gh1 gh1Var = this.f;
            if (gh1Var != null) {
                gh1Var.a(list);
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
            return rz1.b(d31.this.b(), d31.this.a().Y);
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

    public d31(Context context, h12 h12Var) {
        super(context, h12Var);
    }

    public static String k(String str, String str2, String str3) {
        return "(media_type=?" + str3 + " OR media_type=? AND " + str + ") AND " + str2;
    }

    public static String l(String str, String str2) {
        return "media_type=?" + str2 + " AND " + str;
    }

    public static String m(String str, String str2) {
        return "media_type=?" + str2 + " AND " + str;
    }

    public static String n(String str, String str2) {
        return "media_type=?" + str2 + " AND " + str;
    }

    @Override // defpackage.sm0
    public void f(long j, int i, int i2, hh1 hh1Var) {
    }

    public final LocalMediaFolder h(String str, String str2, String str3, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LocalMediaFolder localMediaFolder = (LocalMediaFolder) it.next();
            String strG = localMediaFolder.g();
            if (!TextUtils.isEmpty(strG) && TextUtils.equals(strG, str3)) {
                return localMediaFolder;
            }
        }
        LocalMediaFolder localMediaFolder2 = new LocalMediaFolder();
        localMediaFolder2.p(str3);
        localMediaFolder2.n(str);
        localMediaFolder2.o(str2);
        list.add(localMediaFolder2);
        return localMediaFolder2;
    }

    public String i() {
        String strC = c();
        String strD = d();
        String strE = e();
        int i = a().a;
        if (i == 0) {
            return k(strC, strD, strE);
        }
        if (i == 1) {
            return m(strD, strE);
        }
        if (i == 2) {
            return n(strC, strE);
        }
        if (i != 3) {
            return null;
        }
        return l(strC, strE);
    }

    public String[] j() {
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

    @Override // defpackage.sm0
    public void loadAllAlbum(gh1 gh1Var) {
        zl1.h(new a(gh1Var));
    }

    @Override // defpackage.sm0
    public void loadOnlyInAppDirAllMedia(fh1 fh1Var) {
        zl1.h(new b(fh1Var));
    }

    public String o() {
        return TextUtils.isEmpty(a().b0) ? "date_modified DESC" : a().b0;
    }

    public LocalMedia p(Cursor cursor, boolean z) throws IllegalArgumentException {
        long j;
        long j2;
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
        long j3 = cursor.getLong(columnIndexOrThrow);
        long j4 = cursor.getLong(columnIndexOrThrow11);
        String string = cursor.getString(columnIndexOrThrow3);
        String string2 = cursor.getString(columnIndexOrThrow2);
        String strK = k02.f() ? aa1.k(j3, string) : string2;
        if (TextUtils.isEmpty(string)) {
            string = ol1.r();
        }
        if (string.endsWith("image/*")) {
            string = aa1.i(string2);
            j = j4;
            if (!a().E && ol1.g(string)) {
                return null;
            }
        } else {
            j = j4;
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
        int i = cursor.getInt(columnIndexOrThrow4);
        int i2 = cursor.getInt(columnIndexOrThrow5);
        int i3 = cursor.getInt(columnIndexOrThrow12);
        if (i3 == 90 || i3 == 270) {
            i = cursor.getInt(columnIndexOrThrow5);
            i2 = cursor.getInt(columnIndexOrThrow4);
        }
        long j5 = cursor.getLong(columnIndexOrThrow6);
        long j6 = cursor.getLong(columnIndexOrThrow7);
        String string3 = cursor.getString(columnIndexOrThrow8);
        String string4 = cursor.getString(columnIndexOrThrow9);
        int i4 = i;
        long j7 = cursor.getLong(columnIndexOrThrow10);
        if (TextUtils.isEmpty(string4)) {
            string4 = ol1.c(string2);
        }
        if (a().D0 && j6 > 0 && j6 < RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            return null;
        }
        if (ol1.j(string) || ol1.e(string)) {
            if (a().r > 0) {
                j2 = j6;
                if (j5 < a().r) {
                    return null;
                }
            } else {
                j2 = j6;
            }
            if (a().q > 0 && j5 > a().q) {
                return null;
            }
            if (a().D0 && j5 <= 0) {
                return null;
            }
        } else {
            j2 = j6;
        }
        LocalMedia localMediaB = LocalMedia.b();
        localMediaB.h0(j3);
        localMediaB.N(j7);
        localMediaB.o0(strK);
        localMediaB.q0(string2);
        localMediaB.e0(string4);
        localMediaB.n0(string3);
        localMediaB.c0(j5);
        localMediaB.Q(a().a);
        localMediaB.j0(string);
        localMediaB.v0(i4);
        localMediaB.g0(i2);
        localMediaB.s0(j2);
        localMediaB.b0(j);
        this.b.getClass();
        return localMediaB;
    }
}

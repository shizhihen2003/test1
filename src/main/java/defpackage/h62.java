package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.SparseArray;
import cn.leancloud.ops.BaseOperation;
import com.hyphenate.chat.MessageEncoder;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import defpackage.zc0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class h62 implements zc0 {
    public final SQLiteDatabase a = new i62(dd0.a()).getWritableDatabase();

    public class a implements zc0.a {
        public final SparseArray a;
        public b b;
        public final SparseArray c;
        public final SparseArray d;

        public a(h62 h62Var) {
            this(null, null);
        }

        @Override // zc0.a
        public void a(FileDownloadModel fileDownloadModel) {
        }

        @Override // zc0.a
        public void b(FileDownloadModel fileDownloadModel) {
            SparseArray sparseArray = this.c;
            if (sparseArray != null) {
                sparseArray.put(fileDownloadModel.f(), fileDownloadModel);
            }
        }

        @Override // zc0.a
        public void c(int i, FileDownloadModel fileDownloadModel) {
            this.a.put(i, fileDownloadModel);
        }

        @Override // zc0.a
        public void f() throws SQLException {
            b bVar = this.b;
            if (bVar != null) {
                bVar.b();
            }
            int size = this.a.size();
            if (size < 0) {
                return;
            }
            h62.this.a.beginTransaction();
            for (int i = 0; i < size; i++) {
                try {
                    int iKeyAt = this.a.keyAt(i);
                    FileDownloadModel fileDownloadModel = (FileDownloadModel) this.a.get(iKeyAt);
                    h62.this.a.delete("filedownloader", "_id = ?", new String[]{String.valueOf(iKeyAt)});
                    h62.this.a.insert("filedownloader", null, fileDownloadModel.C());
                    if (fileDownloadModel.b() > 1) {
                        List<sv> listN = h62.this.n(iKeyAt);
                        if (listN.size() > 0) {
                            h62.this.a.delete("filedownloaderConnection", "id = ?", new String[]{String.valueOf(iKeyAt)});
                            for (sv svVar : listN) {
                                svVar.i(fileDownloadModel.f());
                                h62.this.a.insert("filedownloaderConnection", null, svVar.l());
                            }
                        }
                    }
                } catch (Throwable th) {
                    h62.this.a.endTransaction();
                    throw th;
                }
            }
            SparseArray sparseArray = this.c;
            if (sparseArray != null && this.d != null) {
                int size2 = sparseArray.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    int iF = ((FileDownloadModel) this.c.valueAt(i2)).f();
                    List listN2 = h62.this.n(iF);
                    if (listN2 != null && listN2.size() > 0) {
                        this.d.put(iF, listN2);
                    }
                }
            }
            h62.this.a.setTransactionSuccessful();
            h62.this.a.endTransaction();
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            b bVar = h62.this.new b();
            this.b = bVar;
            return bVar;
        }

        public a(SparseArray sparseArray, SparseArray sparseArray2) {
            this.a = new SparseArray();
            this.c = sparseArray;
            this.d = sparseArray2;
        }
    }

    public class b implements Iterator {
        public final Cursor a;
        public final List b = new ArrayList();
        public int c;

        public b() {
            this.a = h62.this.a.rawQuery("SELECT * FROM filedownloader", null);
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FileDownloadModel next() {
            FileDownloadModel fileDownloadModelT = h62.t(this.a);
            this.c = fileDownloadModelT.f();
            return fileDownloadModelT;
        }

        public void b() throws SQLException {
            this.a.close();
            if (this.b.isEmpty()) {
                return;
            }
            String strJoin = TextUtils.join(", ", this.b);
            if (fd0.a) {
                fd0.a(this, "delete %s", strJoin);
            }
            h62.this.a.execSQL(td0.n("DELETE FROM %s WHERE %s IN (%s);", "filedownloader", "_id", strJoin));
            h62.this.a.execSQL(td0.n("DELETE FROM %s WHERE %s IN (%s);", "filedownloaderConnection", "id", strJoin));
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.moveToNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.b.add(Integer.valueOf(this.c));
        }
    }

    public static FileDownloadModel t(Cursor cursor) {
        FileDownloadModel fileDownloadModel = new FileDownloadModel();
        fileDownloadModel.w(cursor.getInt(cursor.getColumnIndex("_id")));
        fileDownloadModel.B(cursor.getString(cursor.getColumnIndex(MessageEncoder.ATTR_URL)));
        fileDownloadModel.x(cursor.getString(cursor.getColumnIndex(BaseOperation.KEY_PATH)), cursor.getShort(cursor.getColumnIndex("pathAsDirectory")) == 1);
        fileDownloadModel.z((byte) cursor.getShort(cursor.getColumnIndex("status")));
        fileDownloadModel.y(cursor.getLong(cursor.getColumnIndex("sofar")));
        fileDownloadModel.A(cursor.getLong(cursor.getColumnIndex("total")));
        fileDownloadModel.u(cursor.getString(cursor.getColumnIndex("errMsg")));
        fileDownloadModel.t(cursor.getString(cursor.getColumnIndex("etag")));
        fileDownloadModel.v(cursor.getString(cursor.getColumnIndex(MessageEncoder.ATTR_FILENAME)));
        fileDownloadModel.s(cursor.getInt(cursor.getColumnIndex("connectionCount")));
        return fileDownloadModel;
    }

    @Override // defpackage.zc0
    public void a(int i) {
    }

    @Override // defpackage.zc0
    public zc0.a b() {
        return new a(this);
    }

    @Override // defpackage.zc0
    public void c(int i, Throwable th) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("errMsg", th.toString());
        contentValues.put("status", (Byte) (byte) 5);
        w(i, contentValues);
    }

    @Override // defpackage.zc0
    public void clear() {
        this.a.delete("filedownloader", null, null);
        this.a.delete("filedownloaderConnection", null, null);
    }

    @Override // defpackage.zc0
    public void d(int i, long j) {
        remove(i);
    }

    @Override // defpackage.zc0
    public void e(sv svVar) {
        this.a.insert("filedownloaderConnection", null, svVar.l());
    }

    @Override // defpackage.zc0
    public void f(int i, String str, long j, long j2, int i2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("sofar", Long.valueOf(j));
        contentValues.put("total", Long.valueOf(j2));
        contentValues.put("etag", str);
        contentValues.put("connectionCount", Integer.valueOf(i2));
        w(i, contentValues);
    }

    @Override // defpackage.zc0
    public void g(int i, int i2, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("currentOffset", Long.valueOf(j));
        this.a.update("filedownloaderConnection", contentValues, "id = ? AND connectionIndex = ?", new String[]{Integer.toString(i), Integer.toString(i2)});
    }

    @Override // defpackage.zc0
    public void h(int i) throws SQLException {
        this.a.execSQL("DELETE FROM filedownloaderConnection WHERE id = " + i);
    }

    @Override // defpackage.zc0
    public void i(int i) {
    }

    @Override // defpackage.zc0
    public void j(FileDownloadModel fileDownloadModel) {
        if (fileDownloadModel == null) {
            fd0.i(this, "update but model == null!", new Object[0]);
        } else if (o(fileDownloadModel.f()) == null) {
            u(fileDownloadModel);
        } else {
            this.a.update("filedownloader", fileDownloadModel.C(), "_id = ? ", new String[]{String.valueOf(fileDownloadModel.f())});
        }
    }

    @Override // defpackage.zc0
    public void k(int i, Throwable th, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("errMsg", th.toString());
        contentValues.put("status", (Byte) (byte) -1);
        contentValues.put("sofar", Long.valueOf(j));
        w(i, contentValues);
    }

    @Override // defpackage.zc0
    public void l(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Byte) (byte) 3);
        contentValues.put("sofar", Long.valueOf(j));
        w(i, contentValues);
    }

    @Override // defpackage.zc0
    public void m(int i, long j, String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Byte) (byte) 2);
        contentValues.put("total", Long.valueOf(j));
        contentValues.put("etag", str);
        contentValues.put(MessageEncoder.ATTR_FILENAME, str2);
        w(i, contentValues);
    }

    @Override // defpackage.zc0
    public List n(int i) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = this.a.rawQuery(td0.n("SELECT * FROM %s WHERE %s = ?", "filedownloaderConnection", "id"), new String[]{Integer.toString(i)});
            while (cursorRawQuery.moveToNext()) {
                sv svVar = new sv();
                svVar.i(i);
                svVar.j(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("connectionIndex")));
                svVar.k(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("startOffset")));
                svVar.g(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("currentOffset")));
                svVar.h(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("endOffset")));
                arrayList.add(svVar);
            }
            cursorRawQuery.close();
            return arrayList;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    @Override // defpackage.zc0
    public FileDownloadModel o(int i) throws Throwable {
        Throwable th;
        Cursor cursorRawQuery;
        try {
            cursorRawQuery = this.a.rawQuery(td0.n("SELECT * FROM %s WHERE %s = ?", "filedownloader", "_id"), new String[]{Integer.toString(i)});
        } catch (Throwable th2) {
            th = th2;
            cursorRawQuery = null;
        }
        try {
            if (!cursorRawQuery.moveToNext()) {
                cursorRawQuery.close();
                return null;
            }
            FileDownloadModel fileDownloadModelT = t(cursorRawQuery);
            cursorRawQuery.close();
            return fileDownloadModelT;
        } catch (Throwable th3) {
            th = th3;
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    @Override // defpackage.zc0
    public void p(int i, int i2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("connectionCount", Integer.valueOf(i2));
        this.a.update("filedownloader", contentValues, "_id = ? ", new String[]{Integer.toString(i)});
    }

    @Override // defpackage.zc0
    public void q(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Byte) (byte) -2);
        contentValues.put("sofar", Long.valueOf(j));
        w(i, contentValues);
    }

    @Override // defpackage.zc0
    public boolean remove(int i) {
        return this.a.delete("filedownloader", "_id = ?", new String[]{String.valueOf(i)}) != 0;
    }

    public void u(FileDownloadModel fileDownloadModel) {
        this.a.insert("filedownloader", null, fileDownloadModel.C());
    }

    public zc0.a v(SparseArray sparseArray, SparseArray sparseArray2) {
        return new a(sparseArray, sparseArray2);
    }

    public final void w(int i, ContentValues contentValues) {
        this.a.update("filedownloader", contentValues, "_id = ? ", new String[]{String.valueOf(i)});
    }
}

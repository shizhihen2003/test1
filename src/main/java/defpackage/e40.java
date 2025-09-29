package defpackage;

/* loaded from: classes.dex */
public abstract class e40 {
    public static final e40 a = new a();
    public static final e40 b = new b();
    public static final e40 c = new c();
    public static final e40 d = new d();
    public static final e40 e = new e();

    public class a extends e40 {
        @Override // defpackage.e40
        public boolean a() {
            return true;
        }

        @Override // defpackage.e40
        public boolean b() {
            return true;
        }

        @Override // defpackage.e40
        public boolean c(mz mzVar) {
            return mzVar == mz.REMOTE;
        }

        @Override // defpackage.e40
        public boolean d(boolean z, mz mzVar, x80 x80Var) {
            return (mzVar == mz.RESOURCE_DISK_CACHE || mzVar == mz.MEMORY_CACHE) ? false : true;
        }
    }

    public class b extends e40 {
        @Override // defpackage.e40
        public boolean a() {
            return false;
        }

        @Override // defpackage.e40
        public boolean b() {
            return false;
        }

        @Override // defpackage.e40
        public boolean c(mz mzVar) {
            return false;
        }

        @Override // defpackage.e40
        public boolean d(boolean z, mz mzVar, x80 x80Var) {
            return false;
        }
    }

    public class c extends e40 {
        @Override // defpackage.e40
        public boolean a() {
            return true;
        }

        @Override // defpackage.e40
        public boolean b() {
            return false;
        }

        @Override // defpackage.e40
        public boolean c(mz mzVar) {
            return (mzVar == mz.DATA_DISK_CACHE || mzVar == mz.MEMORY_CACHE) ? false : true;
        }

        @Override // defpackage.e40
        public boolean d(boolean z, mz mzVar, x80 x80Var) {
            return false;
        }
    }

    public class d extends e40 {
        @Override // defpackage.e40
        public boolean a() {
            return false;
        }

        @Override // defpackage.e40
        public boolean b() {
            return true;
        }

        @Override // defpackage.e40
        public boolean c(mz mzVar) {
            return false;
        }

        @Override // defpackage.e40
        public boolean d(boolean z, mz mzVar, x80 x80Var) {
            return (mzVar == mz.RESOURCE_DISK_CACHE || mzVar == mz.MEMORY_CACHE) ? false : true;
        }
    }

    public class e extends e40 {
        @Override // defpackage.e40
        public boolean a() {
            return true;
        }

        @Override // defpackage.e40
        public boolean b() {
            return true;
        }

        @Override // defpackage.e40
        public boolean c(mz mzVar) {
            return mzVar == mz.REMOTE;
        }

        @Override // defpackage.e40
        public boolean d(boolean z, mz mzVar, x80 x80Var) {
            return ((z && mzVar == mz.DATA_DISK_CACHE) || mzVar == mz.LOCAL) && x80Var == x80.TRANSFORMED;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(mz mzVar);

    public abstract boolean d(boolean z, mz mzVar, x80 x80Var);
}

package defpackage;

import defpackage.i22;
import java.util.List;

/* loaded from: classes.dex */
public final class ib extends i22.e {
    public final r10 a;
    public final List b;
    public final String c;
    public final int d;

    public static final class b extends i22.e.a {
        public r10 a;
        public List b;
        public String c;
        public Integer d;

        @Override // i22.e.a
        public i22.e a() {
            String str = "";
            if (this.a == null) {
                str = " surface";
            }
            if (this.b == null) {
                str = str + " sharedSurfaces";
            }
            if (this.d == null) {
                str = str + " surfaceGroupId";
            }
            if (str.isEmpty()) {
                return new ib(this.a, this.b, this.c, this.d.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // i22.e.a
        public i22.e.a b(String str) {
            this.c = str;
            return this;
        }

        @Override // i22.e.a
        public i22.e.a c(List list) {
            if (list == null) {
                throw new NullPointerException("Null sharedSurfaces");
            }
            this.b = list;
            return this;
        }

        @Override // i22.e.a
        public i22.e.a d(int i) {
            this.d = Integer.valueOf(i);
            return this;
        }

        public i22.e.a e(r10 r10Var) {
            if (r10Var == null) {
                throw new NullPointerException("Null surface");
            }
            this.a = r10Var;
            return this;
        }
    }

    @Override // i22.e
    public String b() {
        return this.c;
    }

    @Override // i22.e
    public List c() {
        return this.b;
    }

    @Override // i22.e
    public r10 d() {
        return this.a;
    }

    @Override // i22.e
    public int e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i22.e)) {
            return false;
        }
        i22.e eVar = (i22.e) obj;
        return this.a.equals(eVar.d()) && this.b.equals(eVar.c()) && ((str = this.c) != null ? str.equals(eVar.b()) : eVar.b() == null) && this.d == eVar.e();
    }

    public int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        return ((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.d;
    }

    public String toString() {
        return "OutputConfig{surface=" + this.a + ", sharedSurfaces=" + this.b + ", physicalCameraId=" + this.c + ", surfaceGroupId=" + this.d + "}";
    }

    public ib(r10 r10Var, List list, String str, int i) {
        this.a = r10Var;
        this.b = list;
        this.c = str;
        this.d = i;
    }
}

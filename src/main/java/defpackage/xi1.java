package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;

/* loaded from: classes.dex */
public class xi1 extends bj1 {

    public static final class a {
        public final OutputConfiguration a;
        public String b;
        public boolean c;

        public a(OutputConfiguration outputConfiguration) {
            this.a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.a, aVar.a) && this.c == aVar.c && Objects.equals(this.b, aVar.b);
        }

        public int hashCode() {
            int iHashCode = this.a.hashCode() ^ 31;
            int i = (this.c ? 1 : 0) ^ ((iHashCode << 5) - iHashCode);
            int i2 = (i << 5) - i;
            String str = this.b;
            return (str == null ? 0 : str.hashCode()) ^ i2;
        }
    }

    public xi1(int i, Surface surface) {
        this(new a(new OutputConfiguration(i, surface)));
    }

    public static xi1 i(OutputConfiguration outputConfiguration) {
        return new xi1(new a(outputConfiguration));
    }

    @Override // defpackage.bj1, wi1.a
    public Surface a() {
        return ((OutputConfiguration) g()).getSurface();
    }

    @Override // wi1.a
    public String d() {
        return ((a) this.a).b;
    }

    @Override // wi1.a
    public void e() {
        ((a) this.a).c = true;
    }

    @Override // wi1.a
    public void f(String str) {
        ((a) this.a).b = str;
    }

    @Override // wi1.a
    public Object g() {
        rn1.a(this.a instanceof a);
        return ((a) this.a).a;
    }

    @Override // defpackage.bj1
    public boolean h() {
        return ((a) this.a).c;
    }

    public xi1(Object obj) {
        super(obj);
    }
}

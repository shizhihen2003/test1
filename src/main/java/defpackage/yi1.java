package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;

/* loaded from: classes.dex */
public class yi1 extends xi1 {

    public static final class a {
        public final OutputConfiguration a;
        public String b;

        public a(OutputConfiguration outputConfiguration) {
            this.a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.a, aVar.a) && Objects.equals(this.b, aVar.b);
        }

        public int hashCode() {
            int iHashCode = this.a.hashCode() ^ 31;
            int i = (iHashCode << 5) - iHashCode;
            String str = this.b;
            return (str == null ? 0 : str.hashCode()) ^ i;
        }
    }

    public yi1(int i, Surface surface) {
        this(new a(new OutputConfiguration(i, surface)));
    }

    public static yi1 j(OutputConfiguration outputConfiguration) {
        return new yi1(new a(outputConfiguration));
    }

    @Override // defpackage.bj1, wi1.a
    public void c(Surface surface) {
        ((OutputConfiguration) g()).addSurface(surface);
    }

    @Override // defpackage.xi1, wi1.a
    public String d() {
        return ((a) this.a).b;
    }

    @Override // defpackage.xi1, wi1.a
    public void e() {
        ((OutputConfiguration) g()).enableSurfaceSharing();
    }

    @Override // defpackage.xi1, wi1.a
    public void f(String str) {
        ((a) this.a).b = str;
    }

    @Override // defpackage.xi1, wi1.a
    public Object g() {
        rn1.a(this.a instanceof a);
        return ((a) this.a).a;
    }

    @Override // defpackage.xi1, defpackage.bj1
    public final boolean h() {
        throw new AssertionError("isSurfaceSharingEnabled() should not be called on API >= 26");
    }

    public yi1(Object obj) {
        super(obj);
    }
}

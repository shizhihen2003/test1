package androidx.camera.core;

/* loaded from: classes.dex */
public interface p {

    public static abstract class a {
        public static a c(int i, p pVar) {
            return new androidx.camera.core.b(i, pVar);
        }

        public abstract int a();

        public abstract p b();
    }

    public enum b {
        USE_SURFACE_TEXTURE_TRANSFORM,
        APPLY_CROP_ROTATE_AND_MIRRORING
    }

    int c();
}

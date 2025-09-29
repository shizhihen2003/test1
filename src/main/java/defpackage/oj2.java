package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public interface oj2 {
    public static final oj2 a = new a();

    public class a implements oj2 {
        @Override // defpackage.oj2
        public ov a(b bVar, int i) {
            return null;
        }
    }

    public enum b {
        IMAGE_CAPTURE,
        PREVIEW,
        IMAGE_ANALYSIS,
        VIDEO_CAPTURE
    }

    public interface c {
        oj2 a(Context context);
    }

    ov a(b bVar, int i);
}

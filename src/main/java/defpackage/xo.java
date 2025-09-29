package defpackage;

import defpackage.bq;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class xo {

    public static final class a implements wo {
        public final List a;

        public a(List list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Cannot set an empty CaptureStage list.");
            }
            this.a = Collections.unmodifiableList(new ArrayList(list));
        }

        @Override // defpackage.wo
        public List a() {
            return this.a;
        }
    }

    public static wo a(List list) {
        return new a(list);
    }

    public static wo b(bq... bqVarArr) {
        return new a(Arrays.asList(bqVarArr));
    }

    public static wo c() {
        return b(new bq.a());
    }
}

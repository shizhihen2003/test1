package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;

/* loaded from: classes.dex */
public abstract class o23 {
    public static final ThreadLocal a = new a();
    public static final ThreadLocal b = new b();
    public static final ThreadLocal c = new ThreadLocal();

    public static class a extends ThreadLocal {
        public static CharsetDecoder a() {
            return Charset.forName("UTF-8").newDecoder();
        }

        @Override // java.lang.ThreadLocal
        public final /* synthetic */ Object initialValue() {
            return a();
        }
    }

    public static class b extends ThreadLocal {
        public static Charset a() {
            return Charset.forName("UTF-8");
        }

        @Override // java.lang.ThreadLocal
        public final /* synthetic */ Object initialValue() {
            return a();
        }
    }
}

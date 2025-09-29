package okhttp3;

import com.cofbro.hymvvmutils.base.UtilsKt;
import defpackage.rt0;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import okio.ByteString;

/* loaded from: classes2.dex */
public final class Credentials {
    public static final Credentials INSTANCE = new Credentials();

    private Credentials() {
    }

    public static final String basic(String str, String str2) {
        rt0.f(str, "username");
        rt0.f(str2, UtilsKt.SP_PASSWORD);
        return basic$default(str, str2, null, 4, null);
    }

    public static /* synthetic */ String basic$default(String str, String str2, Charset charset, int i, Object obj) {
        if ((i & 4) != 0) {
            charset = StandardCharsets.ISO_8859_1;
            rt0.e(charset, "ISO_8859_1");
        }
        return basic(str, str2, charset);
    }

    public static final String basic(String str, String str2, Charset charset) {
        rt0.f(str, "username");
        rt0.f(str2, UtilsKt.SP_PASSWORD);
        rt0.f(charset, "charset");
        return rt0.m("Basic ", ByteString.Companion.encodeString(str + ':' + str2, charset).base64());
    }
}

package defpackage;

import android.content.Context;
import android.text.Spanned;
import android.widget.TextView;

/* loaded from: classes2.dex */
public abstract class u81 {

    public interface a {
        a a(y81 y81Var);

        u81 build();
    }

    public interface b {
    }

    public static a a(Context context) {
        return new v81(context).a(ux.r());
    }

    public static u81 b(Context context) {
        return a(context).a(ux.r()).build();
    }

    public abstract oe1 c(String str);

    public abstract Spanned d(oe1 oe1Var);

    public abstract void e(TextView textView, Spanned spanned);
}

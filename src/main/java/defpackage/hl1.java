package defpackage;

import android.content.Context;
import android.content.ContextWrapper;

/* loaded from: classes2.dex */
public class hl1 extends ContextWrapper {
    public hl1(Context context) {
        super(context);
    }

    public static ContextWrapper a(Context context, int i, int i2) {
        if (i != -2) {
            ll1.d(context, i, i2);
        }
        return new hl1(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        return "audio".equals(str) ? getApplicationContext().getSystemService(str) : super.getSystemService(str);
    }
}

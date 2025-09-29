package defpackage;

import android.text.Editable;

/* loaded from: classes.dex */
public final class a80 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile Editable.Factory b;
    public static Class c;

    public a80() {
        try {
            c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, a80.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (b == null) {
            synchronized (a) {
                try {
                    if (b == null) {
                        b = new a80();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? u52.c(cls, charSequence) : super.newEditable(charSequence);
    }
}

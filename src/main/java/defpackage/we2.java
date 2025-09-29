package defpackage;

import java.lang.reflect.Modifier;

/* loaded from: classes2.dex */
public class we2 implements xn0 {
    @Override // defpackage.xn0
    public boolean a(CharSequence charSequence) {
        e(charSequence);
        return false;
    }

    public boolean b(Class cls) {
        return we2.class.equals(cls) || af2.class.equals(cls) || cls.isInterface() || Modifier.isAbstract(cls.getModifiers());
    }

    public boolean c() {
        return af2.d();
    }

    public void d(String str) {
    }

    public void e(CharSequence charSequence) {
        if (c()) {
            for (StackTraceElement stackTraceElement : new Throwable().getStackTrace()) {
                int lineNumber = stackTraceElement.getLineNumber();
                if (lineNumber > 0) {
                    try {
                        if (!b(Class.forName(stackTraceElement.getClassName()))) {
                            d("(" + stackTraceElement.getFileName() + ":" + lineNumber + ") " + charSequence.toString());
                            return;
                        }
                        continue;
                    } catch (ClassNotFoundException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }
}

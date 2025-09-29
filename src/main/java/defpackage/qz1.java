package defpackage;

import android.app.Application;
import android.os.Handler;
import android.widget.Toast;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes2.dex */
public class qz1 extends of1 {
    public boolean c;

    public qz1(Application application) {
        super(application);
    }

    public final void c() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (this.c) {
            return;
        }
        this.c = true;
        try {
            Field declaredField = Toast.class.getDeclaredField("mTN");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Field declaredField2 = declaredField.getType().getDeclaredField("mHandler");
            declaredField2.setAccessible(true);
            Handler handler = (Handler) declaredField2.get(obj);
            if (handler instanceof oz1) {
                return;
            }
            declaredField2.set(obj, new oz1(handler));
        } catch (IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.of1, android.widget.Toast, defpackage.wn0
    public void show() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        c();
        super.show();
    }
}

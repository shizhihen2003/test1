package androidx.core.content;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import defpackage.bo0;
import defpackage.co0;
import defpackage.zi2;

/* loaded from: classes.dex */
public abstract class UnusedAppRestrictionsBackportService extends Service {
    public co0.a a = new a();

    public class a extends co0.a {
        public a() {
        }

        @Override // defpackage.co0
        public void f(bo0 bo0Var) {
            if (bo0Var == null) {
                return;
            }
            UnusedAppRestrictionsBackportService.this.a(new zi2(bo0Var));
        }
    }

    public abstract void a(zi2 zi2Var);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.a;
    }
}

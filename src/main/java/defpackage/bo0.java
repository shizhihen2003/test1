package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes.dex */
public interface bo0 extends IInterface {

    public static abstract class a extends Binder implements bo0 {

        /* renamed from: bo0$a$a, reason: collision with other inner class name */
        public static class C0038a implements bo0 {
            public IBinder a;

            public C0038a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }
        }

        public static bo0 a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof bo0)) ? new C0038a(iBinder) : (bo0) iInterfaceQueryLocalInterface;
        }
    }
}

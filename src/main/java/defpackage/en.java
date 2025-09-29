package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import defpackage.bn;
import defpackage.dm;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class en implements bn.b {
    public final CameraManager a;
    public final Object b;

    public static final class a {
        public final Map a = new HashMap();
        public final Handler b;

        public a(Handler handler) {
            this.b = handler;
        }
    }

    public en(Context context, Object obj) {
        this.a = (CameraManager) context.getSystemService("camera");
        this.b = obj;
    }

    public static en g(Context context, Handler handler) {
        return new en(context, new a(handler));
    }

    @Override // bn.b
    public void a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        bn.a aVar;
        if (executor == null) {
            throw new IllegalArgumentException("executor was null");
        }
        a aVar2 = (a) this.b;
        if (availabilityCallback != null) {
            synchronized (aVar2.a) {
                try {
                    aVar = (bn.a) aVar2.a.get(availabilityCallback);
                    if (aVar == null) {
                        aVar = new bn.a(executor, availabilityCallback);
                        aVar2.a.put(availabilityCallback, aVar);
                    }
                } finally {
                }
            }
        } else {
            aVar = null;
        }
        this.a.registerAvailabilityCallback(aVar, aVar2.b);
    }

    @Override // bn.b
    public void b(CameraManager.AvailabilityCallback availabilityCallback) {
        bn.a aVar;
        if (availabilityCallback != null) {
            a aVar2 = (a) this.b;
            synchronized (aVar2.a) {
                aVar = (bn.a) aVar2.a.remove(availabilityCallback);
            }
        } else {
            aVar = null;
        }
        if (aVar != null) {
            aVar.g();
        }
        this.a.unregisterAvailabilityCallback(aVar);
    }

    @Override // bn.b
    public CameraCharacteristics c(String str) throws mk {
        try {
            return this.a.getCameraCharacteristics(str);
        } catch (CameraAccessException e) {
            throw mk.e(e);
        }
    }

    @Override // bn.b
    public void e(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws CameraAccessException, mk {
        rn1.g(executor);
        rn1.g(stateCallback);
        try {
            this.a.openCamera(str, new dm.b(executor, stateCallback), ((a) this.b).b);
        } catch (CameraAccessException e) {
            throw mk.e(e);
        }
    }

    @Override // bn.b
    public String[] f() throws mk {
        try {
            return this.a.getCameraIdList();
        } catch (CameraAccessException e) {
            throw mk.e(e);
        }
    }
}

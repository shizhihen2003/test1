package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class cn extends en {
    public cn(Context context) {
        super(context, null);
    }

    public static cn h(Context context) {
        return new cn(context);
    }

    public static boolean j(Throwable th) {
        StackTraceElement[] stackTrace;
        if (!th.getClass().equals(RuntimeException.class) || (stackTrace = th.getStackTrace()) == null || stackTrace.length < 0) {
            return false;
        }
        return "_enableShutterSound".equals(stackTrace[0].getMethodName());
    }

    @Override // defpackage.en, bn.b
    public void a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        this.a.registerAvailabilityCallback(executor, availabilityCallback);
    }

    @Override // defpackage.en, bn.b
    public void b(CameraManager.AvailabilityCallback availabilityCallback) {
        this.a.unregisterAvailabilityCallback(availabilityCallback);
    }

    @Override // defpackage.en, bn.b
    public CameraCharacteristics c(String str) throws mk {
        try {
            return super.c(str);
        } catch (RuntimeException e) {
            if (i(e)) {
                k(e);
            }
            throw e;
        }
    }

    @Override // defpackage.en, bn.b
    public void e(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws CameraAccessException, mk {
        try {
            this.a.openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e) {
            throw mk.e(e);
        } catch (IllegalArgumentException e2) {
        } catch (SecurityException e3) {
            throw e3;
        } catch (RuntimeException e4) {
            if (i(e4)) {
                k(e4);
            }
            throw e4;
        }
    }

    public final boolean i(Throwable th) {
        return Build.VERSION.SDK_INT == 28 && j(th);
    }

    public final void k(Throwable th) throws mk {
        throw new mk(10001, th);
    }
}

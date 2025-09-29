package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class dn extends cn {
    public dn(Context context) {
        super(context);
    }

    @Override // defpackage.cn, defpackage.en, bn.b
    public CameraCharacteristics c(String str) throws mk {
        try {
            return this.a.getCameraCharacteristics(str);
        } catch (CameraAccessException e) {
            throw mk.e(e);
        }
    }

    @Override // defpackage.cn, defpackage.en, bn.b
    public void e(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws CameraAccessException, mk {
        try {
            this.a.openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e) {
            throw mk.e(e);
        }
    }
}

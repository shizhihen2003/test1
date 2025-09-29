package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CaptureResult;
import defpackage.na0;
import java.nio.BufferUnderflowException;

/* loaded from: classes.dex */
public class xh implements vk {
    public final hb2 a;
    public final CaptureResult b;

    public xh(hb2 hb2Var, CaptureResult captureResult) {
        this.a = hb2Var;
        this.b = captureResult;
    }

    @Override // defpackage.vk
    public void a(na0.b bVar) {
        super.a(bVar);
        Rect rect = (Rect) this.b.get(CaptureResult.SCALER_CROP_REGION);
        if (rect != null) {
            bVar.j(rect.width()).i(rect.height());
        }
        try {
            Integer num = (Integer) this.b.get(CaptureResult.JPEG_ORIENTATION);
            if (num != null) {
                bVar.m(num.intValue());
            }
        } catch (BufferUnderflowException unused) {
            b41.k("C2CameraCaptureResult", "Failed to get JPEG orientation.");
        }
        Long l = (Long) this.b.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l != null) {
            bVar.f(l.longValue());
        }
        Float f = (Float) this.b.get(CaptureResult.LENS_APERTURE);
        if (f != null) {
            bVar.l(f.floatValue());
        }
        Integer numValueOf = (Integer) this.b.get(CaptureResult.SENSOR_SENSITIVITY);
        if (numValueOf != null) {
            if (((Integer) this.b.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST)) != null) {
                numValueOf = Integer.valueOf(numValueOf.intValue() * ((int) (r1.intValue() / 100.0f)));
            }
            bVar.k(numValueOf.intValue());
        }
        Float f2 = (Float) this.b.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f2 != null) {
            bVar.h(f2.floatValue());
        }
        Integer num2 = (Integer) this.b.get(CaptureResult.CONTROL_AWB_MODE);
        if (num2 != null) {
            na0.c cVar = na0.c.AUTO;
            if (num2.intValue() == 0) {
                cVar = na0.c.MANUAL;
            }
            bVar.n(cVar);
        }
    }

    @Override // defpackage.vk
    public hb2 b() {
        return this.a;
    }

    @Override // defpackage.vk
    public tk c() {
        Integer num = (Integer) this.b.get(CaptureResult.CONTROL_AWB_STATE);
        if (num == null) {
            return tk.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return tk.INACTIVE;
        }
        if (iIntValue == 1) {
            return tk.METERING;
        }
        if (iIntValue == 2) {
            return tk.CONVERGED;
        }
        if (iIntValue == 3) {
            return tk.LOCKED;
        }
        b41.c("C2CameraCaptureResult", "Undefined awb state: " + num);
        return tk.UNKNOWN;
    }

    @Override // defpackage.vk
    public uk d() {
        Integer num = (Integer) this.b.get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return uk.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            return uk.NONE;
        }
        if (iIntValue == 2) {
            return uk.READY;
        }
        if (iIntValue == 3 || iIntValue == 4) {
            return uk.FIRED;
        }
        b41.c("C2CameraCaptureResult", "Undefined flash state: " + num);
        return uk.UNKNOWN;
    }

    @Override // defpackage.vk
    public qk e() {
        Integer num = (Integer) this.b.get(CaptureResult.CONTROL_AE_STATE);
        if (num == null) {
            return qk.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return qk.INACTIVE;
        }
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                return qk.CONVERGED;
            }
            if (iIntValue == 3) {
                return qk.LOCKED;
            }
            if (iIntValue == 4) {
                return qk.FLASH_REQUIRED;
            }
            if (iIntValue != 5) {
                b41.c("C2CameraCaptureResult", "Undefined ae state: " + num);
                return qk.UNKNOWN;
            }
        }
        return qk.SEARCHING;
    }

    @Override // defpackage.vk
    public CaptureResult f() {
        return this.b;
    }

    @Override // defpackage.vk
    public sk g() {
        Integer num = (Integer) this.b.get(CaptureResult.CONTROL_AF_STATE);
        if (num == null) {
            return sk.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                break;
            case 1:
            case 3:
                break;
            case 2:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            default:
                b41.c("C2CameraCaptureResult", "Undefined af state: " + num);
                break;
        }
        return sk.UNKNOWN;
    }

    @Override // defpackage.vk
    public long getTimestamp() {
        Long l = (Long) this.b.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l == null) {
            return -1L;
        }
        return l.longValue();
    }

    public rk h() {
        Integer num = (Integer) this.b.get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return rk.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1 || iIntValue == 2) {
                return rk.ON_MANUAL_AUTO;
            }
            if (iIntValue == 3 || iIntValue == 4) {
                return rk.ON_CONTINUOUS_AUTO;
            }
            if (iIntValue != 5) {
                b41.c("C2CameraCaptureResult", "Undefined af mode: " + num);
                return rk.UNKNOWN;
            }
        }
        return rk.OFF;
    }

    public xh(CaptureResult captureResult) {
        this(hb2.a(), captureResult);
    }
}

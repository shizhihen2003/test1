package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class sl {
    public final Map a = new HashMap();
    public final a b;

    public interface a {
        Object a(CameraCharacteristics.Key key);
    }

    public sl(CameraCharacteristics cameraCharacteristics) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.b = new ql(cameraCharacteristics);
        } else {
            this.b = new rl(cameraCharacteristics);
        }
    }

    public static sl c(CameraCharacteristics cameraCharacteristics) {
        return new sl(cameraCharacteristics);
    }

    public Object a(CameraCharacteristics.Key key) {
        if (b(key)) {
            return this.b.a(key);
        }
        synchronized (this) {
            try {
                Object obj = this.a.get(key);
                if (obj != null) {
                    return obj;
                }
                Object objA = this.b.a(key);
                if (objA != null) {
                    this.a.put(key, objA);
                }
                return objA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b(CameraCharacteristics.Key key) {
        return key.equals(CameraCharacteristics.SENSOR_ORIENTATION);
    }
}

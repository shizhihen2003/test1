package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import defpackage.dm;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class lm implements dm.a {
    public final CameraDevice a;
    public final Object b;

    public static class a {
        public final Handler a;

        public a(Handler handler) {
            this.a = handler;
        }
    }

    public lm(CameraDevice cameraDevice, Object obj) {
        this.a = (CameraDevice) rn1.g(cameraDevice);
        this.b = obj;
    }

    public static void b(CameraDevice cameraDevice, List list) {
        String id = cameraDevice.getId();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strC = ((wi1) it.next()).c();
            if (strC != null && !strC.isEmpty()) {
                b41.k("CameraDeviceCompat", "Camera " + id + ": Camera doesn't support physicalCameraId " + strC + ". Ignoring.");
            }
        }
    }

    public static void c(CameraDevice cameraDevice, j22 j22Var) {
        rn1.g(cameraDevice);
        rn1.g(j22Var);
        rn1.g(j22Var.e());
        List listC = j22Var.c();
        if (listC == null) {
            throw new IllegalArgumentException("Invalid output configurations");
        }
        if (j22Var.a() == null) {
            throw new IllegalArgumentException("Invalid executor");
        }
        b(cameraDevice, listC);
    }

    public static List d(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((wi1) it.next()).d());
        }
        return arrayList;
    }
}

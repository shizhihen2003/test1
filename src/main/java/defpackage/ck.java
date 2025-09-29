package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import defpackage.ov;
import defpackage.rp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class ck {

    public static class a {
        public static CaptureRequest.Builder a(CameraDevice cameraDevice, TotalCaptureResult totalCaptureResult) throws CameraAccessException {
            return cameraDevice.createReprocessCaptureRequest(totalCaptureResult);
        }
    }

    public static void a(CaptureRequest.Builder builder, ov ovVar) {
        rp rpVarD = rp.a.e(ovVar).d();
        for (ov.a aVar : rpVarD.d()) {
            CaptureRequest.Key key = (CaptureRequest.Key) aVar.d();
            try {
                builder.set(key, rpVarD.f(aVar));
            } catch (IllegalArgumentException unused) {
                b41.c("Camera2CaptureRequestBuilder", "CaptureRequest.Key is not supported: " + key);
            }
        }
    }

    public static CaptureRequest b(ep epVar, CameraDevice cameraDevice, Map map) throws CameraAccessException {
        CaptureRequest.Builder builderCreateCaptureRequest;
        if (cameraDevice == null) {
            return null;
        }
        List listD = d(epVar.e(), map);
        if (listD.isEmpty()) {
            return null;
        }
        vk vkVarC = epVar.c();
        if (epVar.g() == 5 && vkVarC != null && (vkVarC.f() instanceof TotalCaptureResult)) {
            b41.a("Camera2CaptureRequestBuilder", "createReprocessCaptureRequest");
            builderCreateCaptureRequest = a.a(cameraDevice, (TotalCaptureResult) vkVarC.f());
        } else {
            b41.a("Camera2CaptureRequestBuilder", "createCaptureRequest");
            builderCreateCaptureRequest = cameraDevice.createCaptureRequest(epVar.g());
        }
        a(builderCreateCaptureRequest, epVar.d());
        ov ovVarD = epVar.d();
        ov.a aVar = ep.h;
        if (ovVarD.g(aVar)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) epVar.d().f(aVar));
        }
        ov ovVarD2 = epVar.d();
        ov.a aVar2 = ep.i;
        if (ovVarD2.g(aVar2)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) epVar.d().f(aVar2)).byteValue()));
        }
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            builderCreateCaptureRequest.addTarget((Surface) it.next());
        }
        builderCreateCaptureRequest.setTag(epVar.f());
        return builderCreateCaptureRequest.build();
    }

    public static CaptureRequest c(ep epVar, CameraDevice cameraDevice) throws CameraAccessException {
        if (cameraDevice == null) {
            return null;
        }
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(epVar.g());
        a(builderCreateCaptureRequest, epVar.d());
        return builderCreateCaptureRequest.build();
    }

    public static List d(List list, Map map) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Surface surface = (Surface) map.get((r10) it.next());
            if (surface == null) {
                throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
            }
            arrayList.add(surface);
        }
        return arrayList;
    }
}

package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.j;
import androidx.camera.core.l;
import androidx.camera.core.o;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.i22;
import defpackage.rq0;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class kr2 implements gr2 {
    public final Map a;
    public final sl b;
    public boolean f;
    public o g;
    public ok h;
    public r10 i;
    public ImageWriter j;
    public boolean d = false;
    public boolean e = false;
    public final lr2 c = new lr2(3, new ry1() { // from class: jr2
        @Override // defpackage.ry1
        public final void a(Object obj) {
            ((j) obj).close();
        }
    });

    public class a extends CameraCaptureSession.StateCallback {
        public a() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            Surface inputSurface = cameraCaptureSession.getInputSurface();
            if (inputSurface != null) {
                kr2.this.j = gr0.c(inputSurface, 1);
            }
        }
    }

    public kr2(sl slVar) {
        this.f = false;
        this.b = slVar;
        this.f = mr2.a(slVar, 4);
        this.a = k(slVar);
    }

    @Override // defpackage.gr2
    public void a(i22.b bVar) {
        j();
        if (!this.d && this.f && !this.a.isEmpty() && this.a.containsKey(34) && l(this.b, 34)) {
            Size size = (Size) this.a.get(34);
            l lVar = new l(size.getWidth(), size.getHeight(), 34, 9);
            this.h = lVar.n();
            this.g = new o(lVar);
            lVar.f(new rq0.a() { // from class: hr2
                @Override // rq0.a
                public final void a(rq0 rq0Var) {
                    this.a.m(rq0Var);
                }
            }, go.c());
            lr0 lr0Var = new lr0(this.g.a(), new Size(this.g.getWidth(), this.g.getHeight()), 34);
            this.i = lr0Var;
            o oVar = this.g;
            ListenableFuture listenableFutureI = lr0Var.i();
            Objects.requireNonNull(oVar);
            listenableFutureI.addListener(new ir2(oVar), go.d());
            bVar.k(this.i);
            bVar.d(this.h);
            bVar.j(new a());
            bVar.r(new InputConfiguration(this.g.getWidth(), this.g.getHeight(), this.g.d()));
        }
    }

    @Override // defpackage.gr2
    public boolean b() {
        return this.d;
    }

    @Override // defpackage.gr2
    public boolean c() {
        return this.e;
    }

    @Override // defpackage.gr2
    public void d(boolean z) {
        this.e = z;
    }

    @Override // defpackage.gr2
    public void e(boolean z) {
        this.d = z;
    }

    @Override // defpackage.gr2
    public j f() {
        try {
            return (j) this.c.a();
        } catch (NoSuchElementException unused) {
            b41.c("ZslControlImpl", "dequeueImageFromBuffer no such element");
            return null;
        }
    }

    @Override // defpackage.gr2
    public boolean g(j jVar) {
        Image imageH = jVar.H();
        ImageWriter imageWriter = this.j;
        if (imageWriter != null && imageH != null) {
            try {
                gr0.e(imageWriter, imageH);
                return true;
            } catch (IllegalStateException e) {
                b41.c("ZslControlImpl", "enqueueImageToImageWriter throws IllegalStateException = " + e.getMessage());
            }
        }
        return false;
    }

    public final void j() {
        lr2 lr2Var = this.c;
        while (!lr2Var.c()) {
            ((j) lr2Var.a()).close();
        }
        r10 r10Var = this.i;
        if (r10Var != null) {
            o oVar = this.g;
            if (oVar != null) {
                r10Var.i().addListener(new ir2(oVar), go.d());
                this.g = null;
            }
            r10Var.c();
            this.i = null;
        }
        ImageWriter imageWriter = this.j;
        if (imageWriter != null) {
            imageWriter.close();
            this.j = null;
        }
    }

    public final Map k(sl slVar) {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) slVar.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null || streamConfigurationMap.getInputFormats() == null) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        for (int i : streamConfigurationMap.getInputFormats()) {
            Size[] inputSizes = streamConfigurationMap.getInputSizes(i);
            if (inputSizes != null) {
                Arrays.sort(inputSizes, new hu(true));
                map.put(Integer.valueOf(i), inputSizes[0]);
            }
        }
        return map;
    }

    public final boolean l(sl slVar, int i) {
        int[] validOutputFormatsForInput;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) slVar.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null || (validOutputFormatsForInput = streamConfigurationMap.getValidOutputFormatsForInput(i)) == null) {
            return false;
        }
        for (int i2 : validOutputFormatsForInput) {
            if (i2 == 256) {
                return true;
            }
        }
        return false;
    }

    public final /* synthetic */ void m(rq0 rq0Var) {
        try {
            j jVarC = rq0Var.c();
            if (jVarC != null) {
                this.c.d(jVarC);
            }
        } catch (IllegalStateException e) {
            b41.c("ZslControlImpl", "Failed to acquire latest image IllegalStateException = " + e.getMessage());
        }
    }
}

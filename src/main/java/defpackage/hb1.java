package defpackage;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import android.view.Surface;
import defpackage.i22;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes.dex */
public class hb1 {
    public r10 a;
    public final i22 b;
    public final b c;
    public final w82 d = new w82();

    public class a implements ni0 {
        public final /* synthetic */ Surface a;
        public final /* synthetic */ SurfaceTexture b;

        public a(Surface surface, SurfaceTexture surfaceTexture) {
            this.a = surface;
            this.b = surfaceTexture;
        }

        @Override // defpackage.ni0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r1) {
            this.a.release();
            this.b.release();
        }

        @Override // defpackage.ni0
        public void onFailure(Throwable th) {
            throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th);
        }
    }

    public static class b implements nj2 {
        public final ov A;

        public b() {
            nc1 nc1VarP = nc1.P();
            nc1VarP.o(nj2.t, new jk());
            this.A = nc1VarP;
        }

        @Override // defpackage.bv1
        public ov n() {
            return this.A;
        }
    }

    public hb1(sl slVar, t40 t40Var) {
        b bVar = new b();
        this.c = bVar;
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        Size sizeD = d(slVar, t40Var);
        b41.a("MeteringRepeating", "MeteringSession SurfaceTexture size: " + sizeD);
        surfaceTexture.setDefaultBufferSize(sizeD.getWidth(), sizeD.getHeight());
        Surface surface = new Surface(surfaceTexture);
        i22.b bVarO = i22.b.o(bVar);
        bVarO.s(1);
        lr0 lr0Var = new lr0(surface);
        this.a = lr0Var;
        ri0.b(lr0Var.i(), new a(surface, surfaceTexture), go.a());
        bVarO.k(this.a);
        this.b = bVarO.m();
    }

    public static /* synthetic */ int g(Size size, Size size2) {
        return Long.signum((size.getWidth() * size.getHeight()) - (size2.getWidth() * size2.getHeight()));
    }

    public void b() {
        b41.a("MeteringRepeating", "MeteringRepeating clear!");
        r10 r10Var = this.a;
        if (r10Var != null) {
            r10Var.c();
        }
        this.a = null;
    }

    public String c() {
        return "MeteringRepeating";
    }

    public final Size d(sl slVar, t40 t40Var) {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) slVar.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null) {
            b41.c("MeteringRepeating", "Can not retrieve SCALER_STREAM_CONFIGURATION_MAP.");
            return new Size(0, 0);
        }
        Size[] outputSizes = streamConfigurationMap.getOutputSizes(34);
        if (outputSizes == null) {
            b41.c("MeteringRepeating", "Can not get output size list.");
            return new Size(0, 0);
        }
        Size[] sizeArrA = this.d.a(outputSizes);
        List listAsList = Arrays.asList(sizeArrA);
        Collections.sort(listAsList, new Comparator() { // from class: gb1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return hb1.g((Size) obj, (Size) obj2);
            }
        });
        Size sizeD = t40Var.d();
        long jMin = Math.min(sizeD.getWidth() * sizeD.getHeight(), 307200L);
        int length = sizeArrA.length;
        Size size = null;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Size size2 = sizeArrA[i];
            long width = size2.getWidth() * size2.getHeight();
            if (width == jMin) {
                return size2;
            }
            if (width <= jMin) {
                i++;
                size = size2;
            } else if (size != null) {
                return size;
            }
        }
        return (Size) listAsList.get(0);
    }

    public i22 e() {
        return this.b;
    }

    public nj2 f() {
        return this.c;
    }
}

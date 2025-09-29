package defpackage;

import androidx.camera.core.j;
import defpackage.a4;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.imgproc.Imgproc;

/* loaded from: classes2.dex */
public class fo2 implements a4 {
    public final Queue a;
    public final AtomicBoolean b;
    public final boolean c;

    public static class a extends z3 {
        public List e;

        public a(byte[] bArr, int i, rh0 rh0Var, Object obj) {
            super(bArr, i, rh0Var, obj);
        }

        public a(byte[] bArr, int i, rh0 rh0Var, Object obj, List list) {
            super(bArr, i, rh0Var, obj);
            this.e = list;
        }
    }

    public fo2() {
        this(false);
    }

    @Override // defpackage.a4
    public void a(j jVar, a4.a aVar) {
        z3 z3VarB;
        if (!this.b.get()) {
            int width = jVar.getWidth() * jVar.getHeight();
            this.a.add(new byte[width + ((width / 4) * 2)]);
            this.b.set(true);
        }
        if (this.a.isEmpty()) {
            return;
        }
        byte[] bArr = (byte[]) this.a.poll();
        try {
            d(jVar, bArr);
            z3VarB = b(bArr, new rh0(jVar.getWidth(), jVar.getHeight(), jVar.getImageInfo().c()), this.c);
        } catch (Exception e) {
            w31.g(e);
            z3VarB = null;
        }
        if (z3VarB != null) {
            this.b.set(false);
            aVar.onSuccess(z3VarB);
        } else {
            this.a.add(bArr);
            aVar.onFailure(null);
        }
    }

    public final z3 b(byte[] bArr, rh0 rh0Var, boolean z) {
        Mat mat = new Mat(rh0Var.a() + (rh0Var.a() / 2), rh0Var.c(), ez.a);
        mat.i(0, 0, bArr);
        Mat mat2 = new Mat();
        Imgproc.a(mat, mat2, 93);
        mat.j();
        c(mat2, rh0Var.b());
        if (!z) {
            List listB = eo2.b(mat2);
            mat2.j();
            if (listB == null || listB.isEmpty()) {
                return null;
            }
            return new a(bArr, 17, rh0Var, listB);
        }
        ArrayList arrayList = new ArrayList();
        List listC = eo2.c(mat2, arrayList);
        mat2.j();
        if (listC == null || listC.isEmpty()) {
            return null;
        }
        return new a(bArr, 17, rh0Var, listC, arrayList);
    }

    public final void c(Mat mat, int i) {
        if (i == 90) {
            Core.k(mat, mat);
            Core.a(mat, mat, 1);
        } else if (i == 180) {
            Core.a(mat, mat, 0);
            Core.a(mat, mat, 1);
        } else if (i == 270) {
            Core.k(mat, mat);
            Core.a(mat, mat, 0);
        }
    }

    public final void d(j jVar, byte[] bArr) {
        j.a aVar = jVar.c()[0];
        j.a aVar2 = jVar.c()[1];
        j.a aVar3 = jVar.c()[2];
        ByteBuffer buffer = aVar.getBuffer();
        ByteBuffer buffer2 = aVar2.getBuffer();
        ByteBuffer buffer3 = aVar3.getBuffer();
        buffer.rewind();
        buffer2.rewind();
        buffer3.rewind();
        int iRemaining = buffer.remaining();
        int width = 0;
        for (int i = 0; i < jVar.getHeight(); i++) {
            buffer.get(bArr, width, jVar.getWidth());
            width += jVar.getWidth();
            buffer.position(Math.min(iRemaining, (buffer.position() - jVar.getWidth()) + aVar.a()));
        }
        int height = jVar.getHeight() / 2;
        int width2 = jVar.getWidth() / 2;
        int iA = aVar3.a();
        int iA2 = aVar2.a();
        int iB = aVar3.b();
        int iB2 = aVar2.b();
        byte[] bArr2 = new byte[iA];
        byte[] bArr3 = new byte[iA2];
        for (int i2 = 0; i2 < height; i2++) {
            buffer3.get(bArr2, 0, Math.min(iA, buffer3.remaining()));
            buffer2.get(bArr3, 0, Math.min(iA2, buffer2.remaining()));
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < width2; i5++) {
                int i6 = width + 1;
                bArr[width] = bArr2[i3];
                width += 2;
                bArr[i6] = bArr3[i4];
                i3 += iB;
                i4 += iB2;
            }
        }
    }

    public fo2(boolean z) {
        this.a = new ConcurrentLinkedQueue();
        this.b = new AtomicBoolean(false);
        this.c = z;
    }
}

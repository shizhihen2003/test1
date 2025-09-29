package defpackage;

import android.graphics.Rect;
import android.graphics.YuvImage;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.j;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.nh;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes.dex */
public class vq2 implements jp {
    public static final Rect k = new Rect(0, 0, 0, 0);
    public final int a;
    public int c;
    public ImageWriter g;
    public nh.a i;
    public ListenableFuture j;
    public final Object b = new Object();
    public int d = 0;
    public boolean e = false;
    public int f = 0;
    public Rect h = k;

    public vq2(int i, int i2) {
        this.c = i;
        this.a = i2;
    }

    @Override // defpackage.jp
    public void a(Surface surface, int i) {
        rn1.j(i == 256, "YuvToJpegProcessor only supports JPEG output format.");
        synchronized (this.b) {
            try {
                if (this.e) {
                    b41.k("YuvToJpegProcessor", "Cannot set output surface. Processor is closed.");
                } else {
                    if (this.g != null) {
                        throw new IllegalStateException("Output surface already set.");
                    }
                    this.g = gr0.d(surface, this.a, i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.jp
    public ListenableFuture b() {
        ListenableFuture listenableFutureJ;
        synchronized (this.b) {
            try {
                if (this.e && this.f == 0) {
                    listenableFutureJ = ri0.h(null);
                } else {
                    if (this.j == null) {
                        this.j = nh.a(new nh.c() { // from class: uq2
                            @Override // nh.c
                            public final Object a(nh.a aVar) {
                                return this.a.f(aVar);
                            }
                        });
                    }
                    listenableFutureJ = ri0.j(this.j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return listenableFutureJ;
    }

    @Override // defpackage.jp
    public void c(Size size) {
        synchronized (this.b) {
            this.h = new Rect(0, 0, size.getWidth(), size.getHeight());
        }
    }

    @Override // defpackage.jp
    public void close() {
        nh.a aVar;
        synchronized (this.b) {
            try {
                if (this.e) {
                    return;
                }
                this.e = true;
                if (this.f != 0 || this.g == null) {
                    b41.a("YuvToJpegProcessor", "close() called while processing. Will close after completion.");
                    aVar = null;
                } else {
                    b41.a("YuvToJpegProcessor", "No processing in progress. Closing immediately.");
                    this.g.close();
                    aVar = this.i;
                }
                if (aVar != null) {
                    aVar.c(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.jp
    public void d(pq0 pq0Var) throws Throwable {
        ImageWriter imageWriter;
        boolean z;
        Rect rect;
        int i;
        int i2;
        j jVar;
        Image imageDequeueInputImage;
        nh.a aVar;
        nh.a aVar2;
        nh.a aVar3;
        List listB = pq0Var.b();
        boolean z2 = false;
        rn1.b(listB.size() == 1, "Processing image bundle have single capture id, but found " + listB.size());
        ListenableFuture listenableFutureA = pq0Var.a(((Integer) listB.get(0)).intValue());
        rn1.a(listenableFutureA.isDone());
        synchronized (this.b) {
            try {
                imageWriter = this.g;
                z = !this.e;
                rect = this.h;
                if (z) {
                    this.f++;
                }
                i = this.c;
                i2 = this.d;
            } finally {
            }
        }
        try {
            jVar = (j) listenableFutureA.get();
            try {
            } catch (Exception e) {
                e = e;
                imageDequeueInputImage = null;
            } catch (Throwable th) {
                th = th;
                imageDequeueInputImage = null;
            }
        } catch (Exception e2) {
            e = e2;
            jVar = null;
            imageDequeueInputImage = null;
        } catch (Throwable th2) {
            th = th2;
            jVar = null;
            imageDequeueInputImage = null;
        }
        if (!z) {
            b41.k("YuvToJpegProcessor", "Image enqueued for processing on closed processor.");
            jVar.close();
            synchronized (this.b) {
                if (z) {
                    try {
                        int i3 = this.f;
                        this.f = i3 - 1;
                        if (i3 == 0 && this.e) {
                            z2 = true;
                        }
                    } finally {
                    }
                }
                aVar3 = this.i;
            }
            if (z2) {
                imageWriter.close();
                b41.a("YuvToJpegProcessor", "Closed after completion of last image processed.");
                if (aVar3 != null) {
                    aVar3.c(null);
                    return;
                }
                return;
            }
            return;
        }
        imageDequeueInputImage = imageWriter.dequeueInputImage();
        try {
            try {
                j jVar2 = (j) listenableFutureA.get();
                try {
                    rn1.j(jVar2.S() == 35, "Input image is not expected YUV_420_888 image format");
                    YuvImage yuvImage = new YuvImage(br0.q(jVar2), 17, jVar2.getWidth(), jVar2.getHeight(), null);
                    ByteBuffer buffer = imageDequeueInputImage.getPlanes()[0].getBuffer();
                    int iPosition = buffer.position();
                    yuvImage.compressToJpeg(rect, i, new ta0(new yg(buffer), na0.b(jVar2, i2)));
                    jVar2.close();
                    try {
                        buffer.limit(buffer.position());
                        buffer.position(iPosition);
                        imageWriter.queueInputImage(imageDequeueInputImage);
                        synchronized (this.b) {
                            if (z) {
                                try {
                                    int i4 = this.f;
                                    this.f = i4 - 1;
                                    if (i4 == 0 && this.e) {
                                        z2 = true;
                                    }
                                } finally {
                                }
                            }
                            aVar2 = this.i;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        jVar = null;
                        if (z) {
                            b41.d("YuvToJpegProcessor", "Failed to process YUV -> JPEG", e);
                            imageDequeueInputImage = imageWriter.dequeueInputImage();
                            ByteBuffer buffer2 = imageDequeueInputImage.getPlanes()[0].getBuffer();
                            buffer2.rewind();
                            buffer2.limit(0);
                            imageWriter.queueInputImage(imageDequeueInputImage);
                        }
                        synchronized (this.b) {
                            if (z) {
                                try {
                                    int i5 = this.f;
                                    this.f = i5 - 1;
                                    if (i5 == 0 && this.e) {
                                        z2 = true;
                                    }
                                } finally {
                                }
                            }
                            aVar2 = this.i;
                        }
                        if (imageDequeueInputImage != null) {
                            imageDequeueInputImage.close();
                        }
                        if (jVar != null) {
                            jVar.close();
                        }
                        if (z2) {
                            imageWriter.close();
                            b41.a("YuvToJpegProcessor", "Closed after completion of last image processed.");
                            if (aVar2 == null) {
                                return;
                            }
                            aVar2.c(null);
                        }
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        jVar = null;
                        synchronized (this.b) {
                            if (z) {
                                try {
                                    int i6 = this.f;
                                    this.f = i6 - 1;
                                    if (i6 == 0 && this.e) {
                                        z2 = true;
                                    }
                                } finally {
                                }
                            }
                            aVar = this.i;
                        }
                        if (imageDequeueInputImage != null) {
                            imageDequeueInputImage.close();
                        }
                        if (jVar != null) {
                            jVar.close();
                        }
                        if (z2) {
                            imageWriter.close();
                            b41.a("YuvToJpegProcessor", "Closed after completion of last image processed.");
                            if (aVar != null) {
                                aVar.c(null);
                            }
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                    jVar = jVar2;
                } catch (Throwable th4) {
                    th = th4;
                    jVar = jVar2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Exception e5) {
            e = e5;
        }
        if (z2) {
            imageWriter.close();
            b41.a("YuvToJpegProcessor", "Closed after completion of last image processed.");
            if (aVar2 == null) {
                return;
            }
            aVar2.c(null);
        }
    }

    public final /* synthetic */ Object f(nh.a aVar) {
        synchronized (this.b) {
            this.i = aVar;
        }
        return "YuvToJpegProcessor-close";
    }

    public void g(int i) {
        synchronized (this.b) {
            this.c = i;
        }
    }

    public void h(int i) {
        synchronized (this.b) {
            this.d = i;
        }
    }
}

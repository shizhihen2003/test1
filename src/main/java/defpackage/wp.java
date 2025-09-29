package defpackage;

import android.hardware.camera2.CameraDevice;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* loaded from: classes.dex */
public interface wp {
    ListenableFuture a(i22 i22Var, CameraDevice cameraDevice, va2 va2Var);

    void b();

    void c(i22 i22Var);

    void close();

    ListenableFuture d(boolean z);

    List e();

    void f(List list);

    i22 g();
}

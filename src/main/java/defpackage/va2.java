package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.ja2;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class va2 {
    public final b a;

    public static class a {
        public final Executor a;
        public final ScheduledExecutorService b;
        public final Handler c;
        public final zp d;
        public final rr1 e;
        public final rr1 f;
        public final boolean g;

        public a(Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler, zp zpVar, rr1 rr1Var, rr1 rr1Var2) {
            this.a = executor;
            this.b = scheduledExecutorService;
            this.c = handler;
            this.d = zpVar;
            this.e = rr1Var;
            this.f = rr1Var2;
            this.g = new ig0(rr1Var, rr1Var2).b() || new do2(rr1Var).i() || new hg0(rr1Var2).d();
        }

        public va2 a() {
            return new va2(this.g ? new ua2(this.e, this.f, this.d, this.a, this.b, this.c) : new pa2(this.d, this.a, this.b, this.c));
        }
    }

    public interface b {
        Executor b();

        j22 d(int i, List list, ja2.a aVar);

        ListenableFuture j(CameraDevice cameraDevice, j22 j22Var, List list);

        ListenableFuture l(List list, long j);

        boolean stop();
    }

    public va2(b bVar) {
        this.a = bVar;
    }

    public j22 a(int i, List list, ja2.a aVar) {
        return this.a.d(i, list, aVar);
    }

    public Executor b() {
        return this.a.b();
    }

    public ListenableFuture c(CameraDevice cameraDevice, j22 j22Var, List list) {
        return this.a.j(cameraDevice, j22Var, list);
    }

    public ListenableFuture d(List list, long j) {
        return this.a.l(list, j);
    }

    public boolean e() {
        return this.a.stop();
    }
}

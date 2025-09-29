package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class j22 {
    public final c a;

    public static final class b implements c {
        public final List a;
        public final CameraCaptureSession.StateCallback b;
        public final Executor c;
        public final int d;
        public ps0 e = null;
        public CaptureRequest f = null;

        public b(int i, List list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this.d = i;
            this.a = Collections.unmodifiableList(new ArrayList(list));
            this.b = stateCallback;
            this.c = executor;
        }

        @Override // j22.c
        public ps0 a() {
            return this.e;
        }

        @Override // j22.c
        public Executor b() {
            return this.c;
        }

        @Override // j22.c
        public CameraCaptureSession.StateCallback c() {
            return this.b;
        }

        @Override // j22.c
        public Object d() {
            return null;
        }

        @Override // j22.c
        public int e() {
            return this.d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (Objects.equals(this.e, bVar.e) && this.d == bVar.d && this.a.size() == bVar.a.size()) {
                    for (int i = 0; i < this.a.size(); i++) {
                        if (!((wi1) this.a.get(i)).equals(bVar.a.get(i))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // j22.c
        public List f() {
            return this.a;
        }

        @Override // j22.c
        public void g(CaptureRequest captureRequest) {
            this.f = captureRequest;
        }

        @Override // j22.c
        public void h(ps0 ps0Var) {
            if (this.d == 1) {
                throw new UnsupportedOperationException("Method not supported for high speed session types");
            }
            this.e = ps0Var;
        }

        public int hashCode() {
            int iHashCode = this.a.hashCode() ^ 31;
            int i = (iHashCode << 5) - iHashCode;
            ps0 ps0Var = this.e;
            int iHashCode2 = (ps0Var == null ? 0 : ps0Var.hashCode()) ^ i;
            return this.d ^ ((iHashCode2 << 5) - iHashCode2);
        }
    }

    public interface c {
        ps0 a();

        Executor b();

        CameraCaptureSession.StateCallback c();

        Object d();

        int e();

        List f();

        void g(CaptureRequest captureRequest);

        void h(ps0 ps0Var);
    }

    public j22(int i, List list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
        if (Build.VERSION.SDK_INT < 28) {
            this.a = new b(i, list, executor, stateCallback);
        } else {
            this.a = new a(i, list, executor, stateCallback);
        }
    }

    public static List h(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((OutputConfiguration) ((wi1) it.next()).g());
        }
        return arrayList;
    }

    public static List i(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(wi1.h((OutputConfiguration) it.next()));
        }
        return arrayList;
    }

    public Executor a() {
        return this.a.b();
    }

    public ps0 b() {
        return this.a.a();
    }

    public List c() {
        return this.a.f();
    }

    public int d() {
        return this.a.e();
    }

    public CameraCaptureSession.StateCallback e() {
        return this.a.c();
    }

    public boolean equals(Object obj) {
        if (obj instanceof j22) {
            return this.a.equals(((j22) obj).a);
        }
        return false;
    }

    public void f(ps0 ps0Var) {
        this.a.h(ps0Var);
    }

    public void g(CaptureRequest captureRequest) {
        this.a.g(captureRequest);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public Object j() {
        return this.a.d();
    }

    public static final class a implements c {
        public final SessionConfiguration a;
        public final List b;

        public a(Object obj) {
            SessionConfiguration sessionConfiguration = (SessionConfiguration) obj;
            this.a = sessionConfiguration;
            this.b = Collections.unmodifiableList(j22.i(sessionConfiguration.getOutputConfigurations()));
        }

        @Override // j22.c
        public ps0 a() {
            return ps0.b(this.a.getInputConfiguration());
        }

        @Override // j22.c
        public Executor b() {
            return this.a.getExecutor();
        }

        @Override // j22.c
        public CameraCaptureSession.StateCallback c() {
            return this.a.getStateCallback();
        }

        @Override // j22.c
        public Object d() {
            return this.a;
        }

        @Override // j22.c
        public int e() {
            return this.a.getSessionType();
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return Objects.equals(this.a, ((a) obj).a);
            }
            return false;
        }

        @Override // j22.c
        public List f() {
            return this.b;
        }

        @Override // j22.c
        public void g(CaptureRequest captureRequest) {
            this.a.setSessionParameters(captureRequest);
        }

        @Override // j22.c
        public void h(ps0 ps0Var) {
            this.a.setInputConfiguration((InputConfiguration) ps0Var.a());
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public a(int i, List list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this(new SessionConfiguration(i, j22.h(list), executor, stateCallback));
        }
    }
}

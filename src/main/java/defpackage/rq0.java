package defpackage;

import android.view.Surface;
import androidx.camera.core.j;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public interface rq0 {

    public interface a {
        void a(rq0 rq0Var);
    }

    Surface a();

    j c();

    void close();

    int d();

    void e();

    void f(a aVar, Executor executor);

    int g();

    int getHeight();

    int getWidth();

    j h();
}

package androidx.lifecycle;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleOwner;
import defpackage.ds0;
import defpackage.nt;
import defpackage.rt0;
import defpackage.y7;
import java.util.List;

/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements ds0 {
    @Override // defpackage.ds0
    public List<Class<? extends ds0>> dependencies() {
        return nt.g();
    }

    @Override // defpackage.ds0
    public LifecycleOwner create(Context context) {
        rt0.f(context, "context");
        y7 y7VarE = y7.e(context);
        rt0.e(y7VarE, "getInstance(context)");
        if (!y7VarE.g(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml".toString());
        }
        LifecycleDispatcher.init(context);
        ProcessLifecycleOwner.Companion companion = ProcessLifecycleOwner.Companion;
        companion.init$lifecycle_process_release(context);
        return companion.get();
    }
}

package defpackage;

import com.facebook.react.views.debuggingoverlay.DebuggingOverlay;

/* loaded from: classes2.dex */
public final /* synthetic */ class a00 implements Runnable {
    public final /* synthetic */ DebuggingOverlay a;
    public final /* synthetic */ int b;

    public /* synthetic */ a00(DebuggingOverlay debuggingOverlay, int i) {
        this.a = debuggingOverlay;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.lambda$onDraw$0(this.b);
    }
}

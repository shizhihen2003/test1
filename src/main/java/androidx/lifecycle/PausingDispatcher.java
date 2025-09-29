package androidx.lifecycle;

import cn.leancloud.command.BlacklistCommandPacket;
import defpackage.q40;
import defpackage.rt0;
import defpackage.wx;
import defpackage.yx;

/* loaded from: classes.dex */
public final class PausingDispatcher extends yx {
    public final DispatchQueue dispatchQueue = new DispatchQueue();

    @Override // defpackage.yx
    public void dispatch(wx wxVar, Runnable runnable) {
        rt0.f(wxVar, "context");
        rt0.f(runnable, BlacklistCommandPacket.BlacklistCommandOp.BLOCK);
        this.dispatchQueue.dispatchAndEnqueue(wxVar, runnable);
    }

    @Override // defpackage.yx
    public boolean isDispatchNeeded(wx wxVar) {
        rt0.f(wxVar, "context");
        if (q40.c().g().isDispatchNeeded(wxVar)) {
            return true;
        }
        return !this.dispatchQueue.canRun();
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Semaphore;

/* loaded from: classes.dex */
public abstract class et2 {
    public LinkedList a = new LinkedList();
    public final Semaphore b = new Semaphore(0, false);
    public boolean c = true;

    public abstract ArrayList a(int i, boolean z);

    public final ArrayList b(boolean z) throws InterruptedException {
        LinkedList linkedList = this.a;
        ArrayList arrayListA = null;
        if (linkedList != null && linkedList.size() != 0) {
            try {
                this.b.acquire();
            } catch (InterruptedException unused) {
            }
            try {
                if (this.c) {
                    arrayListA = a(1, z);
                }
            } catch (Throwable unused2) {
            }
            this.b.release();
        }
        return arrayListA;
    }

    public final void c() {
        this.c = false;
        this.b.release(100);
    }

    public final synchronized void d(List list, boolean z) {
        try {
            LinkedList linkedList = this.a;
            if (linkedList == null) {
                return;
            }
            if (z) {
                linkedList.clear();
            }
            if (list != null) {
                this.a.addAll(list);
            }
            this.b.release();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void e() {
        LinkedList linkedList = this.a;
        if (linkedList == null) {
            return;
        }
        linkedList.clear();
    }
}

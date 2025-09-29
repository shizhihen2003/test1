package defpackage;

import java.util.ArrayList;
import java.util.Vector;

/* loaded from: classes.dex */
public abstract class q33 extends os2 {
    public volatile boolean b;
    public Vector c;
    public Runnable d;
    public Runnable e;
    public et2 f;
    public ft2 g;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            et2 et2Var;
            Thread threadCurrentThread = Thread.currentThread();
            if (threadCurrentThread != null) {
                threadCurrentThread.setName("TaskRunDownLoad");
            }
            try {
                if (q33.this.c != null) {
                    q33.this.c.add(threadCurrentThread);
                }
                ArrayList arrayListB = null;
                ArrayList arrayListC = null;
                while (q33.this.b && !Thread.interrupted()) {
                    q33 q33Var = q33.this;
                    if (q33Var.a == null) {
                        q33.i(q33Var);
                    } else if (h81.a()) {
                        et2 et2Var2 = q33.this.f;
                        if (et2Var2 != null) {
                            arrayListB = et2Var2.b(false);
                        }
                        if (arrayListB == null || arrayListB.size() != 0) {
                            if (!q33.this.b) {
                                return;
                            }
                            if (arrayListB != null) {
                                if (!q33.this.b) {
                                    return;
                                }
                                q33 q33Var2 = q33.this;
                                if (q33Var2.a != null) {
                                    try {
                                        arrayListC = q33Var2.c(arrayListB);
                                    } catch (c e) {
                                        ut2.j(e, "AsyncServer", "run");
                                    }
                                    if (arrayListC != null && (et2Var = q33.this.f) != null) {
                                        et2Var.d(arrayListC, false);
                                    }
                                }
                            }
                            if (q33.this.b && !Thread.interrupted()) {
                                try {
                                    try {
                                        Thread.sleep(50L);
                                    } catch (Exception e2) {
                                        ut2.j(e2, "AsyncServer", "run");
                                    }
                                } catch (InterruptedException unused) {
                                    Thread.currentThread().interrupt();
                                }
                            }
                        }
                    } else {
                        try {
                            if (!Thread.interrupted()) {
                                Thread.sleep(200L);
                            }
                        } catch (InterruptedException unused2) {
                            Thread.currentThread().interrupt();
                        } catch (Exception e3) {
                            ut2.j(e3, "AsyncServer", "run");
                            Thread.currentThread().interrupt();
                        }
                    }
                }
            } catch (Throwable th) {
                ut2.j(th, "AsyncServer", "run");
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Thread threadCurrentThread = Thread.currentThread();
            if (threadCurrentThread != null) {
                threadCurrentThread.setName("TaskRunCach");
            }
            try {
                if (q33.this.c != null && threadCurrentThread != null) {
                    q33.this.c.add(threadCurrentThread);
                }
                ArrayList arrayListB = null;
                ArrayList arrayListF = null;
                while (q33.this.b && !Thread.interrupted()) {
                    q33 q33Var = q33.this;
                    if (q33Var.a == null) {
                        q33.i(q33Var);
                    } else {
                        et2 et2Var = q33Var.f;
                        if (et2Var != null) {
                            arrayListB = et2Var.b(true);
                        }
                        if (arrayListB == null || arrayListB.size() != 0) {
                            if (!q33.this.b) {
                                return;
                            }
                            try {
                                arrayListF = q33.this.f(arrayListB);
                            } catch (Throwable th) {
                                ut2.j(th, "AsyncServer", "run");
                            }
                            if (arrayListF != null && q33.this.f != null && ut2.l(is2.c)) {
                                q33.this.f.d(arrayListF, false);
                            }
                            if (q33.this.b && !Thread.interrupted()) {
                                try {
                                    Thread.sleep(50L);
                                } catch (InterruptedException unused) {
                                    Thread.currentThread().interrupt();
                                } catch (Throwable th2) {
                                    ut2.j(th2, "AsyncServer", "run");
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th3) {
                ut2.j(th3, "AsyncServer", "run");
            }
        }
    }

    public q33(rs2 rs2Var) {
        super(rs2Var);
        this.b = true;
        this.c = null;
        this.d = new a();
        this.e = new b();
    }

    public static /* synthetic */ boolean i(q33 q33Var) {
        q33Var.b = false;
        return false;
    }

    @Override // defpackage.os2
    public final void b() {
        super.b();
        k();
    }

    public abstract ArrayList c(ArrayList arrayList);

    public final void e() {
        if (this.c == null) {
            this.c = new Vector();
        }
        ft2 ft2Var = new ft2(this.e, this.d);
        this.g = ft2Var;
        ft2Var.a();
    }

    public abstract ArrayList f(ArrayList arrayList);

    public void g() {
        et2 et2Var = this.f;
        if (et2Var != null) {
            et2Var.c();
        }
        k();
        et2 et2Var2 = this.f;
        if (et2Var2 != null) {
            et2Var2.e();
        }
        this.f = null;
        this.e = null;
        this.d = null;
        this.a = null;
    }

    public final void j() {
        if (this.b) {
            return;
        }
        this.b = true;
        if (this.c == null) {
            this.c = new Vector();
        }
        if (this.g == null) {
            ft2 ft2Var = new ft2(this.e, this.d);
            this.g = ft2Var;
            ft2Var.a();
        }
    }

    public final void k() {
        try {
            this.b = false;
            Vector vector = this.c;
            if (vector != null) {
                int size = vector.size();
                for (int i = 0; i < size; i++) {
                    Thread thread = (Thread) this.c.get(0);
                    if (thread != null) {
                        thread.interrupt();
                        this.c.remove(0);
                    }
                }
                this.c = null;
            }
            ft2 ft2Var = this.g;
            if (ft2Var != null) {
                ft2Var.b();
                this.g = null;
            }
        } catch (Throwable th) {
            ut2.j(th, "AsyncServer", "stopThreads");
        }
    }
}

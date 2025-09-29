package defpackage;

import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes2.dex */
public final class be0 implements n12 {
    public final File a;
    public final fe0 b;
    public final Function1 c;
    public final Function1 d;
    public final Function2 e;
    public final int f;

    public static abstract class a extends c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(File file) {
            super(file);
            rt0.f(file, "rootDir");
        }
    }

    public final class b extends u {
        public final ArrayDeque c;

        public final class a extends a {
            public boolean b;
            public File[] c;
            public int d;
            public boolean e;
            public final /* synthetic */ b f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, File file) {
                super(file);
                rt0.f(file, "rootDir");
                this.f = bVar;
            }

            @Override // be0.c
            public File b() {
                if (!this.e && this.c == null) {
                    Function1 function1 = be0.this.c;
                    if (function1 != null && !((Boolean) function1.invoke(a())).booleanValue()) {
                        return null;
                    }
                    File[] fileArrListFiles = a().listFiles();
                    this.c = fileArrListFiles;
                    if (fileArrListFiles == null) {
                        Function2 function2 = be0.this.e;
                        if (function2 != null) {
                            function2.invoke(a(), new i0(a(), null, "Cannot list files in a directory", 2, null));
                        }
                        this.e = true;
                    }
                }
                File[] fileArr = this.c;
                if (fileArr != null) {
                    int i = this.d;
                    rt0.c(fileArr);
                    if (i < fileArr.length) {
                        File[] fileArr2 = this.c;
                        rt0.c(fileArr2);
                        int i2 = this.d;
                        this.d = i2 + 1;
                        return fileArr2[i2];
                    }
                }
                if (!this.b) {
                    this.b = true;
                    return a();
                }
                Function1 function12 = be0.this.d;
                if (function12 != null) {
                    function12.invoke(a());
                }
                return null;
            }
        }

        /* renamed from: be0$b$b, reason: collision with other inner class name */
        public final class C0036b extends c {
            public boolean b;
            public final /* synthetic */ b c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0036b(b bVar, File file) {
                super(file);
                rt0.f(file, "rootFile");
                this.c = bVar;
            }

            @Override // be0.c
            public File b() {
                if (this.b) {
                    return null;
                }
                this.b = true;
                return a();
            }
        }

        public final class c extends a {
            public boolean b;
            public File[] c;
            public int d;
            public final /* synthetic */ b e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(b bVar, File file) {
                super(file);
                rt0.f(file, "rootDir");
                this.e = bVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
            
                if (r0.length == 0) goto L31;
             */
            @Override // be0.c
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.io.File b() {
                /*
                    r10 = this;
                    boolean r0 = r10.b
                    r1 = 0
                    if (r0 != 0) goto L28
                    be0$b r0 = r10.e
                    be0 r0 = defpackage.be0.this
                    kotlin.jvm.functions.Function1 r0 = defpackage.be0.d(r0)
                    if (r0 == 0) goto L20
                    java.io.File r2 = r10.a()
                    java.lang.Object r0 = r0.invoke(r2)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 != 0) goto L20
                    return r1
                L20:
                    r0 = 1
                    r10.b = r0
                    java.io.File r0 = r10.a()
                    return r0
                L28:
                    java.io.File[] r0 = r10.c
                    if (r0 == 0) goto L47
                    int r2 = r10.d
                    defpackage.rt0.c(r0)
                    int r0 = r0.length
                    if (r2 >= r0) goto L35
                    goto L47
                L35:
                    be0$b r0 = r10.e
                    be0 r0 = defpackage.be0.this
                    kotlin.jvm.functions.Function1 r0 = defpackage.be0.f(r0)
                    if (r0 == 0) goto L46
                    java.io.File r2 = r10.a()
                    r0.invoke(r2)
                L46:
                    return r1
                L47:
                    java.io.File[] r0 = r10.c
                    if (r0 != 0) goto L93
                    java.io.File r0 = r10.a()
                    java.io.File[] r0 = r0.listFiles()
                    r10.c = r0
                    if (r0 != 0) goto L77
                    be0$b r0 = r10.e
                    be0 r0 = defpackage.be0.this
                    kotlin.jvm.functions.Function2 r0 = defpackage.be0.e(r0)
                    if (r0 == 0) goto L77
                    java.io.File r2 = r10.a()
                    i0 r9 = new i0
                    java.io.File r4 = r10.a()
                    r5 = 0
                    java.lang.String r6 = "Cannot list files in a directory"
                    r7 = 2
                    r8 = 0
                    r3 = r9
                    r3.<init>(r4, r5, r6, r7, r8)
                    r0.invoke(r2, r9)
                L77:
                    java.io.File[] r0 = r10.c
                    if (r0 == 0) goto L81
                    defpackage.rt0.c(r0)
                    int r0 = r0.length
                    if (r0 != 0) goto L93
                L81:
                    be0$b r0 = r10.e
                    be0 r0 = defpackage.be0.this
                    kotlin.jvm.functions.Function1 r0 = defpackage.be0.f(r0)
                    if (r0 == 0) goto L92
                    java.io.File r2 = r10.a()
                    r0.invoke(r2)
                L92:
                    return r1
                L93:
                    java.io.File[] r0 = r10.c
                    defpackage.rt0.c(r0)
                    int r1 = r10.d
                    int r2 = r1 + 1
                    r10.d = r2
                    r0 = r0[r1]
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: be0.b.c.b():java.io.File");
            }
        }

        public /* synthetic */ class d {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[fe0.values().length];
                try {
                    iArr[fe0.a.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[fe0.b.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        public b() {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.c = arrayDeque;
            if (be0.this.a.isDirectory()) {
                arrayDeque.push(e(be0.this.a));
            } else if (be0.this.a.isFile()) {
                arrayDeque.push(new C0036b(this, be0.this.a));
            } else {
                b();
            }
        }

        @Override // defpackage.u
        public void a() {
            File fileF = f();
            if (fileF != null) {
                c(fileF);
            } else {
                b();
            }
        }

        public final a e(File file) {
            int i = d.a[be0.this.b.ordinal()];
            if (i == 1) {
                return new c(this, file);
            }
            if (i == 2) {
                return new a(this, file);
            }
            throw new ne1();
        }

        public final File f() {
            File fileB;
            while (true) {
                c cVar = (c) this.c.peek();
                if (cVar == null) {
                    return null;
                }
                fileB = cVar.b();
                if (fileB == null) {
                    this.c.pop();
                } else {
                    if (rt0.a(fileB, cVar.a()) || !fileB.isDirectory() || this.c.size() >= be0.this.f) {
                        break;
                    }
                    this.c.push(e(fileB));
                }
            }
            return fileB;
        }
    }

    public static abstract class c {
        public final File a;

        public c(File file) {
            rt0.f(file, "root");
            this.a = file;
        }

        public final File a() {
            return this.a;
        }

        public abstract File b();
    }

    public be0(File file, fe0 fe0Var, Function1 function1, Function1 function12, Function2 function2, int i) {
        this.a = file;
        this.b = fe0Var;
        this.c = function1;
        this.d = function12;
        this.e = function2;
        this.f = i;
    }

    @Override // defpackage.n12
    public Iterator iterator() {
        return new b();
    }

    public /* synthetic */ be0(File file, fe0 fe0Var, Function1 function1, Function1 function12, Function2 function2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i2 & 2) != 0 ? fe0.a : fe0Var, function1, function12, function2, (i2 & 32) != 0 ? Integer.MAX_VALUE : i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public be0(File file, fe0 fe0Var) {
        this(file, fe0Var, null, null, null, 0, 32, null);
        rt0.f(file, "start");
        rt0.f(fe0Var, "direction");
    }
}

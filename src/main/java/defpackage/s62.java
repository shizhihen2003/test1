package defpackage;

/* loaded from: classes2.dex */
public final class s62 extends c0 implements pc1, ze0 {
    private volatile /* synthetic */ Object _state;
    public int d;

    public static final class a extends hx {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public /* synthetic */ Object f;
        public int i;

        public a(fx fxVar) {
            super(fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) {
            this.f = obj;
            this.i |= Integer.MIN_VALUE;
            return s62.this.a(null, this);
        }
    }

    public s62(Object obj) {
        this._state = obj;
    }

    /* JADX WARN: Path cross not found for [B:33:0x0098, B:35:0x009e], limit reached: 48 */
    /* JADX WARN: Path cross not found for [B:35:0x009e, B:33:0x0098], limit reached: 48 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0093 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0093, B:33:0x0098, B:43:0x00b9, B:45:0x00bf, B:35:0x009e, B:39:0x00a5, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0098 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0093, B:33:0x0098, B:43:0x00b9, B:45:0x00bf, B:35:0x009e, B:39:0x00a5, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bf A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0093, B:33:0x0098, B:43:0x00b9, B:45:0x00bf, B:35:0x009e, B:39:0x00a5, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00bd -> B:29:0x008f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00cf -> B:29:0x008f). Please report as a decompilation issue!!! */
    @Override // defpackage.r32, defpackage.ze0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(defpackage.af0 r11, defpackage.fx r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s62.a(af0, fx):java.lang.Object");
    }

    @Override // defpackage.af0
    public Object emit(Object obj, fx fxVar) {
        setValue(obj);
        return pi2.a;
    }

    @Override // defpackage.c0
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public u62 c() {
        return new u62();
    }

    @Override // defpackage.c0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public u62[] d(int i) {
        return new u62[i];
    }

    public final boolean i(Object obj, Object obj2) {
        int i;
        e0[] e0VarArrF;
        f();
        synchronized (this) {
            Object obj3 = this._state;
            if (obj != null && !rt0.a(obj3, obj)) {
                return false;
            }
            if (rt0.a(obj3, obj2)) {
                return true;
            }
            this._state = obj2;
            int i2 = this.d;
            if ((i2 & 1) != 0) {
                this.d = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.d = i3;
            e0[] e0VarArrF2 = f();
            pi2 pi2Var = pi2.a;
            while (true) {
                u62[] u62VarArr = (u62[]) e0VarArrF2;
                if (u62VarArr != null) {
                    for (u62 u62Var : u62VarArr) {
                        if (u62Var != null) {
                            u62Var.f();
                        }
                    }
                }
                synchronized (this) {
                    i = this.d;
                    if (i == i3) {
                        this.d = i3 + 1;
                        return true;
                    }
                    e0VarArrF = f();
                    pi2 pi2Var2 = pi2.a;
                }
                e0VarArrF2 = e0VarArrF;
                i3 = i;
            }
        }
    }

    @Override // defpackage.pc1
    public void setValue(Object obj) {
        if (obj == null) {
            obj = rf1.a;
        }
        i(null, obj);
    }
}

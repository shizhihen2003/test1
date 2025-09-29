package defpackage;

import java.util.Random;

/* loaded from: classes2.dex */
public final class tb0 extends y {
    public final a c = new a();

    public static final class a extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // defpackage.y
    public Random f() {
        Object obj = this.c.get();
        rt0.e(obj, "get(...)");
        return (Random) obj;
    }
}

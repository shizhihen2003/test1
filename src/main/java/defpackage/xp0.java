package defpackage;

/* loaded from: classes2.dex */
public abstract class xp0 {

    public static class b extends xp0 {
        public b() {
        }

        @Override // defpackage.xp0
        public String b(String str) {
            return str;
        }
    }

    public static xp0 a() {
        return new b();
    }

    public abstract String b(String str);
}

package defpackage;

/* loaded from: classes.dex */
public abstract class lu2 {
    public static volatile boolean a = false;

    public static synchronized void a() {
        if (!a) {
            mu2.b().g("regeo", new ou2("/geocode/regeo"));
            mu2.b().g("placeAround", new ou2("/place/around"));
            mu2.b().g("placeText", new nu2("/place/text"));
            mu2.b().g("geo", new nu2("/geocode/geo"));
            a = true;
        }
    }
}

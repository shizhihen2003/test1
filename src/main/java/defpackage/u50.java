package defpackage;

/* loaded from: classes2.dex */
public class u50 extends xm0 {
    public final a c;
    public final Class d;

    public enum a {
        connected,
        disconnected,
        lost
    }

    public u50(a aVar, Class cls) {
        super("event.service.connect.changed");
        this.c = aVar;
        this.d = cls;
    }
}

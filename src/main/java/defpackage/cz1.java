package defpackage;

/* loaded from: classes.dex */
public enum cz1 {
    DEFAULT(32),
    AVOID_CONGESTION(33),
    HIGHWAY_PRIORITY(34),
    AVOID_HIGHWAY(35),
    LESS_CHARGE(36),
    ROAD_PRIORITY(37),
    SPEED_PRIORITY(38),
    AVOID_CONGESTION_HIGHWAY_PRIORITY(39),
    AVOID_CONGESTION_AVOID_HIGHWAY(40),
    AVOID_CONGESTION_LESS_CHARGE(41),
    LESS_CHARGE_AVOID_HIGHWAY(42),
    AVOID_CONGESTION_LESS_CHARGE_AVOID_HIGHWAY(43),
    AVOID_CONGESTION_ROAD_PRIORITY(44),
    AVOID_CONGESTION_SPEED_PRIORITY(45);

    public int a;

    cz1(int i) {
        this.a = i;
    }

    public static cz1 a(int i) {
        return values()[i - 32];
    }

    public final int b() {
        return this.a;
    }
}

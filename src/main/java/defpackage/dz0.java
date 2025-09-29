package defpackage;

/* loaded from: classes2.dex */
public abstract class dz0 {
    public static final Class a(fz0 fz0Var) {
        rt0.f(fz0Var, "<this>");
        Class clsD = ((is) fz0Var).d();
        rt0.d(clsD, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return clsD;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final Class b(fz0 fz0Var) {
        rt0.f(fz0Var, "<this>");
        Class clsD = ((is) fz0Var).d();
        if (!clsD.isPrimitive()) {
            rt0.d(clsD, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
            return clsD;
        }
        String name = clsD.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    clsD = Double.class;
                    break;
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    clsD = Integer.class;
                    break;
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    clsD = Byte.class;
                    break;
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    clsD = Character.class;
                    break;
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    clsD = Long.class;
                    break;
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    clsD = Void.class;
                    break;
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    clsD = Boolean.class;
                    break;
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    clsD = Float.class;
                    break;
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    clsD = Short.class;
                    break;
                }
                break;
        }
        rt0.d(clsD, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return clsD;
    }

    public static final fz0 c(Class cls) {
        rt0.f(cls, "<this>");
        return vv1.b(cls);
    }
}

package defpackage;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes2.dex */
public final class n90 implements Serializable {
    public static final a b = new a(null);
    private static final long serialVersionUID = 0;
    public final Class a;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public n90(Enum[] enumArr) {
        rt0.f(enumArr, "entries");
        Class<?> componentType = enumArr.getClass().getComponentType();
        rt0.c(componentType);
        this.a = componentType;
    }

    private final Object readResolve() {
        Object[] enumConstants = this.a.getEnumConstants();
        rt0.e(enumConstants, "getEnumConstants(...)");
        return l90.a((Enum[]) enumConstants);
    }
}

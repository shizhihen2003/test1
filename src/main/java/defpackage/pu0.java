package defpackage;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface pu0 {
    String[] alternateNames() default {};

    String defaultValue() default "";

    boolean deserialize() default true;

    Class deserializeUsing() default Void.class;

    String format() default "";

    boolean jsonDirect() default false;

    String label() default "";

    String name() default "";

    int ordinal() default 0;

    cc0[] parseFeatures() default {};

    boolean serialize() default true;

    Class serializeUsing() default Void.class;

    d22[] serialzeFeatures() default {};

    boolean unwrapped() default false;
}

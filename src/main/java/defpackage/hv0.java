package defpackage;

import defpackage.wj1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface hv0 {
    boolean alphabetic() default true;

    boolean asm() default true;

    Class autoTypeCheckHandler() default wj1.a.class;

    Class builder() default Void.class;

    Class deserializer() default Void.class;

    String[] ignores() default {};

    String[] includes() default {};

    Class mappingTo() default Void.class;

    rq1 naming() default rq1.NeverUseThisValueExceptDefaultValue;

    String[] orders() default {};

    cc0[] parseFeatures() default {};

    Class[] seeAlso() default {};

    boolean serializeEnumAsJavaBean() default false;

    Class serializer() default Void.class;

    d22[] serialzeFeatures() default {};

    Class[] serialzeFilters() default {};

    String typeKey() default "";

    String typeName() default "";
}

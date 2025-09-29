package com.facebook.imagepipeline.common;

import defpackage.u01;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class BytesRange$Companion$headerParsingRegEx$2 extends u01 implements Function0<Pattern> {
    public static final BytesRange$Companion$headerParsingRegEx$2 INSTANCE = new BytesRange$Companion$headerParsingRegEx$2();

    public BytesRange$Companion$headerParsingRegEx$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Pattern invoke() {
        return Pattern.compile("[-/ ]");
    }
}

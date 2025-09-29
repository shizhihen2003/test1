package org.apache.commons.codec.language.bm;

/* JADX WARN: Classes with same name are omitted:
  classes2.dex
 */
/* loaded from: target20240506160345.apk.1:lib/commons-codec-1.8.jar:org/apache/commons/codec/language/bm/NameType.class */
public enum NameType {
    ASHKENAZI("ash"),
    GENERIC("gen"),
    SEPHARDIC("sep");

    private final String name;

    NameType(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }
}

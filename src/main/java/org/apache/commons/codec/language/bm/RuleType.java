package org.apache.commons.codec.language.bm;

/* JADX WARN: Classes with same name are omitted:
  classes2.dex
 */
/* loaded from: target20240506160345.apk.1:lib/commons-codec-1.8.jar:org/apache/commons/codec/language/bm/RuleType.class */
public enum RuleType {
    APPROX("approx"),
    EXACT("exact"),
    RULES("rules");

    private final String name;

    RuleType(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }
}

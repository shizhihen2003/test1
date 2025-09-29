package com.hyphenate.chat;

/* loaded from: classes2.dex */
public enum EMLiveLayoutStyle {
    CUSTOM("CUSTOM", 1),
    DEMO("DEMO", 2),
    GRID("GRID", 3);

    private int desc;
    private String value;

    EMLiveLayoutStyle(String str, int i) {
        this.value = str;
        this.desc = i;
    }

    public int getDesc() {
        return this.desc;
    }

    public String getValue() {
        return this.value;
    }

    public void setDesc(int i) {
        this.desc = i;
    }

    public void setValue(String str) {
        this.value = str;
    }
}

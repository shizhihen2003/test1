package com.facebook.react.views.text;

/* loaded from: classes2.dex */
public interface EffectiveTextAttributeProvider extends BasicTextAttributeProvider {
    int getEffectiveFontSize();

    float getEffectiveLetterSpacing();

    float getEffectiveLineHeight();

    TextTransform getTextTransform();
}

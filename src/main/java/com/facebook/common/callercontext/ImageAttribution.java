package com.facebook.common.callercontext;

import com.facebook.infer.annotation.Nullsafe;

@Nullsafe(Nullsafe.Mode.LOCAL)
/* loaded from: classes.dex */
public interface ImageAttribution {
    String getCallingClassName();

    ContextChain getContextChain();
}

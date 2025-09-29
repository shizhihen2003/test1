package com.cofbro.hymvvmutils.base;

import com.cofbro.hymvvmutils.lean.LeanCloudUtils;
import defpackage.u01;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class BaseRepository$leanCloudUtils$2 extends u01 implements Function0<LeanCloudUtils> {
    public static final BaseRepository$leanCloudUtils$2 INSTANCE = new BaseRepository$leanCloudUtils$2();

    public BaseRepository$leanCloudUtils$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final LeanCloudUtils invoke() {
        return new LeanCloudUtils();
    }
}

package com.facebook.imagepipeline.core;

import com.facebook.imagepipeline.core.ImagePipelineExperiments;
import defpackage.pi2;
import defpackage.u01;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class ImagePipelineExperiments$Builder$setExperimentalThreadHandoffQueueEnabled$1 extends u01 implements Function0<pi2> {
    final /* synthetic */ boolean $experimentalThreadHandoffQueueEnabled;
    final /* synthetic */ ImagePipelineExperiments.Builder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagePipelineExperiments$Builder$setExperimentalThreadHandoffQueueEnabled$1(ImagePipelineExperiments.Builder builder, boolean z) {
        super(0);
        this.this$0 = builder;
        this.$experimentalThreadHandoffQueueEnabled = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ pi2 invoke() {
        invoke2();
        return pi2.a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.this$0.experimentalThreadHandoffQueueEnabled = this.$experimentalThreadHandoffQueueEnabled;
    }
}

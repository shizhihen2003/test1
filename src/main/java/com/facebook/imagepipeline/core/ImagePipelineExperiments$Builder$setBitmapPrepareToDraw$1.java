package com.facebook.imagepipeline.core;

import com.facebook.imagepipeline.core.ImagePipelineExperiments;
import defpackage.pi2;
import defpackage.u01;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class ImagePipelineExperiments$Builder$setBitmapPrepareToDraw$1 extends u01 implements Function0<pi2> {
    final /* synthetic */ int $maxBitmapSizeBytes;
    final /* synthetic */ int $minBitmapSizeBytes;
    final /* synthetic */ boolean $preparePrefetch;
    final /* synthetic */ boolean $useBitmapPrepareToDraw;
    final /* synthetic */ ImagePipelineExperiments.Builder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagePipelineExperiments$Builder$setBitmapPrepareToDraw$1(ImagePipelineExperiments.Builder builder, boolean z, int i, int i2, boolean z2) {
        super(0);
        this.this$0 = builder;
        this.$useBitmapPrepareToDraw = z;
        this.$minBitmapSizeBytes = i;
        this.$maxBitmapSizeBytes = i2;
        this.$preparePrefetch = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ pi2 invoke() {
        invoke2();
        return pi2.a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ImagePipelineExperiments.Builder builder = this.this$0;
        builder.useBitmapPrepareToDraw = this.$useBitmapPrepareToDraw;
        builder.bitmapPrepareToDrawMinSizeBytes = this.$minBitmapSizeBytes;
        builder.bitmapPrepareToDrawMaxSizeBytes = this.$maxBitmapSizeBytes;
        builder.bitmapPrepareToDrawForPrefetch = this.$preparePrefetch;
    }
}

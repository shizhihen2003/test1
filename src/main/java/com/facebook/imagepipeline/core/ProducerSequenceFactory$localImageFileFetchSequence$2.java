package com.facebook.imagepipeline.core;

import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.producers.LocalFileFetchProducer;
import com.facebook.imagepipeline.producers.Producer;
import defpackage.rt0;
import defpackage.u01;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class ProducerSequenceFactory$localImageFileFetchSequence$2 extends u01 implements Function0<Producer<CloseableReference<CloseableImage>>> {
    final /* synthetic */ ProducerSequenceFactory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProducerSequenceFactory$localImageFileFetchSequence$2(ProducerSequenceFactory producerSequenceFactory) {
        super(0);
        this.this$0 = producerSequenceFactory;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Producer<CloseableReference<CloseableImage>> invoke() {
        LocalFileFetchProducer localFileFetchProducerNewLocalFileFetchProducer = this.this$0.producerFactory.newLocalFileFetchProducer();
        rt0.e(localFileFetchProducerNewLocalFileFetchProducer, "producerFactory.newLocalFileFetchProducer()");
        return this.this$0.newBitmapCacheGetToLocalTransformSequence(localFileFetchProducerNewLocalFileFetchProducer);
    }
}

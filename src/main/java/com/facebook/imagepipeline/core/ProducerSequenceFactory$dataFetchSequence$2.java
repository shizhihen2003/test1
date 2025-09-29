package com.facebook.imagepipeline.core;

import com.facebook.common.references.CloseableReference;
import com.facebook.common.webp.WebpSupportStatus;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.producers.AddImageTransformMetaDataProducer;
import com.facebook.imagepipeline.producers.Producer;
import com.facebook.imagepipeline.producers.ResizeAndRotateProducer;
import defpackage.rt0;
import defpackage.u01;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class ProducerSequenceFactory$dataFetchSequence$2 extends u01 implements Function0<Producer<CloseableReference<CloseableImage>>> {
    final /* synthetic */ ProducerSequenceFactory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProducerSequenceFactory$dataFetchSequence$2(ProducerSequenceFactory producerSequenceFactory) {
        super(0);
        this.this$0 = producerSequenceFactory;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Producer<CloseableReference<CloseableImage>> invoke() {
        Producer<EncodedImage> producerNewDataFetchProducer = this.this$0.producerFactory.newDataFetchProducer();
        rt0.e(producerNewDataFetchProducer, "producerFactory.newDataFetchProducer()");
        if (WebpSupportStatus.sIsWebpSupportRequired && (!this.this$0.webpSupportEnabled || WebpSupportStatus.sWebpBitmapFactory == null)) {
            producerNewDataFetchProducer = this.this$0.producerFactory.newWebpTranscodeProducer(producerNewDataFetchProducer);
            rt0.e(producerNewDataFetchProducer, "producerFactory.newWebpT…deProducer(inputProducer)");
        }
        AddImageTransformMetaDataProducer addImageTransformMetaDataProducerNewAddImageTransformMetaDataProducer = ProducerFactory.newAddImageTransformMetaDataProducer(producerNewDataFetchProducer);
        rt0.e(addImageTransformMetaDataProducerNewAddImageTransformMetaDataProducer, "newAddImageTransformMeta…taProducer(inputProducer)");
        ResizeAndRotateProducer resizeAndRotateProducerNewResizeAndRotateProducer = this.this$0.producerFactory.newResizeAndRotateProducer(addImageTransformMetaDataProducerNewAddImageTransformMetaDataProducer, true, this.this$0.imageTranscoderFactory);
        rt0.e(resizeAndRotateProducerNewResizeAndRotateProducer, "producerFactory.newResiz…, imageTranscoderFactory)");
        return this.this$0.newBitmapCacheGetToDecodeSequence(resizeAndRotateProducerNewResizeAndRotateProducer);
    }
}

package com.facebook.imagepipeline.core;

import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.producers.LocalContentUriFetchProducer;
import com.facebook.imagepipeline.producers.LocalContentUriThumbnailFetchProducer;
import com.facebook.imagepipeline.producers.LocalExifThumbnailProducer;
import com.facebook.imagepipeline.producers.Producer;
import com.facebook.imagepipeline.producers.ThumbnailProducer;
import defpackage.rt0;
import defpackage.u01;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class ProducerSequenceFactory$localContentUriFetchSequence$2 extends u01 implements Function0<Producer<CloseableReference<CloseableImage>>> {
    final /* synthetic */ ProducerSequenceFactory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProducerSequenceFactory$localContentUriFetchSequence$2(ProducerSequenceFactory producerSequenceFactory) {
        super(0);
        this.this$0 = producerSequenceFactory;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Producer<CloseableReference<CloseableImage>> invoke() {
        LocalContentUriFetchProducer localContentUriFetchProducerNewLocalContentUriFetchProducer = this.this$0.producerFactory.newLocalContentUriFetchProducer();
        rt0.e(localContentUriFetchProducerNewLocalContentUriFetchProducer, "producerFactory.newLocalContentUriFetchProducer()");
        LocalContentUriThumbnailFetchProducer localContentUriThumbnailFetchProducerNewLocalContentUriThumbnailFetchProducer = this.this$0.producerFactory.newLocalContentUriThumbnailFetchProducer();
        rt0.e(localContentUriThumbnailFetchProducerNewLocalContentUriThumbnailFetchProducer, "producerFactory.newLocal…iThumbnailFetchProducer()");
        LocalExifThumbnailProducer localExifThumbnailProducerNewLocalExifThumbnailProducer = this.this$0.producerFactory.newLocalExifThumbnailProducer();
        rt0.e(localExifThumbnailProducerNewLocalExifThumbnailProducer, "producerFactory.newLocalExifThumbnailProducer()");
        return this.this$0.newBitmapCacheGetToLocalTransformSequence(localContentUriFetchProducerNewLocalContentUriFetchProducer, new ThumbnailProducer[]{localContentUriThumbnailFetchProducerNewLocalContentUriThumbnailFetchProducer, localExifThumbnailProducerNewLocalExifThumbnailProducer});
    }
}

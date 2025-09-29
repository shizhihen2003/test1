package com.facebook.imagepipeline.core;

import android.os.Build;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.producers.LocalThumbnailBitmapProducer;
import com.facebook.imagepipeline.producers.Producer;
import defpackage.rt0;
import defpackage.u01;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class ProducerSequenceFactory$localContentUriThumbnailFetchSequence$2 extends u01 implements Function0<Producer<CloseableReference<CloseableImage>>> {
    final /* synthetic */ ProducerSequenceFactory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProducerSequenceFactory$localContentUriThumbnailFetchSequence$2(ProducerSequenceFactory producerSequenceFactory) {
        super(0);
        this.this$0 = producerSequenceFactory;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Producer<CloseableReference<CloseableImage>> invoke() throws Throwable {
        if (Build.VERSION.SDK_INT < 29) {
            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
        }
        ProducerSequenceFactory producerSequenceFactory = this.this$0;
        LocalThumbnailBitmapProducer localThumbnailBitmapProducerNewLocalThumbnailBitmapProducer = producerSequenceFactory.producerFactory.newLocalThumbnailBitmapProducer();
        rt0.e(localThumbnailBitmapProducerNewLocalThumbnailBitmapProducer, "producerFactory.newLocalThumbnailBitmapProducer()");
        return producerSequenceFactory.newBitmapCacheGetToBitmapCacheSequence(localThumbnailBitmapProducerNewLocalThumbnailBitmapProducer);
    }
}

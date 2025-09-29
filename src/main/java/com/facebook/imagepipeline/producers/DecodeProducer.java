package com.facebook.imagepipeline.producers;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.internal.Supplier;
import com.facebook.common.logging.FLog;
import com.facebook.common.memory.ByteArrayPool;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.util.ExceptionWithNoStacktrace;
import com.facebook.common.util.UriUtil;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.core.CloseableReferenceFactory;
import com.facebook.imagepipeline.decoder.DecodeException;
import com.facebook.imagepipeline.decoder.ImageDecoder;
import com.facebook.imagepipeline.decoder.ProgressiveJpegConfig;
import com.facebook.imagepipeline.decoder.ProgressiveJpegParser;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.facebook.imagepipeline.image.QualityInfo;
import com.facebook.imagepipeline.producers.DecodeProducer;
import com.facebook.imagepipeline.producers.JobScheduler;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import com.facebook.imagepipeline.transcoder.DownsampleUtil;
import com.facebook.imageutils.BitmapUtil;
import defpackage.pi2;
import defpackage.rt0;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes.dex */
public final class DecodeProducer implements Producer<CloseableReference<CloseableImage>> {
    public static final Companion Companion = new Companion(null);
    private static final int DECODE_EXCEPTION_MESSAGE_NUM_HEADER_BYTES = 10;
    public static final String ENCODED_IMAGE_SIZE = "encodedImageSize";
    public static final String EXTRA_BITMAP_BYTES = "byteCount";
    public static final String EXTRA_BITMAP_SIZE = "bitmapSize";
    public static final String EXTRA_HAS_GOOD_QUALITY = "hasGoodQuality";
    public static final String EXTRA_IMAGE_FORMAT_NAME = "imageFormat";
    public static final String EXTRA_IS_FINAL = "isFinal";
    private static final int MAX_BITMAP_SIZE = 104857600;
    public static final String NON_FATAL_DECODE_ERROR = "non_fatal_decode_error";
    public static final String PRODUCER_NAME = "DecodeProducer";
    public static final String REQUESTED_IMAGE_SIZE = "requestedImageSize";
    public static final String SAMPLE_SIZE = "sampleSize";
    private final ByteArrayPool byteArrayPool;
    private final CloseableReferenceFactory closeableReferenceFactory;
    private final boolean decodeCancellationEnabled;
    private final boolean downsampleEnabled;
    private final boolean downsampleEnabledForNetwork;
    private final Executor executor;
    private final ImageDecoder imageDecoder;
    private final Producer<EncodedImage> inputProducer;
    private final int maxBitmapSize;
    private final ProgressiveJpegConfig progressiveJpegConfig;
    private final Runnable reclaimMemoryRunnable;
    private final Supplier<Boolean> recoverFromDecoderOOM;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final class LocalImagesProgressiveDecoder extends ProgressiveDecoder {
        final /* synthetic */ DecodeProducer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LocalImagesProgressiveDecoder(DecodeProducer decodeProducer, Consumer<CloseableReference<CloseableImage>> consumer, ProducerContext producerContext, boolean z, int i) {
            super(decodeProducer, consumer, producerContext, z, i);
            rt0.f(consumer, "consumer");
            rt0.f(producerContext, "producerContext");
            this.this$0 = decodeProducer;
        }

        @Override // com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder
        public int getIntermediateImageEndOffset(EncodedImage encodedImage) {
            rt0.f(encodedImage, "encodedImage");
            return encodedImage.getSize();
        }

        @Override // com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder
        public QualityInfo getQualityInfo() {
            QualityInfo qualityInfoOf = ImmutableQualityInfo.of(0, false, false);
            rt0.e(qualityInfoOf, "of(0, false, false)");
            return qualityInfoOf;
        }

        @Override // com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder
        public synchronized boolean updateDecodeJob(EncodedImage encodedImage, int i) {
            return BaseConsumer.isNotLast(i) ? false : super.updateDecodeJob(encodedImage, i);
        }
    }

    public final class NetworkImagesProgressiveDecoder extends ProgressiveDecoder {
        private final ProgressiveJpegConfig progressiveJpegConfig;
        private final ProgressiveJpegParser progressiveJpegParser;
        final /* synthetic */ DecodeProducer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NetworkImagesProgressiveDecoder(DecodeProducer decodeProducer, Consumer<CloseableReference<CloseableImage>> consumer, ProducerContext producerContext, ProgressiveJpegParser progressiveJpegParser, ProgressiveJpegConfig progressiveJpegConfig, boolean z, int i) {
            super(decodeProducer, consumer, producerContext, z, i);
            rt0.f(consumer, "consumer");
            rt0.f(producerContext, "producerContext");
            rt0.f(progressiveJpegParser, "progressiveJpegParser");
            rt0.f(progressiveJpegConfig, "progressiveJpegConfig");
            this.this$0 = decodeProducer;
            this.progressiveJpegParser = progressiveJpegParser;
            this.progressiveJpegConfig = progressiveJpegConfig;
            setLastScheduledScanNumber(0);
        }

        @Override // com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder
        public int getIntermediateImageEndOffset(EncodedImage encodedImage) {
            rt0.f(encodedImage, "encodedImage");
            return this.progressiveJpegParser.getBestScanEndOffset();
        }

        public final ProgressiveJpegConfig getProgressiveJpegConfig() {
            return this.progressiveJpegConfig;
        }

        public final ProgressiveJpegParser getProgressiveJpegParser() {
            return this.progressiveJpegParser;
        }

        @Override // com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder
        public QualityInfo getQualityInfo() {
            QualityInfo qualityInfo = this.progressiveJpegConfig.getQualityInfo(this.progressiveJpegParser.getBestScanNumber());
            rt0.e(qualityInfo, "progressiveJpegConfig.ge…pegParser.bestScanNumber)");
            return qualityInfo;
        }

        @Override // com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder
        public synchronized boolean updateDecodeJob(EncodedImage encodedImage, int i) {
            if (encodedImage == null) {
                return false;
            }
            try {
                boolean zUpdateDecodeJob = super.updateDecodeJob(encodedImage, i);
                if (BaseConsumer.isNotLast(i) || BaseConsumer.statusHasFlag(i, 8)) {
                    if (!BaseConsumer.statusHasFlag(i, 4) && EncodedImage.isValid(encodedImage) && encodedImage.getImageFormat() == DefaultImageFormats.JPEG) {
                        if (!this.progressiveJpegParser.parseMoreData(encodedImage)) {
                            return false;
                        }
                        int bestScanNumber = this.progressiveJpegParser.getBestScanNumber();
                        if (bestScanNumber <= getLastScheduledScanNumber()) {
                            return false;
                        }
                        if (bestScanNumber < this.progressiveJpegConfig.getNextScanNumberToDecode(getLastScheduledScanNumber()) && !this.progressiveJpegParser.isEndMarkerRead()) {
                            return false;
                        }
                        setLastScheduledScanNumber(bestScanNumber);
                    }
                }
                return zUpdateDecodeJob;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract class ProgressiveDecoder extends DelegatingConsumer<EncodedImage, CloseableReference<CloseableImage>> {
        private final String TAG;
        private final ImageDecodeOptions imageDecodeOptions;
        private boolean isFinished;
        private final JobScheduler jobScheduler;
        private int lastScheduledScanNumber;
        private final ProducerContext producerContext;
        private final ProducerListener2 producerListener;
        final /* synthetic */ DecodeProducer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProgressiveDecoder(final DecodeProducer decodeProducer, Consumer<CloseableReference<CloseableImage>> consumer, ProducerContext producerContext, final boolean z, final int i) {
            super(consumer);
            rt0.f(consumer, "consumer");
            rt0.f(producerContext, "producerContext");
            this.this$0 = decodeProducer;
            this.producerContext = producerContext;
            this.TAG = "ProgressiveDecoder";
            this.producerListener = producerContext.getProducerListener();
            ImageDecodeOptions imageDecodeOptions = producerContext.getImageRequest().getImageDecodeOptions();
            rt0.e(imageDecodeOptions, "producerContext.imageRequest.imageDecodeOptions");
            this.imageDecodeOptions = imageDecodeOptions;
            this.jobScheduler = new JobScheduler(decodeProducer.getExecutor(), new JobScheduler.JobRunnable() { // from class: com.facebook.imagepipeline.producers.a
                @Override // com.facebook.imagepipeline.producers.JobScheduler.JobRunnable
                public final void run(EncodedImage encodedImage, int i2) {
                    DecodeProducer.ProgressiveDecoder._init_$lambda$2(this.a, decodeProducer, i, encodedImage, i2);
                }
            }, imageDecodeOptions.minDecodeIntervalMs);
            producerContext.addCallbacks(new BaseProducerContextCallbacks() { // from class: com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder.1
                @Override // com.facebook.imagepipeline.producers.BaseProducerContextCallbacks, com.facebook.imagepipeline.producers.ProducerContextCallbacks
                public void onCancellationRequested() {
                    if (z) {
                        ProgressiveDecoder.this.handleCancellation();
                    }
                }

                @Override // com.facebook.imagepipeline.producers.BaseProducerContextCallbacks, com.facebook.imagepipeline.producers.ProducerContextCallbacks
                public void onIsIntermediateResultExpectedChanged() {
                    if (ProgressiveDecoder.this.producerContext.isIntermediateResultExpected()) {
                        ProgressiveDecoder.this.jobScheduler.scheduleJob();
                    }
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$2(ProgressiveDecoder progressiveDecoder, DecodeProducer decodeProducer, int i, EncodedImage encodedImage, int i2) {
            rt0.f(progressiveDecoder, "this$0");
            rt0.f(decodeProducer, "this$1");
            if (encodedImage != null) {
                ImageRequest imageRequest = progressiveDecoder.producerContext.getImageRequest();
                progressiveDecoder.producerContext.putExtra("image_format", encodedImage.getImageFormat().getName());
                Uri sourceUri = imageRequest.getSourceUri();
                encodedImage.setSource(sourceUri != null ? sourceUri.toString() : null);
                if ((decodeProducer.getDownsampleEnabled() || !BaseConsumer.statusHasFlag(i2, 16)) && (decodeProducer.getDownsampleEnabledForNetwork() || !UriUtil.isNetworkUri(imageRequest.getSourceUri()))) {
                    RotationOptions rotationOptions = imageRequest.getRotationOptions();
                    rt0.e(rotationOptions, "request.rotationOptions");
                    encodedImage.setSampleSize(DownsampleUtil.determineSampleSize(rotationOptions, imageRequest.getResizeOptions(), encodedImage, i));
                }
                if (progressiveDecoder.producerContext.getImagePipelineConfig().getExperiments().getDownsampleIfLargeBitmap()) {
                    progressiveDecoder.maybeIncreaseSampleSize(encodedImage);
                }
                progressiveDecoder.doDecode(encodedImage, i2, progressiveDecoder.lastScheduledScanNumber);
            }
        }

        private final void doDecode(EncodedImage encodedImage, int i, int i2) {
            String string;
            String str;
            CloseableImage closeableImage;
            String name;
            int i3 = i;
            if ((encodedImage.getImageFormat() == DefaultImageFormats.JPEG || !BaseConsumer.isNotLast(i)) && !this.isFinished && EncodedImage.isValid(encodedImage)) {
                ImageFormat imageFormat = encodedImage.getImageFormat();
                String str2 = (imageFormat == null || (name = imageFormat.getName()) == null) ? "unknown" : name;
                StringBuilder sb = new StringBuilder();
                sb.append(encodedImage.getWidth());
                sb.append('x');
                sb.append(encodedImage.getHeight());
                String string2 = sb.toString();
                String strValueOf = String.valueOf(encodedImage.getSampleSize());
                boolean zIsLast = BaseConsumer.isLast(i);
                boolean z = zIsLast && !BaseConsumer.statusHasFlag(i3, 8);
                boolean zStatusHasFlag = BaseConsumer.statusHasFlag(i3, 4);
                ResizeOptions resizeOptions = this.producerContext.getImageRequest().getResizeOptions();
                if (resizeOptions != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(resizeOptions.width);
                    sb2.append('x');
                    sb2.append(resizeOptions.height);
                    string = sb2.toString();
                } else {
                    string = "unknown";
                }
                try {
                    long queuedTime = this.jobScheduler.getQueuedTime();
                    String string3 = this.producerContext.getImageRequest().getSourceUri().toString();
                    rt0.e(string3, "producerContext.imageRequest.sourceUri.toString()");
                    int size = (z || zStatusHasFlag) ? encodedImage.getSize() : getIntermediateImageEndOffset(encodedImage);
                    QualityInfo qualityInfo = (z || zStatusHasFlag) ? ImmutableQualityInfo.FULL_QUALITY : getQualityInfo();
                    this.producerListener.onProducerStart(this.producerContext, DecodeProducer.PRODUCER_NAME);
                    try {
                        try {
                            rt0.e(qualityInfo, "quality");
                            CloseableImage closeableImageInternalDecode = internalDecode(encodedImage, size, qualityInfo);
                            try {
                                if (encodedImage.getSampleSize() != 1) {
                                    i3 |= 16;
                                }
                                this.producerListener.onProducerFinishWithSuccess(this.producerContext, DecodeProducer.PRODUCER_NAME, getExtraMap(closeableImageInternalDecode, queuedTime, qualityInfo, zIsLast, str2, string2, string, strValueOf));
                                setImageExtras(encodedImage, closeableImageInternalDecode, i2);
                                handleResult(closeableImageInternalDecode, i3);
                                EncodedImage.closeSafely(encodedImage);
                            } catch (Exception e) {
                                e = e;
                                str = DecodeProducer.PRODUCER_NAME;
                                closeableImage = closeableImageInternalDecode;
                                rt0.e(qualityInfo, "quality");
                                this.producerListener.onProducerFinishWithFailure(this.producerContext, str, e, getExtraMap(closeableImage, queuedTime, qualityInfo, zIsLast, str2, string2, string, strValueOf));
                                handleError(e);
                                EncodedImage.closeSafely(encodedImage);
                            }
                        } catch (Exception e2) {
                            e = e2;
                            str = DecodeProducer.PRODUCER_NAME;
                            closeableImage = null;
                            rt0.e(qualityInfo, "quality");
                            this.producerListener.onProducerFinishWithFailure(this.producerContext, str, e, getExtraMap(closeableImage, queuedTime, qualityInfo, zIsLast, str2, string2, string, strValueOf));
                            handleError(e);
                            EncodedImage.closeSafely(encodedImage);
                        }
                    } catch (DecodeException e3) {
                        EncodedImage encodedImage2 = e3.getEncodedImage();
                        String str3 = this.TAG;
                        Object[] objArr = new Object[4];
                        objArr[0] = e3.getMessage();
                        objArr[1] = string3;
                        str = DecodeProducer.PRODUCER_NAME;
                        try {
                            objArr[2] = encodedImage2.getFirstBytesAsHexString(10);
                            objArr[3] = Integer.valueOf(encodedImage2.getSize());
                            FLog.w(str3, "%s, {uri: %s, firstEncodedBytes: %s, length: %d}", objArr);
                            throw e3;
                        } catch (Exception e4) {
                            e = e4;
                            closeableImage = null;
                            rt0.e(qualityInfo, "quality");
                            this.producerListener.onProducerFinishWithFailure(this.producerContext, str, e, getExtraMap(closeableImage, queuedTime, qualityInfo, zIsLast, str2, string2, string, strValueOf));
                            handleError(e);
                            EncodedImage.closeSafely(encodedImage);
                        }
                    }
                } catch (Throwable th) {
                    EncodedImage.closeSafely(encodedImage);
                    throw th;
                }
            }
        }

        private final Map<String, String> getExtraMap(CloseableImage closeableImage, long j, QualityInfo qualityInfo, boolean z, String str, String str2, String str3, String str4) {
            Map<String, Object> extras;
            Object obj;
            String string = null;
            if (!this.producerListener.requiresExtraMap(this.producerContext, DecodeProducer.PRODUCER_NAME)) {
                return null;
            }
            String strValueOf = String.valueOf(j);
            String strValueOf2 = String.valueOf(qualityInfo.isOfGoodEnoughQuality());
            String strValueOf3 = String.valueOf(z);
            if (closeableImage != null && (extras = closeableImage.getExtras()) != null && (obj = extras.get("non_fatal_decode_error")) != null) {
                string = obj.toString();
            }
            String str5 = string;
            if (!(closeableImage instanceof CloseableStaticBitmap)) {
                HashMap map = new HashMap(7);
                map.put("queueTime", strValueOf);
                map.put("hasGoodQuality", strValueOf2);
                map.put("isFinal", strValueOf3);
                map.put("encodedImageSize", str2);
                map.put("imageFormat", str);
                map.put("requestedImageSize", str3);
                map.put("sampleSize", str4);
                if (str5 != null) {
                    map.put("non_fatal_decode_error", str5);
                }
                return ImmutableMap.copyOf((Map) map);
            }
            Bitmap underlyingBitmap = ((CloseableStaticBitmap) closeableImage).getUnderlyingBitmap();
            rt0.e(underlyingBitmap, "image.underlyingBitmap");
            StringBuilder sb = new StringBuilder();
            sb.append(underlyingBitmap.getWidth());
            sb.append('x');
            sb.append(underlyingBitmap.getHeight());
            String string2 = sb.toString();
            HashMap map2 = new HashMap(8);
            map2.put("bitmapSize", string2);
            map2.put("queueTime", strValueOf);
            map2.put("hasGoodQuality", strValueOf2);
            map2.put("isFinal", strValueOf3);
            map2.put("encodedImageSize", str2);
            map2.put("imageFormat", str);
            map2.put("requestedImageSize", str3);
            map2.put("sampleSize", str4);
            map2.put("byteCount", underlyingBitmap.getByteCount() + "");
            if (str5 != null) {
                map2.put("non_fatal_decode_error", str5);
            }
            return ImmutableMap.copyOf((Map) map2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void handleCancellation() {
            maybeFinish(true);
            getConsumer().onCancellation();
        }

        private final void handleError(Throwable th) {
            maybeFinish(true);
            getConsumer().onFailure(th);
        }

        private final void handleResult(CloseableImage closeableImage, int i) {
            CloseableReference<CloseableImage> closeableReferenceCreate = this.this$0.getCloseableReferenceFactory().create(closeableImage);
            try {
                maybeFinish(BaseConsumer.isLast(i));
                getConsumer().onNewResult(closeableReferenceCreate, i);
            } finally {
                CloseableReference.closeSafely(closeableReferenceCreate);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final com.facebook.imagepipeline.image.CloseableImage internalDecode(com.facebook.imagepipeline.image.EncodedImage r4, int r5, com.facebook.imagepipeline.image.QualityInfo r6) {
            /*
                r3 = this;
                com.facebook.imagepipeline.producers.DecodeProducer r0 = r3.this$0
                java.lang.Runnable r0 = r0.getReclaimMemoryRunnable()
                if (r0 == 0) goto L21
                com.facebook.imagepipeline.producers.DecodeProducer r0 = r3.this$0
                com.facebook.common.internal.Supplier r0 = r0.getRecoverFromDecoderOOM()
                java.lang.Object r0 = r0.get()
                java.lang.String r1 = "recoverFromDecoderOOM.get()"
                defpackage.rt0.e(r0, r1)
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L21
                r0 = 1
                goto L22
            L21:
                r0 = 0
            L22:
                com.facebook.imagepipeline.producers.DecodeProducer r1 = r3.this$0     // Catch: java.lang.OutOfMemoryError -> L2f
                com.facebook.imagepipeline.decoder.ImageDecoder r1 = r1.getImageDecoder()     // Catch: java.lang.OutOfMemoryError -> L2f
                com.facebook.imagepipeline.common.ImageDecodeOptions r2 = r3.imageDecodeOptions     // Catch: java.lang.OutOfMemoryError -> L2f
                com.facebook.imagepipeline.image.CloseableImage r4 = r1.decode(r4, r5, r6, r2)     // Catch: java.lang.OutOfMemoryError -> L2f
                goto L4c
            L2f:
                r1 = move-exception
                if (r0 == 0) goto L4d
                com.facebook.imagepipeline.producers.DecodeProducer r0 = r3.this$0
                java.lang.Runnable r0 = r0.getReclaimMemoryRunnable()
                if (r0 == 0) goto L3d
                r0.run()
            L3d:
                java.lang.System.gc()
                com.facebook.imagepipeline.producers.DecodeProducer r0 = r3.this$0
                com.facebook.imagepipeline.decoder.ImageDecoder r0 = r0.getImageDecoder()
                com.facebook.imagepipeline.common.ImageDecodeOptions r1 = r3.imageDecodeOptions
                com.facebook.imagepipeline.image.CloseableImage r4 = r0.decode(r4, r5, r6, r1)
            L4c:
                return r4
            L4d:
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder.internalDecode(com.facebook.imagepipeline.image.EncodedImage, int, com.facebook.imagepipeline.image.QualityInfo):com.facebook.imagepipeline.image.CloseableImage");
        }

        private final void maybeFinish(boolean z) {
            synchronized (this) {
                if (z) {
                    if (!this.isFinished) {
                        getConsumer().onProgressUpdate(1.0f);
                        this.isFinished = true;
                        pi2 pi2Var = pi2.a;
                        this.jobScheduler.clearJob();
                    }
                }
            }
        }

        private final void maybeIncreaseSampleSize(EncodedImage encodedImage) {
            if (encodedImage.getImageFormat() != DefaultImageFormats.JPEG) {
                return;
            }
            encodedImage.setSampleSize(DownsampleUtil.determineSampleSizeJPEG(encodedImage, BitmapUtil.getPixelSizeForBitmapConfig(this.imageDecodeOptions.bitmapConfig), DecodeProducer.MAX_BITMAP_SIZE));
        }

        private final void setImageExtras(EncodedImage encodedImage, CloseableImage closeableImage, int i) {
            this.producerContext.putExtra("encoded_width", Integer.valueOf(encodedImage.getWidth()));
            this.producerContext.putExtra("encoded_height", Integer.valueOf(encodedImage.getHeight()));
            this.producerContext.putExtra("encoded_size", Integer.valueOf(encodedImage.getSize()));
            this.producerContext.putExtra("image_color_space", encodedImage.getColorSpace());
            if (closeableImage instanceof CloseableBitmap) {
                this.producerContext.putExtra("bitmap_config", String.valueOf(((CloseableBitmap) closeableImage).getUnderlyingBitmap().getConfig()));
            }
            if (closeableImage != null) {
                closeableImage.putExtras(this.producerContext.getExtras());
            }
            this.producerContext.putExtra("last_scan_num", Integer.valueOf(i));
        }

        public abstract int getIntermediateImageEndOffset(EncodedImage encodedImage);

        public final int getLastScheduledScanNumber() {
            return this.lastScheduledScanNumber;
        }

        public abstract QualityInfo getQualityInfo();

        @Override // com.facebook.imagepipeline.producers.DelegatingConsumer, com.facebook.imagepipeline.producers.BaseConsumer
        public void onCancellationImpl() {
            handleCancellation();
        }

        @Override // com.facebook.imagepipeline.producers.DelegatingConsumer, com.facebook.imagepipeline.producers.BaseConsumer
        public void onFailureImpl(Throwable th) {
            rt0.f(th, "t");
            handleError(th);
        }

        @Override // com.facebook.imagepipeline.producers.DelegatingConsumer, com.facebook.imagepipeline.producers.BaseConsumer
        public void onProgressUpdateImpl(float f) {
            super.onProgressUpdateImpl(f * 0.99f);
        }

        public final void setLastScheduledScanNumber(int i) {
            this.lastScheduledScanNumber = i;
        }

        public boolean updateDecodeJob(EncodedImage encodedImage, int i) {
            return this.jobScheduler.updateJob(encodedImage, i);
        }

        @Override // com.facebook.imagepipeline.producers.BaseConsumer
        public void onNewResultImpl(EncodedImage encodedImage, int i) {
            if (!FrescoSystrace.isTracing()) {
                boolean zIsLast = BaseConsumer.isLast(i);
                if (zIsLast) {
                    if (encodedImage == null) {
                        boolean zA = rt0.a(this.producerContext.getExtra("cached_value_found"), Boolean.TRUE);
                        if (!this.producerContext.getImagePipelineConfig().getExperiments().getCancelDecodeOnCacheMiss() || this.producerContext.getLowestPermittedRequestLevel() == ImageRequest.RequestLevel.FULL_FETCH || zA) {
                            handleError(new ExceptionWithNoStacktrace("Encoded image is null."));
                            return;
                        }
                    } else if (!encodedImage.isValid()) {
                        handleError(new ExceptionWithNoStacktrace("Encoded image is not valid."));
                        return;
                    }
                }
                if (updateDecodeJob(encodedImage, i)) {
                    boolean zStatusHasFlag = BaseConsumer.statusHasFlag(i, 4);
                    if (zIsLast || zStatusHasFlag || this.producerContext.isIntermediateResultExpected()) {
                        this.jobScheduler.scheduleJob();
                        return;
                    }
                    return;
                }
                return;
            }
            FrescoSystrace.beginSection("DecodeProducer#onNewResultImpl");
            try {
                boolean zIsLast2 = BaseConsumer.isLast(i);
                if (zIsLast2) {
                    if (encodedImage == null) {
                        boolean zA2 = rt0.a(this.producerContext.getExtra("cached_value_found"), Boolean.TRUE);
                        if (this.producerContext.getImagePipelineConfig().getExperiments().getCancelDecodeOnCacheMiss()) {
                            if (this.producerContext.getLowestPermittedRequestLevel() != ImageRequest.RequestLevel.FULL_FETCH) {
                                if (zA2) {
                                }
                            }
                        }
                        handleError(new ExceptionWithNoStacktrace("Encoded image is null."));
                        FrescoSystrace.endSection();
                        return;
                    }
                    if (!encodedImage.isValid()) {
                        handleError(new ExceptionWithNoStacktrace("Encoded image is not valid."));
                        FrescoSystrace.endSection();
                        return;
                    }
                }
                if (!updateDecodeJob(encodedImage, i)) {
                    FrescoSystrace.endSection();
                    return;
                }
                boolean zStatusHasFlag2 = BaseConsumer.statusHasFlag(i, 4);
                if (zIsLast2 || zStatusHasFlag2 || this.producerContext.isIntermediateResultExpected()) {
                    this.jobScheduler.scheduleJob();
                }
                pi2 pi2Var = pi2.a;
                FrescoSystrace.endSection();
            } catch (Throwable th) {
                FrescoSystrace.endSection();
                throw th;
            }
        }
    }

    public DecodeProducer(ByteArrayPool byteArrayPool, Executor executor, ImageDecoder imageDecoder, ProgressiveJpegConfig progressiveJpegConfig, boolean z, boolean z2, boolean z3, Producer<EncodedImage> producer, int i, CloseableReferenceFactory closeableReferenceFactory, Runnable runnable, Supplier<Boolean> supplier) {
        rt0.f(byteArrayPool, "byteArrayPool");
        rt0.f(executor, "executor");
        rt0.f(imageDecoder, "imageDecoder");
        rt0.f(progressiveJpegConfig, "progressiveJpegConfig");
        rt0.f(producer, "inputProducer");
        rt0.f(closeableReferenceFactory, "closeableReferenceFactory");
        rt0.f(supplier, "recoverFromDecoderOOM");
        this.byteArrayPool = byteArrayPool;
        this.executor = executor;
        this.imageDecoder = imageDecoder;
        this.progressiveJpegConfig = progressiveJpegConfig;
        this.downsampleEnabled = z;
        this.downsampleEnabledForNetwork = z2;
        this.decodeCancellationEnabled = z3;
        this.inputProducer = producer;
        this.maxBitmapSize = i;
        this.closeableReferenceFactory = closeableReferenceFactory;
        this.reclaimMemoryRunnable = runnable;
        this.recoverFromDecoderOOM = supplier;
    }

    public final ByteArrayPool getByteArrayPool() {
        return this.byteArrayPool;
    }

    public final CloseableReferenceFactory getCloseableReferenceFactory() {
        return this.closeableReferenceFactory;
    }

    public final boolean getDecodeCancellationEnabled() {
        return this.decodeCancellationEnabled;
    }

    public final boolean getDownsampleEnabled() {
        return this.downsampleEnabled;
    }

    public final boolean getDownsampleEnabledForNetwork() {
        return this.downsampleEnabledForNetwork;
    }

    public final Executor getExecutor() {
        return this.executor;
    }

    public final ImageDecoder getImageDecoder() {
        return this.imageDecoder;
    }

    public final Producer<EncodedImage> getInputProducer() {
        return this.inputProducer;
    }

    public final int getMaxBitmapSize() {
        return this.maxBitmapSize;
    }

    public final ProgressiveJpegConfig getProgressiveJpegConfig() {
        return this.progressiveJpegConfig;
    }

    public final Runnable getReclaimMemoryRunnable() {
        return this.reclaimMemoryRunnable;
    }

    public final Supplier<Boolean> getRecoverFromDecoderOOM() {
        return this.recoverFromDecoderOOM;
    }

    @Override // com.facebook.imagepipeline.producers.Producer
    public void produceResults(Consumer<CloseableReference<CloseableImage>> consumer, ProducerContext producerContext) {
        rt0.f(consumer, "consumer");
        rt0.f(producerContext, "context");
        if (!FrescoSystrace.isTracing()) {
            this.inputProducer.produceResults(!UriUtil.isNetworkUri(producerContext.getImageRequest().getSourceUri()) ? new LocalImagesProgressiveDecoder(this, consumer, producerContext, this.decodeCancellationEnabled, this.maxBitmapSize) : new NetworkImagesProgressiveDecoder(this, consumer, producerContext, new ProgressiveJpegParser(this.byteArrayPool), this.progressiveJpegConfig, this.decodeCancellationEnabled, this.maxBitmapSize), producerContext);
            return;
        }
        FrescoSystrace.beginSection("DecodeProducer#produceResults");
        try {
            this.inputProducer.produceResults(!UriUtil.isNetworkUri(producerContext.getImageRequest().getSourceUri()) ? new LocalImagesProgressiveDecoder(this, consumer, producerContext, this.decodeCancellationEnabled, this.maxBitmapSize) : new NetworkImagesProgressiveDecoder(this, consumer, producerContext, new ProgressiveJpegParser(this.byteArrayPool), this.progressiveJpegConfig, this.decodeCancellationEnabled, this.maxBitmapSize), producerContext);
            pi2 pi2Var = pi2.a;
            FrescoSystrace.endSection();
        } catch (Throwable th) {
            FrescoSystrace.endSection();
            throw th;
        }
    }
}

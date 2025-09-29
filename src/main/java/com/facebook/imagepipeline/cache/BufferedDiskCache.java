package com.facebook.imagepipeline.cache;

import com.facebook.binaryresource.BinaryResource;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.WriterCallback;
import com.facebook.cache.disk.FileCache;
import com.facebook.common.logging.FLog;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.memory.PooledByteBufferFactory;
import com.facebook.common.memory.PooledByteStreams;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.cache.BufferedDiskCache;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.instrumentation.FrescoInstrumenter;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import defpackage.rt0;
import defpackage.wb2;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes.dex */
public final class BufferedDiskCache {
    public static final Companion Companion = new Companion(null);
    private static final Class<?> TAG = BufferedDiskCache.class;
    private final FileCache fileCache;
    private final ImageCacheStatsTracker imageCacheStatsTracker;
    private final PooledByteBufferFactory pooledByteBufferFactory;
    private final PooledByteStreams pooledByteStreams;
    private final Executor readExecutor;
    private final StagingArea stagingArea;
    private final Executor writeExecutor;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public BufferedDiskCache(FileCache fileCache, PooledByteBufferFactory pooledByteBufferFactory, PooledByteStreams pooledByteStreams, Executor executor, Executor executor2, ImageCacheStatsTracker imageCacheStatsTracker) {
        rt0.f(fileCache, "fileCache");
        rt0.f(pooledByteBufferFactory, "pooledByteBufferFactory");
        rt0.f(pooledByteStreams, "pooledByteStreams");
        rt0.f(executor, "readExecutor");
        rt0.f(executor2, "writeExecutor");
        rt0.f(imageCacheStatsTracker, "imageCacheStatsTracker");
        this.fileCache = fileCache;
        this.pooledByteBufferFactory = pooledByteBufferFactory;
        this.pooledByteStreams = pooledByteStreams;
        this.readExecutor = executor;
        this.writeExecutor = executor2;
        this.imageCacheStatsTracker = imageCacheStatsTracker;
        StagingArea stagingArea = StagingArea.getInstance();
        rt0.e(stagingArea, "getInstance()");
        this.stagingArea = stagingArea;
    }

    private final boolean checkInStagingAreaAndFileCache(CacheKey cacheKey) {
        EncodedImage encodedImage = this.stagingArea.get(cacheKey);
        if (encodedImage != null) {
            encodedImage.close();
            FLog.v(TAG, "Found image for %s in staging area", cacheKey.getUriString());
            this.imageCacheStatsTracker.onStagingAreaHit(cacheKey);
            return true;
        }
        FLog.v(TAG, "Did not find image for %s in staging area", cacheKey.getUriString());
        this.imageCacheStatsTracker.onStagingAreaMiss(cacheKey);
        try {
            return this.fileCache.hasKey(cacheKey);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void clearAll$lambda$6(Object obj, BufferedDiskCache bufferedDiskCache) {
        rt0.f(bufferedDiskCache, "this$0");
        Object objOnBeginWork = FrescoInstrumenter.onBeginWork(obj, null);
        try {
            bufferedDiskCache.stagingArea.clearAll();
            bufferedDiskCache.fileCache.clearAll();
            return null;
        } finally {
        }
    }

    private final wb2 containsAsync(final CacheKey cacheKey) {
        try {
            final Object objOnBeforeSubmitWork = FrescoInstrumenter.onBeforeSubmitWork("BufferedDiskCache_containsAsync");
            wb2 wb2VarC = wb2.c(new Callable() { // from class: wf
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return BufferedDiskCache.containsAsync$lambda$0(objOnBeforeSubmitWork, this, cacheKey);
                }
            }, this.readExecutor);
            rt0.e(wb2VarC, "{\n      val token = Fres…      readExecutor)\n    }");
            return wb2VarC;
        } catch (Exception e) {
            FLog.w(TAG, e, "Failed to schedule disk-cache read for %s", cacheKey.getUriString());
            wb2 wb2VarK = wb2.k(e);
            rt0.e(wb2VarK, "{\n      // Log failure\n …forError(exception)\n    }");
            return wb2VarK;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean containsAsync$lambda$0(Object obj, BufferedDiskCache bufferedDiskCache, CacheKey cacheKey) {
        rt0.f(bufferedDiskCache, "this$0");
        rt0.f(cacheKey, "$key");
        Object objOnBeginWork = FrescoInstrumenter.onBeginWork(obj, null);
        try {
            return Boolean.valueOf(bufferedDiskCache.checkInStagingAreaAndFileCache(cacheKey));
        } finally {
        }
    }

    private final wb2 foundPinnedImage(CacheKey cacheKey, EncodedImage encodedImage) {
        FLog.v(TAG, "Found image for %s in staging area", cacheKey.getUriString());
        this.imageCacheStatsTracker.onStagingAreaHit(cacheKey);
        wb2 wb2VarL = wb2.l(encodedImage);
        rt0.e(wb2VarL, "forResult(pinnedImage)");
        return wb2VarL;
    }

    private final wb2 getAsync(final CacheKey cacheKey, final AtomicBoolean atomicBoolean) {
        try {
            final Object objOnBeforeSubmitWork = FrescoInstrumenter.onBeforeSubmitWork("BufferedDiskCache_getAsync");
            wb2 wb2VarC = wb2.c(new Callable() { // from class: rf
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return BufferedDiskCache.getAsync$lambda$3(objOnBeforeSubmitWork, atomicBoolean, this, cacheKey);
                }
            }, this.readExecutor);
            rt0.e(wb2VarC, "{\n      val token = Fres…      readExecutor)\n    }");
            return wb2VarC;
        } catch (Exception e) {
            FLog.w(TAG, e, "Failed to schedule disk-cache read for %s", cacheKey.getUriString());
            wb2 wb2VarK = wb2.k(e);
            rt0.e(wb2VarK, "{\n      // Log failure\n …forError(exception)\n    }");
            return wb2VarK;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EncodedImage getAsync$lambda$3(Object obj, AtomicBoolean atomicBoolean, BufferedDiskCache bufferedDiskCache, CacheKey cacheKey) {
        rt0.f(atomicBoolean, "$isCancelled");
        rt0.f(bufferedDiskCache, "this$0");
        rt0.f(cacheKey, "$key");
        Object objOnBeginWork = FrescoInstrumenter.onBeginWork(obj, null);
        try {
            if (atomicBoolean.get()) {
                throw new CancellationException();
            }
            EncodedImage encodedImage = bufferedDiskCache.stagingArea.get(cacheKey);
            if (encodedImage != null) {
                FLog.v(TAG, "Found image for %s in staging area", cacheKey.getUriString());
                bufferedDiskCache.imageCacheStatsTracker.onStagingAreaHit(cacheKey);
            } else {
                FLog.v(TAG, "Did not find image for %s in staging area", cacheKey.getUriString());
                bufferedDiskCache.imageCacheStatsTracker.onStagingAreaMiss(cacheKey);
                try {
                    PooledByteBuffer fromDiskCache = bufferedDiskCache.readFromDiskCache(cacheKey);
                    if (fromDiskCache == null) {
                        return null;
                    }
                    CloseableReference closeableReferenceOf = CloseableReference.of(fromDiskCache);
                    rt0.e(closeableReferenceOf, "of(buffer)");
                    try {
                        encodedImage = new EncodedImage((CloseableReference<PooledByteBuffer>) closeableReferenceOf);
                    } finally {
                        CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceOf);
                    }
                } catch (Exception unused) {
                    return null;
                }
            }
            if (!Thread.interrupted()) {
                return encodedImage;
            }
            FLog.v(TAG, "Host thread was interrupted, decreasing reference count");
            encodedImage.close();
            throw new InterruptedException();
        } catch (Throwable th) {
            try {
                FrescoInstrumenter.markFailure(obj, th);
                throw th;
            } finally {
                FrescoInstrumenter.onEndWork(objOnBeginWork);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void probe$lambda$2(Object obj, BufferedDiskCache bufferedDiskCache, CacheKey cacheKey) {
        rt0.f(bufferedDiskCache, "this$0");
        rt0.f(cacheKey, "$key");
        Object objOnBeginWork = FrescoInstrumenter.onBeginWork(obj, null);
        try {
            bufferedDiskCache.fileCache.probe(cacheKey);
            return null;
        } finally {
            FrescoInstrumenter.onEndWork(objOnBeginWork);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void put$lambda$4(Object obj, BufferedDiskCache bufferedDiskCache, CacheKey cacheKey, EncodedImage encodedImage) {
        rt0.f(bufferedDiskCache, "this$0");
        rt0.f(cacheKey, "$key");
        Object objOnBeginWork = FrescoInstrumenter.onBeginWork(obj, null);
        try {
            bufferedDiskCache.writeToDiskCache(cacheKey, encodedImage);
        } finally {
        }
    }

    private final PooledByteBuffer readFromDiskCache(CacheKey cacheKey) throws IOException {
        try {
            Class<?> cls = TAG;
            FLog.v(cls, "Disk cache read for %s", cacheKey.getUriString());
            BinaryResource resource = this.fileCache.getResource(cacheKey);
            if (resource == null) {
                FLog.v(cls, "Disk cache miss for %s", cacheKey.getUriString());
                this.imageCacheStatsTracker.onDiskCacheMiss(cacheKey);
                return null;
            }
            FLog.v(cls, "Found entry in disk cache for %s", cacheKey.getUriString());
            this.imageCacheStatsTracker.onDiskCacheHit(cacheKey);
            InputStream inputStreamOpenStream = resource.openStream();
            try {
                PooledByteBuffer pooledByteBufferNewByteBuffer = this.pooledByteBufferFactory.newByteBuffer(inputStreamOpenStream, (int) resource.size());
                inputStreamOpenStream.close();
                FLog.v(cls, "Successful read from disk cache for %s", cacheKey.getUriString());
                return pooledByteBufferNewByteBuffer;
            } catch (Throwable th) {
                inputStreamOpenStream.close();
                throw th;
            }
        } catch (IOException e) {
            FLog.w(TAG, e, "Exception reading from cache for %s", cacheKey.getUriString());
            this.imageCacheStatsTracker.onDiskCacheGetFail(cacheKey);
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void remove$lambda$5(Object obj, BufferedDiskCache bufferedDiskCache, CacheKey cacheKey) {
        rt0.f(bufferedDiskCache, "this$0");
        rt0.f(cacheKey, "$key");
        Object objOnBeginWork = FrescoInstrumenter.onBeginWork(obj, null);
        try {
            bufferedDiskCache.stagingArea.remove(cacheKey);
            bufferedDiskCache.fileCache.remove(cacheKey);
            return null;
        } finally {
        }
    }

    private final void writeToDiskCache(CacheKey cacheKey, final EncodedImage encodedImage) {
        Class<?> cls = TAG;
        FLog.v(cls, "About to write to disk-cache for key %s", cacheKey.getUriString());
        try {
            this.fileCache.insert(cacheKey, new WriterCallback() { // from class: uf
                @Override // com.facebook.cache.common.WriterCallback
                public final void write(OutputStream outputStream) throws IOException {
                    BufferedDiskCache.writeToDiskCache$lambda$7(encodedImage, this, outputStream);
                }
            });
            this.imageCacheStatsTracker.onDiskCachePut(cacheKey);
            FLog.v(cls, "Successful disk-cache write for key %s", cacheKey.getUriString());
        } catch (IOException e) {
            FLog.w(TAG, e, "Failed to write to disk-cache for key %s", cacheKey.getUriString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void writeToDiskCache$lambda$7(EncodedImage encodedImage, BufferedDiskCache bufferedDiskCache, OutputStream outputStream) throws IOException {
        rt0.f(bufferedDiskCache, "this$0");
        rt0.f(outputStream, "os");
        rt0.c(encodedImage);
        InputStream inputStream = encodedImage.getInputStream();
        if (inputStream == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        bufferedDiskCache.pooledByteStreams.copy(inputStream, outputStream);
    }

    public final void addKeyForAsyncProbing(CacheKey cacheKey) {
        rt0.f(cacheKey, "key");
        this.fileCache.probe(cacheKey);
    }

    public final wb2 clearAll() {
        this.stagingArea.clearAll();
        final Object objOnBeforeSubmitWork = FrescoInstrumenter.onBeforeSubmitWork("BufferedDiskCache_clearAll");
        try {
            wb2 wb2VarC = wb2.c(new Callable() { // from class: sf
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return BufferedDiskCache.clearAll$lambda$6(objOnBeforeSubmitWork, this);
                }
            }, this.writeExecutor);
            rt0.e(wb2VarC, "{\n      Task.call(\n     …     writeExecutor)\n    }");
            return wb2VarC;
        } catch (Exception e) {
            FLog.w(TAG, e, "Failed to schedule disk-cache clear", new Object[0]);
            wb2 wb2VarK = wb2.k(e);
            rt0.e(wb2VarK, "{\n      // Log failure\n …forError(exception)\n    }");
            return wb2VarK;
        }
    }

    public final wb2 contains(CacheKey cacheKey) {
        rt0.f(cacheKey, "key");
        if (!containsSync(cacheKey)) {
            return containsAsync(cacheKey);
        }
        wb2 wb2VarL = wb2.l(Boolean.TRUE);
        rt0.e(wb2VarL, "{\n        Task.forResult(true)\n      }");
        return wb2VarL;
    }

    public final boolean containsSync(CacheKey cacheKey) {
        rt0.f(cacheKey, "key");
        return this.stagingArea.containsKey(cacheKey) || this.fileCache.hasKeySync(cacheKey);
    }

    public final boolean diskCheckSync(CacheKey cacheKey) {
        rt0.f(cacheKey, "key");
        if (containsSync(cacheKey)) {
            return true;
        }
        return checkInStagingAreaAndFileCache(cacheKey);
    }

    public final wb2 get(CacheKey cacheKey, AtomicBoolean atomicBoolean) {
        wb2 async;
        rt0.f(cacheKey, "key");
        rt0.f(atomicBoolean, "isCancelled");
        try {
            if (FrescoSystrace.isTracing()) {
                FrescoSystrace.beginSection("BufferedDiskCache#get");
            }
            EncodedImage encodedImage = this.stagingArea.get(cacheKey);
            if (encodedImage == null || (async = foundPinnedImage(cacheKey, encodedImage)) == null) {
                async = getAsync(cacheKey, atomicBoolean);
            }
            if (FrescoSystrace.isTracing()) {
                FrescoSystrace.endSection();
            }
            return async;
        } catch (Throwable th) {
            if (FrescoSystrace.isTracing()) {
                FrescoSystrace.endSection();
            }
            throw th;
        }
    }

    public final long getSize() {
        return this.fileCache.getSize();
    }

    public final wb2 probe(final CacheKey cacheKey) {
        rt0.f(cacheKey, "key");
        try {
            final Object objOnBeforeSubmitWork = FrescoInstrumenter.onBeforeSubmitWork("BufferedDiskCache_probe");
            wb2 wb2VarC = wb2.c(new Callable() { // from class: xf
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return BufferedDiskCache.probe$lambda$2(objOnBeforeSubmitWork, this, cacheKey);
                }
            }, this.writeExecutor);
            rt0.e(wb2VarC, "{\n      val token = Fres…     writeExecutor)\n    }");
            return wb2VarC;
        } catch (Exception e) {
            FLog.w(TAG, e, "Failed to schedule disk-cache probe for %s", cacheKey.getUriString());
            wb2 wb2VarK = wb2.k(e);
            rt0.e(wb2VarK, "{\n      FLog.w(TAG, exce…forError(exception)\n    }");
            return wb2VarK;
        }
    }

    public final void put(final CacheKey cacheKey, EncodedImage encodedImage) {
        rt0.f(cacheKey, "key");
        rt0.f(encodedImage, "encodedImage");
        try {
            if (FrescoSystrace.isTracing()) {
                FrescoSystrace.beginSection("BufferedDiskCache#put");
            }
            if (!EncodedImage.isValid(encodedImage)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            this.stagingArea.put(cacheKey, encodedImage);
            final EncodedImage encodedImageCloneOrNull = EncodedImage.cloneOrNull(encodedImage);
            try {
                final Object objOnBeforeSubmitWork = FrescoInstrumenter.onBeforeSubmitWork("BufferedDiskCache_putAsync");
                this.writeExecutor.execute(new Runnable() { // from class: vf
                    @Override // java.lang.Runnable
                    public final void run() {
                        BufferedDiskCache.put$lambda$4(objOnBeforeSubmitWork, this, cacheKey, encodedImageCloneOrNull);
                    }
                });
            } catch (Exception e) {
                FLog.w(TAG, e, "Failed to schedule disk-cache write for %s", cacheKey.getUriString());
                this.stagingArea.remove(cacheKey, encodedImage);
                EncodedImage.closeSafely(encodedImageCloneOrNull);
            }
            if (FrescoSystrace.isTracing()) {
                FrescoSystrace.endSection();
            }
        } catch (Throwable th) {
            if (FrescoSystrace.isTracing()) {
                FrescoSystrace.endSection();
            }
            throw th;
        }
    }

    public final wb2 remove(final CacheKey cacheKey) {
        rt0.f(cacheKey, "key");
        this.stagingArea.remove(cacheKey);
        try {
            final Object objOnBeforeSubmitWork = FrescoInstrumenter.onBeforeSubmitWork("BufferedDiskCache_remove");
            wb2 wb2VarC = wb2.c(new Callable() { // from class: tf
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return BufferedDiskCache.remove$lambda$5(objOnBeforeSubmitWork, this, cacheKey);
                }
            }, this.writeExecutor);
            rt0.e(wb2VarC, "{\n      val token = Fres…     writeExecutor)\n    }");
            return wb2VarC;
        } catch (Exception e) {
            FLog.w(TAG, e, "Failed to schedule disk-cache remove for %s", cacheKey.getUriString());
            wb2 wb2VarK = wb2.k(e);
            rt0.e(wb2VarK, "{\n      // Log failure\n …forError(exception)\n    }");
            return wb2VarK;
        }
    }
}

package com.facebook.imagepipeline.cache;

import com.facebook.common.internal.Predicate;
import com.facebook.common.internal.Supplier;
import com.facebook.common.memory.MemoryTrimType;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.util.ByteConstants;
import com.facebook.imagepipeline.cache.AnimatedCache;
import com.facebook.imagepipeline.cache.AnimationFrames;
import com.facebook.imagepipeline.cache.MemoryCache;
import defpackage.rt0;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes.dex */
public final class AnimatedCache {
    public static final Companion Companion = new Companion(null);
    private static final int EVICTION_QUEUE = 50;
    private static AnimatedCache instance;
    private final float evictionRatio;
    private final LruCountingMemoryCache<String, AnimationFrames> lruCache;
    private final int maxCacheEntrySize;
    private final int sizeBytes;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AnimatedCache getInstance(int i) {
            AnimatedCache animatedCache = AnimatedCache.instance;
            if (animatedCache != null) {
                return animatedCache;
            }
            AnimatedCache animatedCache2 = new AnimatedCache(i, null);
            AnimatedCache.instance = animatedCache2;
            return animatedCache2;
        }
    }

    public /* synthetic */ AnimatedCache(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    public static final AnimatedCache getInstance(int i) {
        return Companion.getInstance(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double lruCache$lambda$1(MemoryTrimType memoryTrimType) {
        rt0.f(memoryTrimType, "it");
        return memoryTrimType.getSuggestedTrimRatio();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MemoryCacheParams lruCache$lambda$2(AnimatedCache animatedCache) {
        rt0.f(animatedCache, "this$0");
        int i = animatedCache.sizeBytes;
        return new MemoryCacheParams(i, Integer.MAX_VALUE, (int) (i * animatedCache.evictionRatio), 50, animatedCache.maxCacheEntrySize, TimeUnit.SECONDS.toMillis(5L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeAnimation$lambda$3(String str, String str2) {
        rt0.f(str, "$key");
        rt0.f(str2, "cacheKey");
        return rt0.a(str, str2);
    }

    public final CloseableReference<AnimationFrames> findAnimation(String str) {
        rt0.f(str, "key");
        return this.lruCache.get(str);
    }

    public final int getSize(String str) {
        rt0.f(str, "key");
        return this.lruCache.getSizeInBytes();
    }

    public final void removeAnimation(final String str) {
        rt0.f(str, "key");
        this.lruCache.removeAll(new Predicate() { // from class: k5
            @Override // com.facebook.common.internal.Predicate
            public final boolean apply(Object obj) {
                return AnimatedCache.removeAnimation$lambda$3(str, (String) obj);
            }
        });
    }

    public final CloseableReference<AnimationFrames> saveAnimation(String str, AnimationFrames animationFrames) {
        rt0.f(str, "key");
        rt0.f(animationFrames, "animationFrames");
        return this.lruCache.cache(str, CloseableReference.of(animationFrames));
    }

    private AnimatedCache(int i) {
        int i2 = ByteConstants.MB * i;
        this.sizeBytes = i2;
        this.evictionRatio = i < 90 ? 0.0f : 0.3f;
        this.maxCacheEntrySize = (int) (i2 * 0.1d);
        this.lruCache = new LruCountingMemoryCache<>(new ValueDescriptor() { // from class: l5
            @Override // com.facebook.imagepipeline.cache.ValueDescriptor
            public final int getSizeInBytes(Object obj) {
                return ((AnimationFrames) obj).getSizeBytes();
            }
        }, new MemoryCache.CacheTrimStrategy() { // from class: m5
            @Override // com.facebook.imagepipeline.cache.MemoryCache.CacheTrimStrategy
            public final double getTrimRatio(MemoryTrimType memoryTrimType) {
                return AnimatedCache.lruCache$lambda$1(memoryTrimType);
            }
        }, new Supplier() { // from class: n5
            @Override // com.facebook.common.internal.Supplier
            public final Object get() {
                return AnimatedCache.lruCache$lambda$2(this.a);
            }
        }, null, false, false);
    }
}

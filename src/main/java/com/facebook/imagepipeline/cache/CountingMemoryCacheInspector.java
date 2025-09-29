package com.facebook.imagepipeline.cache;

import android.graphics.Bitmap;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import defpackage.rt0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class CountingMemoryCacheInspector<K, V> {
    private final CountingMemoryCache<K, V> countingBitmapCache;

    public static final class DumpInfo<K, V> {
        public final List<DumpInfoEntry<K, V>> lruEntries;
        public final int lruSize;
        public final int maxEntriesCount;
        public final int maxEntrySize;
        public final int maxSize;
        public final Map<Bitmap, Object> otherEntries;
        public final List<DumpInfoEntry<K, V>> sharedEntries;
        public final int size;

        public DumpInfo(int i, int i2, MemoryCacheParams memoryCacheParams) {
            rt0.f(memoryCacheParams, "params");
            this.maxSize = memoryCacheParams.maxCacheSize;
            this.maxEntriesCount = memoryCacheParams.maxCacheEntries;
            this.maxEntrySize = memoryCacheParams.maxCacheEntrySize;
            this.size = i;
            this.lruSize = i2;
            this.lruEntries = new ArrayList();
            this.sharedEntries = new ArrayList();
            this.otherEntries = new HashMap();
        }

        public final void release() {
            Iterator<DumpInfoEntry<K, V>> it = this.lruEntries.iterator();
            while (it.hasNext()) {
                it.next().release();
            }
            Iterator<DumpInfoEntry<K, V>> it2 = this.sharedEntries.iterator();
            while (it2.hasNext()) {
                it2.next().release();
            }
        }
    }

    public static final class DumpInfoEntry<K, V> {
        public final K key;
        public final CloseableReference<V> value;

        public DumpInfoEntry(K k, CloseableReference<V> closeableReference) {
            if (k == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            this.key = k;
            this.value = CloseableReference.cloneOrNull(closeableReference);
        }

        public final void release() {
            CloseableReference.closeSafely((CloseableReference<?>) this.value);
        }
    }

    public CountingMemoryCacheInspector(CountingMemoryCache<K, V> countingMemoryCache) {
        rt0.f(countingMemoryCache, "countingBitmapCache");
        this.countingBitmapCache = countingMemoryCache;
    }

    public final DumpInfo<K, V> dumpCacheContent() {
        synchronized (this.countingBitmapCache) {
            try {
                int sizeInBytes = this.countingBitmapCache.getSizeInBytes();
                int evictionQueueSizeInBytes = this.countingBitmapCache.getEvictionQueueSizeInBytes();
                MemoryCacheParams memoryCacheParams = this.countingBitmapCache.getMemoryCacheParams();
                rt0.e(memoryCacheParams, "countingBitmapCache.memoryCacheParams");
                DumpInfo<K, V> dumpInfo = new DumpInfo<>(sizeInBytes, evictionQueueSizeInBytes, memoryCacheParams);
                CountingLruMap<K, CountingMemoryCache.Entry<K, V>> cachedEntries = this.countingBitmapCache.getCachedEntries();
                if (cachedEntries == null) {
                    return dumpInfo;
                }
                rt0.e(cachedEntries, "countingBitmapCache.cach…ntries ?: return dumpInfo");
                ArrayList<Map.Entry<K, CountingMemoryCache.Entry<K, V>>> matchingEntries = cachedEntries.getMatchingEntries(null);
                rt0.e(matchingEntries, "maybeCachedEntries.getMatchingEntries(null)");
                Iterator<Map.Entry<K, CountingMemoryCache.Entry<K, V>>> it = matchingEntries.iterator();
                while (it.hasNext()) {
                    CountingMemoryCache.Entry<K, V> value = it.next().getValue();
                    DumpInfoEntry<K, V> dumpInfoEntry = new DumpInfoEntry<>(value.key, value.valueRef);
                    if (value.clientCount > 0) {
                        dumpInfo.sharedEntries.add(dumpInfoEntry);
                    } else {
                        dumpInfo.lruEntries.add(dumpInfoEntry);
                    }
                }
                Map<Bitmap, Object> otherEntries = this.countingBitmapCache.getOtherEntries();
                if (otherEntries != null) {
                    for (Map.Entry<Bitmap, Object> entry : otherEntries.entrySet()) {
                        if (entry != null && !entry.getKey().isRecycled()) {
                            Map<Bitmap, Object> map = dumpInfo.otherEntries;
                            Bitmap key = entry.getKey();
                            rt0.e(key, "entry.key");
                            Object value2 = entry.getValue();
                            rt0.e(value2, "entry.value");
                            map.put(key, value2);
                        }
                    }
                }
                return dumpInfo;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

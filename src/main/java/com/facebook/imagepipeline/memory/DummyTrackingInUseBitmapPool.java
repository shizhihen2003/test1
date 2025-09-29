package com.facebook.imagepipeline.memory;

import android.graphics.Bitmap;
import com.facebook.common.internal.Sets;
import com.facebook.common.memory.MemoryTrimType;
import defpackage.rt0;
import java.util.Set;

/* loaded from: classes.dex */
public final class DummyTrackingInUseBitmapPool implements BitmapPool {
    private final Set<Bitmap> inUseValues;

    public DummyTrackingInUseBitmapPool() {
        Set<Bitmap> setNewIdentityHashSet = Sets.newIdentityHashSet();
        rt0.e(setNewIdentityHashSet, "newIdentityHashSet()");
        this.inUseValues = setNewIdentityHashSet;
    }

    @Override // com.facebook.common.memory.MemoryTrimmable
    public void trim(MemoryTrimType memoryTrimType) {
        rt0.f(memoryTrimType, "trimType");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.facebook.common.memory.Pool
    public Bitmap get(int i) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, (int) Math.ceil(i / 2.0d), Bitmap.Config.RGB_565);
        rt0.e(bitmapCreateBitmap, "createBitmap(\n          …   Bitmap.Config.RGB_565)");
        this.inUseValues.add(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    @Override // com.facebook.common.memory.Pool, com.facebook.common.references.ResourceReleaser
    public void release(Bitmap bitmap) {
        rt0.f(bitmap, "value");
        this.inUseValues.remove(bitmap);
        bitmap.recycle();
    }
}

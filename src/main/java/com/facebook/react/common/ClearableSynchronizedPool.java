package com.facebook.react.common;

import defpackage.ym1;

/* loaded from: classes.dex */
public class ClearableSynchronizedPool<T> implements ym1 {
    private final Object[] mPool;
    private int mSize = 0;

    public ClearableSynchronizedPool(int i) {
        this.mPool = new Object[i];
    }

    @Override // defpackage.ym1
    public synchronized T acquire() {
        int i = this.mSize;
        if (i == 0) {
            return null;
        }
        int i2 = i - 1;
        this.mSize = i2;
        Object[] objArr = this.mPool;
        T t = (T) objArr[i2];
        objArr[i2] = null;
        return t;
    }

    public synchronized void clear() {
        for (int i = 0; i < this.mSize; i++) {
            try {
                this.mPool[i] = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.mSize = 0;
    }

    @Override // defpackage.ym1
    public synchronized boolean release(T t) {
        int i = this.mSize;
        Object[] objArr = this.mPool;
        if (i == objArr.length) {
            return false;
        }
        objArr[i] = t;
        this.mSize = i + 1;
        return true;
    }
}

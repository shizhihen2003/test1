package cn.leancloud.util;

/* loaded from: classes.dex */
public interface WeakConcurrentHashMapListener<K, V> {
    void notifyOnAdd(K k, V v);

    void notifyOnRemoval(K k, V v);
}

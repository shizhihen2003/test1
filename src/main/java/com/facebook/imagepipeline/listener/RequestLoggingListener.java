package com.facebook.imagepipeline.listener;

import android.os.SystemClock;
import android.util.Pair;
import com.facebook.common.logging.FLog;
import com.facebook.imagepipeline.request.ImageRequest;
import defpackage.rt0;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes.dex */
public final class RequestLoggingListener implements RequestListener {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "RequestLoggingListener";
    private final Map<Pair<String, String>, Long> producerStartTimeMap = new HashMap();
    private final Map<String, Long> requestStartTimeMap = new HashMap();

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long getElapsedTime(Long l, long j) {
            if (l != null) {
                return j - l.longValue();
            }
            return -1L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long getTime() {
            return SystemClock.uptimeMillis();
        }
    }

    @Override // com.facebook.imagepipeline.producers.ProducerListener
    public synchronized void onProducerEvent(String str, String str2, String str3) {
        rt0.f(str, "requestId");
        rt0.f(str2, "producerName");
        rt0.f(str3, "producerEventName");
        if (FLog.isLoggable(2)) {
            Long l = this.producerStartTimeMap.get(Pair.create(str, str2));
            Companion companion = Companion;
            FLog.v(TAG, "time %d: onProducerEvent: {requestId: %s, stage: %s, eventName: %s; elapsedTime: %d ms}", Long.valueOf(companion.getTime()), str, str2, str3, Long.valueOf(companion.getElapsedTime(l, companion.getTime())));
        }
    }

    @Override // com.facebook.imagepipeline.producers.ProducerListener
    public synchronized void onProducerFinishWithCancellation(String str, String str2, Map<String, String> map) {
        rt0.f(str, "requestId");
        rt0.f(str2, "producerName");
        if (FLog.isLoggable(2)) {
            Long lRemove = this.producerStartTimeMap.remove(Pair.create(str, str2));
            Companion companion = Companion;
            long time = companion.getTime();
            FLog.v(TAG, "time %d: onProducerFinishWithCancellation: {requestId: %s, stage: %s, elapsedTime: %d ms, extraMap: %s}", Long.valueOf(time), str, str2, Long.valueOf(companion.getElapsedTime(lRemove, time)), map);
        }
    }

    @Override // com.facebook.imagepipeline.producers.ProducerListener
    public synchronized void onProducerFinishWithFailure(String str, String str2, Throwable th, Map<String, String> map) {
        rt0.f(str, "requestId");
        rt0.f(str2, "producerName");
        rt0.f(th, "throwable");
        if (FLog.isLoggable(5)) {
            Long lRemove = this.producerStartTimeMap.remove(Pair.create(str, str2));
            Companion companion = Companion;
            long time = companion.getTime();
            FLog.w(TAG, th, "time %d: onProducerFinishWithFailure: {requestId: %s, stage: %s, elapsedTime: %d ms, extraMap: %s, throwable: %s}", Long.valueOf(time), str, str2, Long.valueOf(companion.getElapsedTime(lRemove, time)), map, th.toString());
        }
    }

    @Override // com.facebook.imagepipeline.producers.ProducerListener
    public synchronized void onProducerFinishWithSuccess(String str, String str2, Map<String, String> map) {
        rt0.f(str, "requestId");
        rt0.f(str2, "producerName");
        if (FLog.isLoggable(2)) {
            Long lRemove = this.producerStartTimeMap.remove(Pair.create(str, str2));
            Companion companion = Companion;
            long time = companion.getTime();
            FLog.v(TAG, "time %d: onProducerFinishWithSuccess: {requestId: %s, producer: %s, elapsedTime: %d ms, extraMap: %s}", Long.valueOf(time), str, str2, Long.valueOf(companion.getElapsedTime(lRemove, time)), map);
        }
    }

    @Override // com.facebook.imagepipeline.producers.ProducerListener
    public synchronized void onProducerStart(String str, String str2) {
        rt0.f(str, "requestId");
        rt0.f(str2, "producerName");
        if (FLog.isLoggable(2)) {
            Pair<String, String> pairCreate = Pair.create(str, str2);
            long time = Companion.getTime();
            Long lValueOf = Long.valueOf(time);
            Map<Pair<String, String>, Long> map = this.producerStartTimeMap;
            rt0.e(pairCreate, "mapKey");
            map.put(pairCreate, lValueOf);
            FLog.v(TAG, "time %d: onProducerStart: {requestId: %s, producer: %s}", Long.valueOf(time), str, str2);
        }
    }

    @Override // com.facebook.imagepipeline.listener.RequestListener
    public synchronized void onRequestCancellation(String str) {
        rt0.f(str, "requestId");
        if (FLog.isLoggable(2)) {
            Long lRemove = this.requestStartTimeMap.remove(str);
            Companion companion = Companion;
            long time = companion.getTime();
            FLog.v(TAG, "time %d: onRequestCancellation: {requestId: %s, elapsedTime: %d ms}", Long.valueOf(time), str, Long.valueOf(companion.getElapsedTime(lRemove, time)));
        }
    }

    @Override // com.facebook.imagepipeline.listener.RequestListener
    public synchronized void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z) {
        rt0.f(imageRequest, "request");
        rt0.f(str, "requestId");
        rt0.f(th, "throwable");
        if (FLog.isLoggable(5)) {
            Long lRemove = this.requestStartTimeMap.remove(str);
            Companion companion = Companion;
            long time = companion.getTime();
            FLog.w(TAG, "time %d: onRequestFailure: {requestId: %s, elapsedTime: %d ms, throwable: %s}", Long.valueOf(time), str, Long.valueOf(companion.getElapsedTime(lRemove, time)), th.toString());
        }
    }

    @Override // com.facebook.imagepipeline.listener.RequestListener
    public synchronized void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z) {
        rt0.f(imageRequest, "request");
        rt0.f(obj, "callerContextObject");
        rt0.f(str, "requestId");
        if (FLog.isLoggable(2)) {
            Companion companion = Companion;
            FLog.v(TAG, "time %d: onRequestSubmit: {requestId: %s, callerContext: %s, isPrefetch: %b}", Long.valueOf(companion.getTime()), str, obj, Boolean.valueOf(z));
            this.requestStartTimeMap.put(str, Long.valueOf(companion.getTime()));
        }
    }

    @Override // com.facebook.imagepipeline.listener.RequestListener
    public synchronized void onRequestSuccess(ImageRequest imageRequest, String str, boolean z) {
        rt0.f(imageRequest, "request");
        rt0.f(str, "requestId");
        if (FLog.isLoggable(2)) {
            Long lRemove = this.requestStartTimeMap.remove(str);
            Companion companion = Companion;
            long time = companion.getTime();
            FLog.v(TAG, "time %d: onRequestSuccess: {requestId: %s, elapsedTime: %d ms}", Long.valueOf(time), str, Long.valueOf(companion.getElapsedTime(lRemove, time)));
        }
    }

    @Override // com.facebook.imagepipeline.producers.ProducerListener
    public synchronized void onUltimateProducerReached(String str, String str2, boolean z) {
        rt0.f(str, "requestId");
        rt0.f(str2, "producerName");
        if (FLog.isLoggable(2)) {
            Long lRemove = this.producerStartTimeMap.remove(Pair.create(str, str2));
            Companion companion = Companion;
            long time = companion.getTime();
            FLog.v(TAG, "time %d: onUltimateProducerReached: {requestId: %s, producer: %s, elapsedTime: %d ms, success: %b}", Long.valueOf(time), str, str2, Long.valueOf(companion.getElapsedTime(lRemove, time)), Boolean.valueOf(z));
        }
    }

    @Override // com.facebook.imagepipeline.producers.ProducerListener
    public boolean requiresExtraMap(String str) {
        rt0.f(str, "id");
        return FLog.isLoggable(2);
    }
}

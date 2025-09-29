package okhttp3.internal.cache;

import defpackage.pi2;
import defpackage.rt0;
import defpackage.u01;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import okhttp3.internal.cache.DiskLruCache;

/* loaded from: classes2.dex */
public final class DiskLruCache$Editor$newSink$1$1 extends u01 implements Function1<IOException, pi2> {
    final /* synthetic */ DiskLruCache this$0;
    final /* synthetic */ DiskLruCache.Editor this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiskLruCache$Editor$newSink$1$1(DiskLruCache diskLruCache, DiskLruCache.Editor editor) {
        super(1);
        this.this$0 = diskLruCache;
        this.this$1 = editor;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ pi2 invoke(IOException iOException) {
        invoke2(iOException);
        return pi2.a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(IOException iOException) {
        rt0.f(iOException, "it");
        DiskLruCache diskLruCache = this.this$0;
        DiskLruCache.Editor editor = this.this$1;
        synchronized (diskLruCache) {
            editor.detach$okhttp();
            pi2 pi2Var = pi2.a;
        }
    }
}

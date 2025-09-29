package defpackage;

import android.os.IBinder;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.services.FileDownloadService;
import defpackage.an0;
import defpackage.bn0;

/* loaded from: classes2.dex */
public class pd0 extends gc {

    public static class a extends an0.a {
        @Override // defpackage.an0
        public void q(MessageSnapshot messageSnapshot) {
            ua1.a().b(messageSnapshot);
        }
    }

    public pd0() {
        super(FileDownloadService.SeparateProcessService.class);
    }

    @Override // defpackage.gc
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public bn0 a(IBinder iBinder) {
        return bn0.a.y(iBinder);
    }

    @Override // defpackage.gc
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public a b() {
        return new a();
    }

    @Override // defpackage.gc
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void c(bn0 bn0Var, a aVar) {
        bn0Var.s(aVar);
    }

    @Override // defpackage.gc
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void e(bn0 bn0Var, a aVar) {
        bn0Var.l(aVar);
    }
}

package defpackage;

import com.liulishuo.filedownloader.services.FileDownloadService;
import defpackage.lb0;
import defpackage.u50;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class od0 implements dn0, lb0.a {
    public static final Class c = FileDownloadService.SharedMainProcessService.class;
    public final ArrayList a = new ArrayList();
    public lb0 b;

    @Override // lb0.a
    public void a(lb0 lb0Var) {
        this.b = lb0Var;
        List list = (List) this.a.clone();
        this.a.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ad0.d().a(new u50(u50.a.connected, c));
    }

    @Override // lb0.a
    public void onDisconnected() {
        this.b = null;
        ad0.d().a(new u50(u50.a.disconnected, c));
    }
}

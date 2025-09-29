package defpackage;

import android.content.Context;
import android.widget.TextView;
import defpackage.a91;
import defpackage.b91;
import defpackage.e91;
import defpackage.u81;
import defpackage.vj1;
import defpackage.w81;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public class v81 implements u81.a {
    public final Context a;
    public final List b = new ArrayList(3);
    public TextView.BufferType c = TextView.BufferType.SPANNABLE;
    public boolean d = true;

    public v81(Context context) {
        this.a = context;
    }

    public static List b(List list) {
        return new hw1(list).b();
    }

    @Override // u81.a
    public u81.a a(y81 y81Var) {
        this.b.add(y81Var);
        return this;
    }

    @Override // u81.a
    public u81 build() {
        if (this.b.isEmpty()) {
            throw new IllegalStateException("No plugins were added to this builder. Use #usePlugin method to add them");
        }
        List<y81> listB = b(this.b);
        vj1.b bVar = new vj1.b();
        b91.a aVarI = b91.i(this.a);
        w81.b bVar2 = new w81.b();
        e91.a aVar = new e91.a();
        a91.a aVar2 = new a91.a();
        for (y81 y81Var : listB) {
            y81Var.g(bVar);
            y81Var.a(aVarI);
            y81Var.b(bVar2);
            y81Var.k(aVar);
            y81Var.h(aVar2);
        }
        w81 w81VarH = bVar2.h(aVarI.z(), aVar2.build());
        return new x81(this.c, null, bVar.f(), d91.b(aVar, w81VarH), w81VarH, Collections.unmodifiableList(listB), this.d);
    }
}

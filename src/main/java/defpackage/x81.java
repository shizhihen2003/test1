package defpackage;

import android.text.Spanned;
import android.widget.TextView;
import defpackage.u81;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class x81 extends u81 {
    public final TextView.BufferType a;
    public final vj1 b;
    public final d91 c;
    public final w81 d;
    public final List e;
    public final boolean f;

    public x81(TextView.BufferType bufferType, u81.b bVar, vj1 vj1Var, d91 d91Var, w81 w81Var, List list, boolean z) {
        this.a = bufferType;
        this.b = vj1Var;
        this.c = d91Var;
        this.d = w81Var;
        this.e = list;
        this.f = z;
    }

    @Override // defpackage.u81
    public oe1 c(String str) {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            str = ((y81) it.next()).c(str);
        }
        return this.b.b(str);
    }

    @Override // defpackage.u81
    public Spanned d(oe1 oe1Var) {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((y81) it.next()).e(oe1Var);
        }
        c91 c91VarA = this.c.a();
        oe1Var.a(c91VarA);
        Iterator it2 = this.e.iterator();
        while (it2.hasNext()) {
            ((y81) it2.next()).f(oe1Var, c91VarA);
        }
        return c91VarA.builder().l();
    }

    @Override // defpackage.u81
    public void e(TextView textView, Spanned spanned) {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((y81) it.next()).j(textView, spanned);
        }
        textView.setText(spanned, this.a);
        Iterator it2 = this.e.iterator();
        while (it2.hasNext()) {
            ((y81) it2.next()).i(textView);
        }
    }
}

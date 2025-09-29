package defpackage;

import defpackage.om1;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class nm1 {
    public int a;
    public ArrayList b;
    public om1.c c;

    public nm1(om1.c cVar, om1.d dVar, int i, ArrayList arrayList) {
        new ArrayList();
        this.c = cVar;
        this.a = i;
        this.b = arrayList;
    }

    public static nm1 a(om1.c cVar, om1.d dVar, int i, ArrayList arrayList) {
        return new nm1(cVar, dVar, i, arrayList);
    }

    public ArrayList b() {
        return this.b;
    }

    public om1.c c() {
        return this.c;
    }
}

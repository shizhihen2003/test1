package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.Comparator;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class jt2 extends View {
    public tr2 a;
    public CopyOnWriteArrayList b;
    public a c;
    public CopyOnWriteArrayList d;

    public class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            df2.a(obj);
            df2.a(obj2);
            return 0;
        }

        public /* synthetic */ a(jt2 jt2Var, byte b) {
            this();
        }
    }

    public jt2(Context context, tr2 tr2Var) {
        super(context);
        this.b = new CopyOnWriteArrayList();
        this.c = new a(this, (byte) 0);
        this.d = new CopyOnWriteArrayList();
        this.a = tr2Var;
    }

    public final void a(Canvas canvas) {
        Iterator it = this.b.iterator();
        if (it.hasNext()) {
            df2.a(it.next());
            throw null;
        }
    }

    public final boolean b() {
        return this.b.size() > 0;
    }

    public final void c() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            df2.a(it.next());
        }
        this.b.clear();
    }

    public final void d() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            df2.a(it.next());
        }
    }

    public final void e() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            df2.a(it.next());
        }
    }

    public final void f() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            df2.a(it.next());
        }
    }

    public final void g() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            df2.a(it.next());
        }
    }
}

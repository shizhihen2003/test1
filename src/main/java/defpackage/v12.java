package defpackage;

import com.facebook.react.uimanager.ViewProps;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public abstract class v12 extends u12 {

    public static final class a implements Iterable, jz0 {
        public final /* synthetic */ n12 a;

        public a(n12 n12Var) {
            this.a = n12Var;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.a.iterator();
        }
    }

    public static final class b extends u01 implements Function1 {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj == null);
        }
    }

    public static Iterable f(n12 n12Var) {
        rt0.f(n12Var, "<this>");
        return new a(n12Var);
    }

    public static n12 g(n12 n12Var, int i) {
        rt0.f(n12Var, "<this>");
        if (i >= 0) {
            return i == 0 ? n12Var : n12Var instanceof c70 ? ((c70) n12Var).a(i) : new y60(n12Var, i);
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    public static final n12 h(n12 n12Var, Function1 function1) {
        rt0.f(n12Var, "<this>");
        rt0.f(function1, "predicate");
        return new me0(n12Var, false, function1);
    }

    public static final n12 i(n12 n12Var) {
        rt0.f(n12Var, "<this>");
        n12 n12VarH = h(n12Var, b.a);
        rt0.d(n12VarH, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return n12VarH;
    }

    public static Object j(n12 n12Var) {
        rt0.f(n12Var, "<this>");
        Iterator it = n12Var.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static final Appendable k(n12 n12Var, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) throws IOException {
        rt0.f(n12Var, "<this>");
        rt0.f(appendable, "buffer");
        rt0.f(charSequence, "separator");
        rt0.f(charSequence2, "prefix");
        rt0.f(charSequence3, "postfix");
        rt0.f(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i2 = 0;
        for (Object obj : n12Var) {
            i2++;
            if (i2 > 1) {
                appendable.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            r72.a(appendable, obj, function1);
        }
        if (i >= 0 && i2 > i) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final String l(n12 n12Var, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) {
        rt0.f(n12Var, "<this>");
        rt0.f(charSequence, "separator");
        rt0.f(charSequence2, "prefix");
        rt0.f(charSequence3, "postfix");
        rt0.f(charSequence4, "truncated");
        String string = ((StringBuilder) k(n12Var, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, function1)).toString();
        rt0.e(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String m(n12 n12Var, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        if ((i2 & 8) != 0) {
            i = -1;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            function1 = null;
        }
        return l(n12Var, charSequence, charSequence5, charSequence6, i3, charSequence7, function1);
    }

    public static n12 n(n12 n12Var, Function1 function1) {
        rt0.f(n12Var, "<this>");
        rt0.f(function1, ViewProps.TRANSFORM);
        return new cg2(n12Var, function1);
    }

    public static n12 o(n12 n12Var, Function1 function1) {
        rt0.f(n12Var, "<this>");
        rt0.f(function1, ViewProps.TRANSFORM);
        return i(new cg2(n12Var, function1));
    }

    public static List p(n12 n12Var) {
        rt0.f(n12Var, "<this>");
        Iterator it = n12Var.iterator();
        if (!it.hasNext()) {
            return nt.g();
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return mt.b(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}

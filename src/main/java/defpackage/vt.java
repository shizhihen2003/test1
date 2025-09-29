package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public abstract class vt extends ut {

    public static final class a implements n12 {
        public final /* synthetic */ Iterable a;

        public a(Iterable iterable) {
            this.a = iterable;
        }

        @Override // defpackage.n12
        public Iterator iterator() {
            return this.a.iterator();
        }
    }

    public static final class b extends u01 implements Function0 {
        public final /* synthetic */ Iterable a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Iterable iterable) {
            super(0);
            this.a = iterable;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Iterator invoke() {
            return this.a.iterator();
        }
    }

    public static final Object A(Iterable iterable) {
        rt0.f(iterable, "<this>");
        if (iterable instanceof List) {
            return B((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static Object B(List list) {
        rt0.f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static Object C(List list) {
        rt0.f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object D(List list, int i) {
        rt0.f(list, "<this>");
        if (i < 0 || i > nt.h(list)) {
            return null;
        }
        return list.get(i);
    }

    public static final int E(Iterable iterable, Object obj) {
        rt0.f(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(obj);
        }
        int i = 0;
        for (Object obj2 : iterable) {
            if (i < 0) {
                nt.o();
            }
            if (rt0.a(obj, obj2)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final Appendable F(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) throws IOException {
        rt0.f(iterable, "<this>");
        rt0.f(appendable, "buffer");
        rt0.f(charSequence, "separator");
        rt0.f(charSequence2, "prefix");
        rt0.f(charSequence3, "postfix");
        rt0.f(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i2 = 0;
        for (Object obj : iterable) {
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

    public static final String H(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) {
        rt0.f(iterable, "<this>");
        rt0.f(charSequence, "separator");
        rt0.f(charSequence2, "prefix");
        rt0.f(charSequence3, "postfix");
        rt0.f(charSequence4, "truncated");
        String string = ((StringBuilder) F(iterable, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, function1)).toString();
        rt0.e(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String I(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1, int i2, Object obj) {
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
        return H(iterable, charSequence, charSequence5, charSequence6, i3, charSequence7, function1);
    }

    public static Object J(List list) {
        rt0.f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(nt.h(list));
    }

    public static List K(Collection collection, Iterable iterable) {
        rt0.f(collection, "<this>");
        rt0.f(iterable, "elements");
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            st.t(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static List L(Collection collection, Object obj) {
        rt0.f(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static Object M(Iterable iterable) {
        rt0.f(iterable, "<this>");
        if (iterable instanceof List) {
            return N((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    public static final Object N(List list) {
        rt0.f(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    public static List O(Iterable iterable, Comparator comparator) {
        rt0.f(iterable, "<this>");
        rt0.f(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List listS = S(iterable);
            rt.s(listS, comparator);
            return listS;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return R(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        b9.n(array, comparator);
        return b9.c(array);
    }

    public static List P(Iterable iterable, int i) {
        rt0.f(iterable, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return nt.g();
        }
        if (iterable instanceof Collection) {
            if (i >= ((Collection) iterable).size()) {
                return R(iterable);
            }
            if (i == 1) {
                return mt.b(A(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator it = iterable.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return nt.l(arrayList);
    }

    public static final Collection Q(Iterable iterable, Collection collection) {
        rt0.f(iterable, "<this>");
        rt0.f(collection, "destination");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
        return collection;
    }

    public static List R(Iterable iterable) {
        rt0.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return nt.l(S(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return nt.g();
        }
        if (size != 1) {
            return T(collection);
        }
        return mt.b(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static final List S(Iterable iterable) {
        rt0.f(iterable, "<this>");
        return iterable instanceof Collection ? T((Collection) iterable) : (List) Q(iterable, new ArrayList());
    }

    public static List T(Collection collection) {
        rt0.f(collection, "<this>");
        return new ArrayList(collection);
    }

    public static Set U(Iterable iterable) {
        rt0.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return q22.c((Set) Q(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return q22.b();
        }
        if (size != 1) {
            return (Set) Q(iterable, new LinkedHashSet(k81.a(collection.size())));
        }
        return p22.a(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static Iterable V(Iterable iterable) {
        rt0.f(iterable, "<this>");
        return new yr0(new b(iterable));
    }

    public static List W(Iterable iterable, Iterable iterable2) {
        rt0.f(iterable, "<this>");
        rt0.f(iterable2, "other");
        Iterator it = iterable.iterator();
        Iterator it2 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(ot.p(iterable, 10), ot.p(iterable2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(tg2.a(it.next(), it2.next()));
        }
        return arrayList;
    }

    public static n12 w(Iterable iterable) {
        rt0.f(iterable, "<this>");
        return new a(iterable);
    }

    public static boolean x(Iterable iterable, Object obj) {
        rt0.f(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).contains(obj) : E(iterable, obj) >= 0;
    }

    public static List y(List list, int i) {
        rt0.f(list, "<this>");
        if (i >= 0) {
            return P(list, xr1.c(list.size() - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    public static Collection z(Iterable iterable, Collection collection) {
        rt0.f(iterable, "<this>");
        rt0.f(collection, "destination");
        for (Object obj : iterable) {
            if (obj != null) {
                collection.add(obj);
            }
        }
        return collection;
    }
}

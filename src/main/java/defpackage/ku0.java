package defpackage;

import defpackage.su0;
import java.io.IOException;
import java.io.NotActiveException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public class ku0 extends ju0 implements List, Cloneable, RandomAccess, Serializable {
    private static final long serialVersionUID = 1;
    public final List n;
    public transient Object p;
    public transient Type q;

    public ku0() {
        this.n = new ArrayList();
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        su0.a.a();
        if (su0.a.a != null && !su0.a.b) {
            try {
                new su0.a(objectInputStream).defaultReadObject();
                return;
            } catch (NotActiveException unused) {
            }
        }
        objectInputStream.defaultReadObject();
        for (Object obj : this.n) {
            if (obj != null) {
                String name = obj.getClass().getName();
                if (bh2.Q(name) == null) {
                    wj1.y.h(name, null);
                }
            }
        }
    }

    public Object A() {
        return this.p;
    }

    public void B(Type type) {
        this.q = type;
    }

    public void C(Object obj) {
        this.p = obj;
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        return this.n.add(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        return this.n.addAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.n.clear();
    }

    public Object clone() {
        return new ku0(new ArrayList(this.n));
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return this.n.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        return this.n.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object obj) {
        return this.n.equals(obj);
    }

    @Override // java.util.List
    public Object get(int i) {
        return this.n.get(i);
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return this.n.hashCode();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return this.n.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.n.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.n.iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return this.n.lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return this.n.listIterator();
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        return this.n.remove(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        return this.n.removeAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        return this.n.retainAll(collection);
    }

    @Override // java.util.List
    public Object set(int i, Object obj) {
        if (i == -1) {
            this.n.add(obj);
            return null;
        }
        if (this.n.size() > i) {
            return this.n.set(i, obj);
        }
        for (int size = this.n.size(); size < i; size++) {
            this.n.add(null);
        }
        this.n.add(obj);
        return null;
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return this.n.size();
    }

    @Override // java.util.List
    public List subList(int i, int i2) {
        return this.n.subList(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return this.n.toArray();
    }

    public Type x() {
        return this.q;
    }

    public Integer y(int i) {
        return bh2.t(get(i));
    }

    public Long z(int i) {
        return bh2.w(get(i));
    }

    @Override // java.util.List
    public void add(int i, Object obj) {
        this.n.add(i, obj);
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection collection) {
        return this.n.addAll(i, collection);
    }

    @Override // java.util.List
    public ListIterator listIterator(int i) {
        return this.n.listIterator(i);
    }

    @Override // java.util.List
    public Object remove(int i) {
        return this.n.remove(i);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return this.n.toArray(objArr);
    }

    public ku0(List list) {
        if (list == null) {
            throw new IllegalArgumentException("list is null.");
        }
        this.n = list;
    }

    public ku0(int i) {
        this.n = new ArrayList(i);
    }
}

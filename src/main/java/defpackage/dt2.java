package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public class dt2 implements List {
    public LinkedList a = new LinkedList();

    @Override // java.util.List
    public synchronized void add(int i, Object obj) {
        this.a.add(i, obj);
    }

    @Override // java.util.List, java.util.Collection
    public synchronized boolean addAll(Collection collection) {
        return this.a.addAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public synchronized void clear() {
        this.a.clear();
    }

    @Override // java.util.List, java.util.Collection
    public synchronized boolean contains(Object obj) {
        return this.a.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public synchronized boolean containsAll(Collection collection) {
        return this.a.containsAll(collection);
    }

    public final synchronized void d(Object obj) {
        add(obj);
    }

    @Override // java.util.List
    public synchronized Object get(int i) {
        Object obj;
        try {
            obj = this.a.get(i);
        } catch (Exception e) {
            ut2.j(e, "SyncList", "get");
            obj = null;
        }
        return obj;
    }

    @Override // java.util.List
    public synchronized int indexOf(Object obj) {
        return this.a.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public synchronized boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public synchronized Iterator iterator() {
        return this.a.listIterator();
    }

    @Override // java.util.List
    public synchronized int lastIndexOf(Object obj) {
        return this.a.lastIndexOf(obj);
    }

    @Override // java.util.List
    public synchronized ListIterator listIterator() {
        return this.a.listIterator();
    }

    @Override // java.util.List
    public synchronized Object remove(int i) {
        return this.a.remove(i);
    }

    @Override // java.util.List, java.util.Collection
    public synchronized boolean removeAll(Collection collection) {
        return this.a.removeAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public synchronized boolean retainAll(Collection collection) {
        return this.a.retainAll(collection);
    }

    @Override // java.util.List
    public synchronized Object set(int i, Object obj) {
        return this.a.set(i, obj);
    }

    @Override // java.util.List, java.util.Collection
    public synchronized int size() {
        return this.a.size();
    }

    @Override // java.util.List
    public synchronized List subList(int i, int i2) {
        return this.a.subList(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public synchronized Object[] toArray() {
        return this.a.toArray();
    }

    @Override // java.util.List
    public synchronized boolean addAll(int i, Collection collection) {
        return this.a.addAll(i, collection);
    }

    @Override // java.util.List
    public synchronized ListIterator listIterator(int i) {
        return this.a.listIterator(i);
    }

    @Override // java.util.List, java.util.Collection
    public synchronized boolean remove(Object obj) {
        return this.a.remove(obj);
    }

    @Override // java.util.List, java.util.Collection
    public synchronized Object[] toArray(Object[] objArr) {
        return this.a.toArray(objArr);
    }

    @Override // java.util.List, java.util.Collection
    public synchronized boolean add(Object obj) {
        try {
        } catch (Throwable unused) {
            return true;
        }
        return this.a.add(obj);
    }
}

package cn.leancloud.session;

import cn.leancloud.cache.SystemSetting;
import cn.leancloud.core.AppConfiguration;
import cn.leancloud.json.JSON;
import cn.leancloud.utils.StringUtil;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes.dex */
public class PersistentQueue<E> implements Queue<E> {
    private static final String MESSAGE_ZONE = "com.avoscloud.chat.message";
    private static final String QUEUE_KEY = "com.avoscloud.chat.message.queue";
    Queue<E> messages = new ConcurrentLinkedQueue();
    private final String queueKey;
    private final Class<E> type;

    public interface HasId {
        String getId();

        void setId(String str);
    }

    public PersistentQueue(String str, Class<E> cls) {
        this.type = cls;
        this.queueKey = "com.avoscloud.chat.message.queue." + str;
        LinkedList<E> linkedListRestoreMessageQueue = restoreMessageQueue();
        if (linkedListRestoreMessageQueue == null || linkedListRestoreMessageQueue.isEmpty()) {
            return;
        }
        this.messages.addAll(linkedListRestoreMessageQueue);
    }

    private synchronized LinkedList<E> restoreMessageQueue() {
        LinkedList<E> linkedList;
        linkedList = new LinkedList<>();
        SystemSetting defaultSetting = AppConfiguration.getDefaultSetting();
        String string = defaultSetting.getString(MESSAGE_ZONE, this.queueKey, null);
        if (!StringUtil.isEmpty(string)) {
            try {
                linkedList.addAll(JSON.parseArray(string, this.type));
            } catch (Exception unused) {
                defaultSetting.removeKey(MESSAGE_ZONE, this.queueKey);
            }
        }
        return linkedList;
    }

    private void storeMessageQueue() {
        AppConfiguration.getDefaultSetting().saveString(MESSAGE_ZONE, this.queueKey, JSON.toJSONString(this.messages));
    }

    @Override // java.util.Queue, java.util.Collection
    public boolean add(E e) {
        boolean zAdd = this.messages.add(e);
        storeMessageQueue();
        return zAdd;
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        boolean zAddAll = this.messages.addAll(collection);
        storeMessageQueue();
        return zAddAll;
    }

    @Override // java.util.Collection
    public void clear() {
        this.messages.clear();
        storeMessageQueue();
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return this.messages.contains(obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        return this.messages.containsAll(collection);
    }

    @Override // java.util.Queue
    public E element() {
        E eElement = this.messages.element();
        storeMessageQueue();
        return eElement;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.messages.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return this.messages.iterator();
    }

    @Override // java.util.Queue
    public boolean offer(E e) {
        boolean zOffer = this.messages.offer(e);
        storeMessageQueue();
        return zOffer;
    }

    @Override // java.util.Queue
    public E peek() {
        return this.messages.peek();
    }

    @Override // java.util.Queue
    public E poll() {
        E ePoll = this.messages.poll();
        storeMessageQueue();
        return ePoll;
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        boolean zRemove = this.messages.remove(obj);
        storeMessageQueue();
        return zRemove;
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        boolean zRemoveAll = this.messages.removeAll(collection);
        storeMessageQueue();
        return zRemoveAll;
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        boolean zRetainAll = this.messages.retainAll(collection);
        storeMessageQueue();
        return zRetainAll;
    }

    @Override // java.util.Collection
    public int size() {
        return this.messages.size();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return this.messages.toArray();
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) this.messages.toArray(tArr);
    }

    @Override // java.util.Queue
    public E remove() {
        E eRemove = this.messages.remove();
        storeMessageQueue();
        return eRemove;
    }
}

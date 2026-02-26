package com.taobao.tao.log;

import java.util.Iterator;

/* loaded from: classes.dex */
public class ConcurrentLRUCache<T> implements Iterable<T> {
    private final Object[] elements;
    private final int maxSize;
    private volatile int next = 0;
    private volatile int count = 0;

    /* loaded from: classes5.dex */
    public static class PageIterator<T> implements Iterator<T> {
        private int left;
        private final Object[] mCopyElements;
        private final int mCopyMaxSize;
        private final int next;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.left > 0;
        }

        @Override // java.util.Iterator
        public T next() {
            Object[] objArr = this.mCopyElements;
            int i11 = this.next;
            int i12 = this.left;
            int i13 = this.mCopyMaxSize;
            T t11 = (T) objArr[((i11 - i12) + i13) % i13];
            this.left = i12 - 1;
            return t11;
        }

        private PageIterator(Object[] objArr, int i11, int i12, int i13) {
            Object[] objArr2 = new Object[i12];
            this.mCopyElements = objArr2;
            System.arraycopy(objArr, 0, objArr2, 0, i12);
            this.mCopyMaxSize = i11;
            this.left = i12;
            this.next = i13;
        }
    }

    public ConcurrentLRUCache(int i11) {
        this.elements = new Object[i11];
        this.maxSize = i11;
    }

    public T add(T t11) {
        T t12;
        synchronized (this) {
            try {
                t12 = (T) this.elements[this.next];
                this.elements[this.next] = t11;
                int i11 = this.next + 1;
                this.next = i11;
                this.next = i11 % this.maxSize;
                if (this.count < this.maxSize) {
                    this.count++;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t12;
    }

    public void clear() {
        synchronized (this) {
            for (int i11 = 0; i11 < this.count; i11++) {
                try {
                    this.elements[i11] = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.count = 0;
            this.next = 0;
        }
    }

    public boolean isEmpty() {
        return this.count == 0;
    }

    public boolean isFull() {
        return this.count == this.maxSize;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        PageIterator pageIterator;
        synchronized (this) {
            pageIterator = new PageIterator(this.elements, this.maxSize, this.count, this.next);
        }
        return pageIterator;
    }

    public int size() {
        return this.count;
    }
}

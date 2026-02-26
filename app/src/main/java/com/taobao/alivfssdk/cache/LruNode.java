package com.taobao.alivfssdk.cache;

/* loaded from: classes5.dex */
public class LruNode<K, V> {
    public boolean isColdNode;
    public boolean isPreEvicted;
    public K key;
    public LruNode<K, V> next;
    public LruNode<K, V> prev;
    public int size;
    public boolean unlinked;
    public V value;
    public int visitCount;

    public LruNode(K k11, V v11, int i11) {
        reset(k11, v11, i11);
    }

    public void insertBefore(LruNode<K, V> lruNode) {
        LruNode<K, V> lruNode2 = this.prev;
        if (lruNode2 != null && lruNode2 != this) {
            lruNode2.next = this.next;
        }
        LruNode<K, V> lruNode3 = this.next;
        if (lruNode3 != null && lruNode3 != this) {
            lruNode3.prev = lruNode2;
        }
        this.next = lruNode;
        LruNode<K, V> lruNode4 = lruNode.prev;
        if (lruNode4 != null) {
            lruNode4.next = this;
        }
        this.prev = lruNode4;
        lruNode.prev = this;
    }

    public void reset(K k11, V v11, int i11) {
        this.key = k11;
        this.value = v11;
        this.visitCount = 1;
        this.size = i11;
    }

    public String toString() {
        return "LruNode@" + hashCode() + "[key:" + this.key + ", value:" + this.value + ", visitCount:" + this.visitCount + ", size:" + this.size + ", isColdNode:" + this.isColdNode + ", unlinked:" + this.unlinked + "]";
    }

    public void unlink() {
        LruNode<K, V> lruNode = this.next;
        if (lruNode != null) {
            lruNode.prev = this.prev;
        }
        LruNode<K, V> lruNode2 = this.prev;
        if (lruNode2 != null) {
            lruNode2.next = lruNode;
        }
        this.prev = null;
        this.next = null;
        this.unlinked = true;
    }
}

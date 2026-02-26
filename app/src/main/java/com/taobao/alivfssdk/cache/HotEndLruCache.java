package com.taobao.alivfssdk.cache;

import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes5.dex */
public class HotEndLruCache<K, V> implements LruCache<K, V> {
    private static final int UPGRADE_HOTEND_THRESHOLD = 2;
    private int HOT_LIMIT_SIZE;
    private int MAX_LIMIT_SIZE;
    private int MAX_PRE_EVICTED_SIZE;
    private LruNode<K, V> mColdHead;
    private int mCurrSize;
    private int mEvictCount;
    private int mHitCount;
    private LruNode<K, V> mHotHead;
    private int mHotSize;
    private final HashMap<K, LruNode<K, V>> mLocationMap;
    private int mMissCount;
    private int mPreEvictedSize;
    private int mSizeWhenLastPreEvict;

    public HotEndLruCache(int i11, float f11) {
        resize(i11, f11);
        this.mLocationMap = new HashMap<>();
    }

    private void checkMaxSizes() {
    }

    private void makeNewColdHead(LruNode<K, V> lruNode) {
        LruNode<K, V> lruNode2 = this.mColdHead;
        if (lruNode2 != null) {
            lruNode.insertBefore(lruNode2);
        }
        resetColdHead(lruNode, true);
    }

    private void makeNewHotHead(LruNode<K, V> lruNode) {
        LruNode<K, V> lruNode2;
        LruNode<K, V> lruNode3 = this.mHotHead;
        if (lruNode3 != null) {
            lruNode.insertBefore(lruNode3);
        } else {
            lruNode.prev = lruNode;
            lruNode.next = lruNode;
        }
        boolean z11 = this.mColdHead == this.mHotHead;
        resetHotHead(lruNode, true);
        int i11 = this.mHotSize;
        if (i11 <= this.HOT_LIMIT_SIZE || (lruNode2 = this.mColdHead) == null) {
            return;
        }
        if (z11 && lruNode2.prev != lruNode2) {
            this.mHotSize = i11 - lruNode2.size;
            lruNode2.isColdNode = true;
        }
        resetColdHead(lruNode2.prev);
    }

    private void onAddNewNode(LruNode<K, V> lruNode) {
        if (lruNode != null) {
            this.mCurrSize += lruNode.size;
        }
    }

    private void onRemoveNode(LruNode<K, V> lruNode) {
        if (lruNode != null) {
            int i11 = this.mCurrSize;
            int i12 = lruNode.size;
            this.mCurrSize = i11 - i12;
            if (lruNode.isColdNode) {
                return;
            }
            this.mHotSize -= i12;
        }
    }

    private synchronized void preTrimToMaxSize(boolean z11) {
        try {
            LruNode<K, V> lruNode = this.mHotHead;
            if (lruNode != null && (z11 || this.mCurrSize > this.mSizeWhenLastPreEvict)) {
                LruNode<K, V> lruNode2 = lruNode.prev;
                LruNode<K, V> lruNode3 = lruNode2;
                while (this.mPreEvictedSize < this.MAX_PRE_EVICTED_SIZE) {
                    if (lruNode3.visitCount < 2) {
                        onPreEvictedStateChange(true, (LruNode) lruNode3, true);
                    }
                    lruNode3 = lruNode3.prev;
                    if (lruNode3 == lruNode2) {
                        break;
                    }
                }
                this.mSizeWhenLastPreEvict = this.mCurrSize;
            }
        } finally {
        }
    }

    private void remove(LruNode<K, V> lruNode) {
        LruNode<K, V> lruNode2 = lruNode.next;
        if (lruNode2 == lruNode) {
            resetHotHead(null);
            resetColdHead(null);
        } else {
            lruNode2.prev = lruNode.prev;
            lruNode.prev.next = lruNode2;
            if (this.mHotHead == lruNode) {
                resetHotHead(lruNode.next);
            }
            if (this.mColdHead == lruNode) {
                resetColdHead(lruNode.next);
            }
        }
        onRemoveNode(lruNode);
    }

    private boolean resetColdHead(LruNode<K, V> lruNode) {
        return resetColdHead(lruNode, false);
    }

    private void resetHotHead(LruNode<K, V> lruNode) {
        resetHotHead(lruNode, false);
    }

    public void board(String str) {
    }

    @Override // com.taobao.alivfssdk.cache.LruCache
    public synchronized void clear() {
        this.mLocationMap.clear();
        resetHotHead(null);
        resetColdHead(null);
        this.mCurrSize = 0;
        this.mHotSize = 0;
        this.mPreEvictedSize = 0;
        this.mSizeWhenLastPreEvict = 0;
    }

    public final synchronized boolean contains(K k11) {
        return this.mLocationMap.containsKey(k11);
    }

    @Override // com.taobao.alivfssdk.cache.LruCache
    public final synchronized int count() {
        return this.mLocationMap.size();
    }

    @Override // com.taobao.alivfssdk.cache.LruCache
    public V get(K k11) {
        LruNode<K, V> lruNode;
        synchronized (this) {
            try {
                lruNode = this.mLocationMap.get(k11);
                if (lruNode != null) {
                    int i11 = lruNode.visitCount;
                    lruNode.visitCount = i11 < 0 ? 1 : i11 + 1;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (lruNode == null) {
            this.mMissCount++;
            return null;
        }
        onPreEvictedStateChange(false, (LruNode) lruNode, true);
        this.mHitCount++;
        return lruNode.value;
    }

    public final synchronized int getColdEndCount() {
        int i11;
        i11 = 0;
        for (LruNode<K, V> lruNode = this.mColdHead; lruNode != null; lruNode = lruNode.next) {
            if (lruNode == this.mHotHead) {
                break;
            }
            i11++;
        }
        return i11;
    }

    public final int getHotEndCount() {
        return count() - getColdEndCount();
    }

    public int getSize(V v11) {
        return 1;
    }

    @Override // com.taobao.alivfssdk.cache.LruCache
    public final synchronized float hotPercent() {
        return this.HOT_LIMIT_SIZE / this.MAX_LIMIT_SIZE;
    }

    @Override // com.taobao.alivfssdk.cache.LruCache
    public final synchronized boolean isEmpty() {
        return this.mHotHead == null;
    }

    public final synchronized int maxPreEvictedSize() {
        return this.MAX_PRE_EVICTED_SIZE;
    }

    @Override // com.taobao.alivfssdk.cache.LruCache
    public final synchronized int maxSize() {
        return this.MAX_LIMIT_SIZE;
    }

    public void onNodeRemoved(boolean z11, K k11, V v11) {
    }

    public void onPreEvictedStateChange(boolean z11, K k11, V v11) {
    }

    @Override // com.taobao.alivfssdk.cache.LruCache
    public boolean put(K k11, V v11) {
        return put(17, k11, v11);
    }

    public synchronized String report() {
        return String.format(Locale.getDefault(), "[HotEndLruCache] %d/%d, hotSize:%d, preEvicted:%d, count:%d, hits:%d, misses:%d, evicts:%d", Integer.valueOf(this.mCurrSize), Integer.valueOf(this.MAX_LIMIT_SIZE), Integer.valueOf(this.mHotSize), Integer.valueOf(this.mPreEvictedSize), Integer.valueOf(count()), Integer.valueOf(this.mHitCount), Integer.valueOf(this.mMissCount), Integer.valueOf(this.mEvictCount));
    }

    @Override // com.taobao.alivfssdk.cache.LruCache
    public void resize(int i11, float f11) {
        if (i11 < 2 || f11 < 0.0f || f11 >= 1.0f) {
            throw new RuntimeException("HotEndLruCache size parameters error");
        }
        synchronized (this) {
            try {
                this.MAX_LIMIT_SIZE = i11;
                int i12 = (int) (i11 * f11);
                this.HOT_LIMIT_SIZE = i12;
                if (i12 < 1) {
                    this.HOT_LIMIT_SIZE = 1;
                } else if (i11 - i12 < 1) {
                    this.HOT_LIMIT_SIZE = i11 - 1;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        checkMaxSizes();
        trimTo(this.MAX_LIMIT_SIZE);
    }

    public synchronized void setPreEvictedMaxSize(int i11) {
        this.MAX_PRE_EVICTED_SIZE = i11;
        checkMaxSizes();
        preTrimToMaxSize(true);
    }

    @Override // com.taobao.alivfssdk.cache.LruCache
    public final synchronized int size() {
        return this.mCurrSize;
    }

    public final String traverse(int i11) {
        return traverseFromHotHead(i11);
    }

    public final synchronized int traverseCount() {
        int i11;
        LruNode<K, V> lruNode = this.mHotHead;
        i11 = 0;
        while (lruNode != null) {
            i11++;
            lruNode = lruNode.next;
            if (lruNode == this.mHotHead) {
                break;
            }
        }
        return i11;
    }

    public final String traverseFromColdHead(int i11) {
        return traverse(this.mColdHead, i11);
    }

    public final String traverseFromHotHead(int i11) {
        return traverse(this.mHotHead, i11);
    }

    public final synchronized int traverseSize() {
        int i11;
        LruNode<K, V> lruNode = this.mHotHead;
        i11 = 0;
        while (lruNode != null) {
            i11 += lruNode.size;
            lruNode = lruNode.next;
            if (lruNode == this.mHotHead) {
                break;
            }
        }
        return i11;
    }

    @Override // com.taobao.alivfssdk.cache.LruCache
    public final boolean trimTo(int i11) {
        LruNode<K, V> lruNode = null;
        while (true) {
            synchronized (this) {
                try {
                    if (this.mCurrSize <= i11) {
                        break;
                    }
                    while (true) {
                        lruNode = this.mHotHead.prev;
                        if (lruNode.visitCount < 2) {
                            break;
                        }
                        lruNode.visitCount = 1;
                        resetHotHead(lruNode);
                        do {
                            int i12 = this.HOT_LIMIT_SIZE;
                            if (i12 <= 0 || this.mHotSize <= i12) {
                                break;
                            }
                        } while (resetColdHead(this.mColdHead.prev));
                    }
                    this.mLocationMap.remove(lruNode.key);
                    remove((LruNode) lruNode);
                    this.mEvictCount++;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            onNodeRemoved(false, (LruNode) lruNode, true);
        }
        return lruNode != null;
    }

    private void onNodeRemoved(boolean z11, LruNode<K, V> lruNode, boolean z12) {
        onPreEvictedStateChange(false, (LruNode) lruNode, z12);
        onNodeRemoved(z11, (boolean) lruNode.key, (K) lruNode.value);
    }

    private void onPreEvictedStateChange(boolean z11, LruNode<K, V> lruNode, boolean z12) {
        boolean z13;
        synchronized (this) {
            try {
                z13 = z11 != lruNode.isPreEvicted;
                if (z13) {
                    lruNode.isPreEvicted = z11;
                    if (z11) {
                        this.mPreEvictedSize += lruNode.size;
                    } else {
                        this.mPreEvictedSize -= lruNode.size;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z13 && z12) {
            onPreEvictedStateChange(z11, (boolean) lruNode.key, (K) lruNode.value);
        }
    }

    private boolean resetColdHead(LruNode<K, V> lruNode, boolean z11) {
        this.mColdHead = lruNode;
        if (lruNode == null || this.mHotHead == lruNode) {
            return false;
        }
        if (!z11 && !lruNode.isColdNode) {
            this.mHotSize -= lruNode.size;
        }
        lruNode.isColdNode = true;
        return true;
    }

    private void resetHotHead(LruNode<K, V> lruNode, boolean z11) {
        if (lruNode != null) {
            if (z11 || lruNode.isColdNode) {
                this.mHotSize += lruNode.size;
            }
            lruNode.isColdNode = false;
        }
        this.mHotHead = lruNode;
    }

    private synchronized String traverse(LruNode lruNode, int i11) {
        if (isEmpty()) {
            return "[NO ELEMENT]";
        }
        StringBuilder sb2 = new StringBuilder();
        LruNode lruNode2 = lruNode;
        for (int i12 = 0; lruNode2 != null && i12 < i11; i12++) {
            if (i12 != 0) {
                sb2.append(" -> ");
            }
            sb2.append(lruNode2.key);
            sb2.append("[");
            sb2.append(lruNode2.size);
            sb2.append(",");
            sb2.append(lruNode2.isColdNode ? "cold" : "hot");
            sb2.append("]");
            lruNode2 = lruNode2.next;
            if (lruNode2 == lruNode) {
                break;
            }
        }
        return sb2.toString();
    }

    @Override // com.taobao.alivfssdk.cache.LruCache
    public boolean put(int i11, K k11, V v11) {
        LruNode<K, V> lruNodePut;
        if (k11 == null || v11 == null) {
            return false;
        }
        LruNode<K, V> lruNode = new LruNode<>(k11, v11, getSize(v11));
        if (i11 == 34) {
            lruNode.visitCount = 2;
        }
        if (lruNode.size > this.MAX_LIMIT_SIZE) {
            return false;
        }
        synchronized (this) {
            try {
                lruNodePut = this.mLocationMap.put(k11, lruNode);
                if (lruNodePut != null) {
                    int i12 = lruNodePut.visitCount;
                    remove((LruNode) lruNodePut);
                    lruNode.visitCount = i12 + 1;
                }
            } finally {
            }
        }
        if (lruNodePut != null) {
            onNodeRemoved(true, (LruNode) lruNodePut, true);
        }
        boolean zTrimTo = trimTo(this.MAX_LIMIT_SIZE - lruNode.size);
        synchronized (this) {
            try {
                if (this.mHotHead == null || this.mColdHead == null || !zTrimTo) {
                    makeNewHotHead(lruNode);
                    onAddNewNode(lruNode);
                    if (this.mColdHead == null && this.mCurrSize > this.HOT_LIMIT_SIZE) {
                        resetColdHead(this.mHotHead.prev);
                    }
                } else {
                    makeNewColdHead(lruNode);
                    onAddNewNode(lruNode);
                }
            } finally {
            }
        }
        preTrimToMaxSize(zTrimTo);
        return true;
    }

    public V remove(K k11, boolean z11) {
        LruNode<K, V> lruNodeRemove;
        synchronized (this) {
            try {
                lruNodeRemove = this.mLocationMap.remove(k11);
                if (lruNodeRemove != null) {
                    lruNodeRemove.visitCount = -1;
                    if (lruNodeRemove.prev != null) {
                        remove((LruNode) lruNodeRemove);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (lruNodeRemove == null) {
            return null;
        }
        onNodeRemoved(false, (LruNode) lruNodeRemove, z11);
        return lruNodeRemove.value;
    }

    public void resize(int i11, float f11, int i12) {
        synchronized (this) {
            this.MAX_PRE_EVICTED_SIZE = i12;
        }
        resize(i11, f11);
        preTrimToMaxSize(true);
    }

    @Override // com.taobao.alivfssdk.cache.LruCache
    public final V remove(K k11) {
        return remove(k11, true);
    }
}

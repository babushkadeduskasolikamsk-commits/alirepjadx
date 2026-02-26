package android.taobao.windvane.util;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class FixedSizeLinkedHashMap<K, V> extends LinkedHashMap<K, V> {
    private static final long serialVersionUID = 2230704826523879449L;
    private Object lock;
    private long maxSize;

    public FixedSizeLinkedHashMap() {
        this.maxSize = 10L;
        this.lock = new Object();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        V v11;
        synchronized (this.lock) {
            v11 = (V) super.get(obj);
        }
        return v11;
    }

    public long getMaxSize() {
        return this.maxSize;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V put(K k11, V v11) {
        V v12;
        synchronized (this.lock) {
            v12 = (V) super.put(k11, v11);
        }
        return v12;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<K, V> entry) {
        return ((long) size()) > this.maxSize;
    }

    public void setMaxSize(long j11) {
        this.maxSize = j11;
    }

    public FixedSizeLinkedHashMap(long j11) {
        this.lock = new Object();
        this.maxSize = j11;
    }
}

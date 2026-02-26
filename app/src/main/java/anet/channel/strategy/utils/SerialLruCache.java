package anet.channel.strategy.utils;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class SerialLruCache<K, V> extends LinkedHashMap<K, V> {
    private static final long serialVersionUID = -4331642331292721006L;
    private int cacheSize;

    public SerialLruCache(int i11) {
        super(i11 + 1, 1.0f, true);
        this.cacheSize = i11;
    }

    public boolean entryRemoved(Map.Entry<K, V> entry) {
        return true;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<K, V> entry) {
        if (size() > this.cacheSize) {
            return entryRemoved(entry);
        }
        return false;
    }
}

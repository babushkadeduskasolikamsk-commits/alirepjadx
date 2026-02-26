package com.aliexpress.imagestrategy.image;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class FixedSizeLinkedHashMap<K, V> extends LinkedHashMap<K, V> {
    private static int MAX_ENTRIES = 20;
    private static final long serialVersionUID = -6024804267792367369L;

    public FixedSizeLinkedHashMap() {
    }

    public static int getMaxSize() {
        return MAX_ENTRIES;
    }

    public static void setMaxSize(int i11) {
        MAX_ENTRIES = i11;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry entry) {
        return size() > MAX_ENTRIES;
    }

    public FixedSizeLinkedHashMap(int i11) {
        setMaxSize(i11);
    }
}

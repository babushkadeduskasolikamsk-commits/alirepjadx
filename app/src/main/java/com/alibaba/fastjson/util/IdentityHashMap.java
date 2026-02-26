package com.alibaba.fastjson.util;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class IdentityHashMap<V> {
    private final Entry<V>[] buckets;
    private final int indexMask;

    public static final class Entry<V> {
        public final int hashCode;
        public final Type key;
        public final Entry<V> next;
        public V value;

        public Entry(Type type, V v11, int i11, Entry<V> entry) {
            this.key = type;
            this.value = v11;
            this.next = entry;
            this.hashCode = i11;
        }
    }

    public IdentityHashMap(int i11) {
        this.indexMask = i11 - 1;
        this.buckets = new Entry[i11];
    }

    public Class findClass(String str) {
        int i11 = 0;
        while (true) {
            Entry<V>[] entryArr = this.buckets;
            if (i11 >= entryArr.length) {
                return null;
            }
            Entry<V> entry = entryArr[i11];
            if (entry != null) {
                for (Entry<V> entry2 = entry; entry2 != null; entry2 = entry2.next) {
                    Type type = entry.key;
                    if (type instanceof Class) {
                        Class cls = (Class) type;
                        if (cls.getName().equals(str)) {
                            return cls;
                        }
                    }
                }
            }
            i11++;
        }
    }

    public final V get(Type type) {
        for (Entry<V> entry = this.buckets[System.identityHashCode(type) & this.indexMask]; entry != null; entry = entry.next) {
            if (type == entry.key) {
                return entry.value;
            }
        }
        return null;
    }

    public boolean put(Type type, V v11) {
        int iIdentityHashCode = System.identityHashCode(type);
        int i11 = this.indexMask & iIdentityHashCode;
        for (Entry<V> entry = this.buckets[i11]; entry != null; entry = entry.next) {
            if (type == entry.key) {
                entry.value = v11;
                return true;
            }
        }
        this.buckets[i11] = new Entry<>(type, v11, iIdentityHashCode, this.buckets[i11]);
        return false;
    }
}

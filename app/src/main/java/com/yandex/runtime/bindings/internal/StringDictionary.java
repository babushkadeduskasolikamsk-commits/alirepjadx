package com.yandex.runtime.bindings.internal;

import android.os.Build;
import com.yandex.runtime.NativeObject;
import java.util.AbstractMap;
import java.util.Map;
import java.util.Set;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
class StringDictionary<E> extends AbstractMap<String, E> {
    private ConcurrentHashMap<String, E> map = new ConcurrentHashMap<>();
    private NativeObject nativeObject;

    public StringDictionary(NativeObject nativeObject) {
        this.nativeObject = nativeObject;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.map.containsKey(obj) || containsKeyNative(obj);
    }

    public native boolean containsKeyNative(Object obj);

    @Override // java.util.AbstractMap, java.util.Map
    public native Set<Map.Entry<String, E>> entrySet();

    @Override // java.util.AbstractMap, java.util.Map
    public E get(Object obj) {
        E e11 = this.map.get(obj);
        if (e11 != null || (e11 = getNative(obj)) == null) {
            return e11;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            E ePutIfAbsent = this.map.putIfAbsent((String) obj, e11);
            return ePutIfAbsent != null ? ePutIfAbsent : e11;
        }
        synchronized (this.map) {
            E e12 = this.map.get((String) obj);
            if (e12 != null) {
                e11 = e12;
            } else {
                this.map.put((String) obj, e11);
            }
        }
        return e11;
    }

    public native E getNative(Object obj);

    @Override // java.util.AbstractMap, java.util.Map
    public native int size();
}

package com.yandex.runtime.bindings.internal;

import android.os.Build;
import com.yandex.runtime.NativeObject;
import com.yandex.runtime.TypeDictionary;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p315j$.util.Map;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public final class TypeDictionaryImpl<T> implements TypeDictionary<T> {
    private Map<String, T> map;
    private NativeObject nativeObject;

    private TypeDictionaryImpl(NativeObject nativeObject) {
        this.map = new ConcurrentHashMap();
        this.nativeObject = nativeObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <U extends T> U getItemByKey(String str) {
        T t11 = this.map.get(str);
        if (t11 != null || this.nativeObject == null || (t11 = (U) getItemNative(str)) == null) {
            return t11;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            U u11 = (U) Map.EL.putIfAbsent(this.map, str, t11);
            return u11 != null ? u11 : t11;
        }
        synchronized (this.map) {
            Object obj = this.map.get(str);
            if (obj != null) {
                t11 = (U) obj;
            } else {
                this.map.put(str, t11);
            }
        }
        return t11;
    }

    private native Object getItemNative(String str);

    private native List<String> getKeys();

    private <U> String keyForClass(Class<U> cls) {
        try {
            return (String) cls.getMethod("getNativeName", null).invoke(null, null);
        } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException e11) {
            throw new IllegalArgumentException(String.format("Objects of class %s cannot be stored in com.yandex.runtime.bindings.internal.TypeDictionaryImpl", cls.getName()), e11);
        }
    }

    @Override // com.yandex.runtime.TypeDictionary
    public java.util.Map<String, T> getAllItems() {
        if (this.nativeObject != null) {
            Iterator<String> it = getKeys().iterator();
            while (it.hasNext()) {
                getItemByKey(it.next());
            }
        }
        return this.map;
    }

    @Override // com.yandex.runtime.TypeDictionary
    public <U extends T> U getItem(Class<U> cls) {
        String strKeyForClass = keyForClass(cls);
        if (strKeyForClass == null) {
            return null;
        }
        return (U) getItemByKey(strKeyForClass);
    }

    public TypeDictionaryImpl(java.util.Map<String, T> map) {
        new ConcurrentHashMap();
        this.map = map;
    }
}

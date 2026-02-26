package p315j$.util;

import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import p315j$.util.Map;
import p315j$.util.concurrent.ConcurrentMap;

/* renamed from: j$.util.g */
/* loaded from: classes2.dex */
public final class C17087g implements Map, Serializable, Map {
    private static final long serialVersionUID = 1978198479659022715L;

    /* renamed from: a */
    public final Map f49870a;

    /* renamed from: b */
    public final C17087g f49871b = this;

    /* renamed from: c */
    public transient Set f49872c;

    /* renamed from: d */
    public transient Set f49873d;

    /* renamed from: e */
    public transient Collection f49874e;

    public C17087g(Map map) {
        this.f49870a = (Map) Objects.requireNonNull(map);
    }

    @Override // java.util.Map
    public final int size() {
        int size;
        synchronized (this.f49871b) {
            size = this.f49870a.size();
        }
        return size;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        boolean zIsEmpty;
        synchronized (this.f49871b) {
            zIsEmpty = this.f49870a.isEmpty();
        }
        return zIsEmpty;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        boolean zContainsKey;
        synchronized (this.f49871b) {
            zContainsKey = this.f49870a.containsKey(obj);
        }
        return zContainsKey;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        boolean zContainsValue;
        synchronized (this.f49871b) {
            zContainsValue = this.f49870a.containsValue(obj);
        }
        return zContainsValue;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        synchronized (this.f49871b) {
            obj2 = this.f49870a.get(obj);
        }
        return obj2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        Object objPut;
        synchronized (this.f49871b) {
            objPut = this.f49870a.put(obj, obj2);
        }
        return objPut;
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        Object objRemove;
        synchronized (this.f49871b) {
            objRemove = this.f49870a.remove(obj);
        }
        return objRemove;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        synchronized (this.f49871b) {
            this.f49870a.putAll(map);
        }
    }

    @Override // java.util.Map
    public final void clear() {
        synchronized (this.f49871b) {
            this.f49870a.clear();
        }
    }

    /* renamed from: a */
    public static Set m56329a(Set set, C17087g c17087g) {
        Constructor constructor = DesugarCollections.f49716e;
        if (constructor == null) {
            return Collections.synchronizedSet(set);
        }
        try {
            try {
                return (Set) constructor.newInstance(set, c17087g);
            } catch (IllegalAccessException e11) {
                e = e11;
                throw new Error("Unable to instantiate a synchronized list.", e);
            } catch (InvocationTargetException e12) {
                e = e12;
                throw new Error("Unable to instantiate a synchronized list.", e);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e13) {
            e = e13;
            throw new Error("Unable to instantiate a synchronized list.", e);
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        Set set;
        synchronized (this.f49871b) {
            try {
                if (this.f49872c == null) {
                    this.f49872c = m56329a(this.f49870a.keySet(), this.f49871b);
                }
                set = this.f49872c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return set;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        Set set;
        synchronized (this.f49871b) {
            try {
                if (this.f49873d == null) {
                    this.f49873d = m56329a(this.f49870a.entrySet(), this.f49871b);
                }
                set = this.f49873d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return set;
    }

    @Override // java.util.Map
    public final Collection values() {
        Collection collection;
        Collection collectionSynchronizedCollection;
        synchronized (this.f49871b) {
            try {
                if (this.f49874e == null) {
                    Collection collectionValues = this.f49870a.values();
                    C17087g c17087g = this.f49871b;
                    Constructor constructor = DesugarCollections.f49715d;
                    if (constructor == null) {
                        collectionSynchronizedCollection = Collections.synchronizedCollection(collectionValues);
                    } else {
                        try {
                            collectionSynchronizedCollection = (Collection) constructor.newInstance(collectionValues, c17087g);
                        } catch (IllegalAccessException e11) {
                            e = e11;
                            throw new Error("Unable to instantiate a synchronized list.", e);
                        } catch (InstantiationException e12) {
                            e = e12;
                            throw new Error("Unable to instantiate a synchronized list.", e);
                        } catch (InvocationTargetException e13) {
                            e = e13;
                            throw new Error("Unable to instantiate a synchronized list.", e);
                        }
                    }
                    this.f49874e = collectionSynchronizedCollection;
                }
                collection = this.f49874e;
            } finally {
            }
        }
        return collection;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        synchronized (this.f49871b) {
            zEquals = this.f49870a.equals(obj);
        }
        return zEquals;
    }

    @Override // java.util.Map
    public final int hashCode() {
        int iHashCode;
        synchronized (this.f49871b) {
            iHashCode = this.f49870a.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        String string;
        synchronized (this.f49871b) {
            string = this.f49870a.toString();
        }
        return string;
    }

    @Override // java.util.Map, p315j$.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object orDefault;
        synchronized (this.f49871b) {
            orDefault = Map.EL.getOrDefault(this.f49870a, obj, obj2);
        }
        return orDefault;
    }

    @Override // java.util.Map, p315j$.util.Map
    public final void forEach(BiConsumer biConsumer) {
        synchronized (this.f49871b) {
            java.util.Map map = this.f49870a;
            if (map instanceof Map) {
                ((Map) map).forEach(biConsumer);
            } else if (map instanceof ConcurrentMap) {
                ConcurrentMap.CC.$default$forEach((java.util.concurrent.ConcurrentMap) map, biConsumer);
            } else {
                Map.CC.$default$forEach(map, biConsumer);
            }
        }
    }

    @Override // java.util.Map, p315j$.util.Map
    public final void replaceAll(BiFunction biFunction) {
        synchronized (this.f49871b) {
            java.util.Map map = this.f49870a;
            if (map instanceof Map) {
                ((Map) map).replaceAll(biFunction);
            } else if (map instanceof java.util.concurrent.ConcurrentMap) {
                ConcurrentMap.CC.$default$replaceAll((java.util.concurrent.ConcurrentMap) map, biFunction);
            } else {
                Map.CC.$default$replaceAll(map, biFunction);
            }
        }
    }

    @Override // java.util.Map, p315j$.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        Object objPutIfAbsent;
        synchronized (this.f49871b) {
            objPutIfAbsent = Map.EL.putIfAbsent(this.f49870a, obj, obj2);
        }
        return objPutIfAbsent;
    }

    @Override // java.util.Map, p315j$.util.Map
    public final boolean remove(Object obj, Object obj2) {
        boolean zRemove;
        synchronized (this.f49871b) {
            zRemove = Map.EL.remove(this.f49870a, obj, obj2);
        }
        return zRemove;
    }

    @Override // java.util.Map, p315j$.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        boolean zReplace;
        synchronized (this.f49871b) {
            java.util.Map map = this.f49870a;
            zReplace = map instanceof Map ? ((Map) map).replace(obj, obj2, obj3) : Map.CC.$default$replace(map, obj, obj2, obj3);
        }
        return zReplace;
    }

    @Override // java.util.Map, p315j$.util.Map
    public final Object replace(Object obj, Object obj2) {
        Object objReplace;
        synchronized (this.f49871b) {
            java.util.Map map = this.f49870a;
            objReplace = map instanceof Map ? ((Map) map).replace(obj, obj2) : Map.CC.$default$replace(map, obj, obj2);
        }
        return objReplace;
    }

    @Override // java.util.Map, p315j$.util.Map
    public final Object computeIfAbsent(Object obj, Function function) {
        Object objComputeIfAbsent;
        synchronized (this.f49871b) {
            objComputeIfAbsent = Map.EL.computeIfAbsent(this.f49870a, obj, function);
        }
        return objComputeIfAbsent;
    }

    @Override // java.util.Map, p315j$.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        Object objComputeIfPresent;
        synchronized (this.f49871b) {
            java.util.Map map = this.f49870a;
            objComputeIfPresent = map instanceof Map ? ((Map) map).computeIfPresent(obj, biFunction) : map instanceof java.util.concurrent.ConcurrentMap ? ConcurrentMap.CC.$default$computeIfPresent((java.util.concurrent.ConcurrentMap) map, obj, biFunction) : Map.CC.$default$computeIfPresent(map, obj, biFunction);
        }
        return objComputeIfPresent;
    }

    @Override // java.util.Map, p315j$.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        Object objCompute;
        synchronized (this.f49871b) {
            java.util.Map map = this.f49870a;
            objCompute = map instanceof Map ? ((Map) map).compute(obj, biFunction) : map instanceof java.util.concurrent.ConcurrentMap ? ConcurrentMap.CC.$default$compute((java.util.concurrent.ConcurrentMap) map, obj, biFunction) : Map.CC.$default$compute(map, obj, biFunction);
        }
        return objCompute;
    }

    @Override // java.util.Map, p315j$.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        Object objMerge;
        synchronized (this.f49871b) {
            java.util.Map map = this.f49870a;
            objMerge = map instanceof Map ? ((Map) map).merge(obj, obj2, biFunction) : map instanceof java.util.concurrent.ConcurrentMap ? ConcurrentMap.CC.$default$merge((java.util.concurrent.ConcurrentMap) map, obj, obj2, biFunction) : Map.CC.$default$merge(map, obj, obj2, biFunction);
        }
        return objMerge;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        synchronized (this.f49871b) {
            objectOutputStream.defaultWriteObject();
        }
    }
}

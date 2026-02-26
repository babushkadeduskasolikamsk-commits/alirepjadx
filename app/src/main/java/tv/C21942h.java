package tv;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: tv.h */
/* loaded from: classes.dex */
public class C21942h {
    private final Map<Object, a> cache = new LinkedHashMap(100, 0.75f, true);
    private long currentSize;
    private final long initialMaxSize;
    private long maxSize;

    /* renamed from: tv.h$a */
    public static final class a {

        /* renamed from: a */
        public final Object f65323a;

        /* renamed from: b */
        public final int f65324b;

        public a(Object obj, int i11) {
            this.f65323a = obj;
            this.f65324b = i11;
        }
    }

    public C21942h(long j11) {
        this.initialMaxSize = j11;
        this.maxSize = j11;
    }

    public void clearMemory() {
        trimToSize(0L);
    }

    public synchronized boolean contains(@NonNull Object obj) {
        return this.cache.containsKey(obj);
    }

    /* renamed from: e */
    public final void m70046e() {
        trimToSize(this.maxSize);
    }

    @Nullable
    public synchronized Object get(@NonNull Object obj) {
        a aVar;
        aVar = this.cache.get(obj);
        return aVar != null ? aVar.f65323a : null;
    }

    public synchronized int getCount() {
        return this.cache.size();
    }

    public synchronized long getCurrentSize() {
        return this.currentSize;
    }

    public synchronized long getMaxSize() {
        return this.maxSize;
    }

    public int getSize(@Nullable Object obj) {
        return 1;
    }

    @Nullable
    public synchronized Object put(@NonNull Object obj, @Nullable Object obj2) {
        int size = getSize(obj2);
        long j11 = size;
        if (j11 >= this.maxSize) {
            onItemEvicted(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.currentSize += j11;
        }
        a aVarPut = this.cache.put(obj, obj2 == null ? null : new a(obj2, size));
        if (aVarPut != null) {
            this.currentSize -= aVarPut.f65324b;
            if (!aVarPut.f65323a.equals(obj2)) {
                onItemEvicted(obj, aVarPut.f65323a);
            }
        }
        m70046e();
        return aVarPut != null ? aVarPut.f65323a : null;
    }

    @Nullable
    public synchronized Object remove(@NonNull Object obj) {
        a aVarRemove = this.cache.remove(obj);
        if (aVarRemove == null) {
            return null;
        }
        this.currentSize -= aVarRemove.f65324b;
        return aVarRemove.f65323a;
    }

    public synchronized void setSizeMultiplier(float f11) {
        if (f11 < 0.0f) {
            throw new IllegalArgumentException("Multiplier must be >= 0");
        }
        this.maxSize = Math.round(this.initialMaxSize * f11);
        m70046e();
    }

    public synchronized void trimToSize(long j11) {
        while (this.currentSize > j11) {
            Iterator<Map.Entry<Object, a>> it = this.cache.entrySet().iterator();
            Map.Entry<Object, a> next = it.next();
            a value = next.getValue();
            this.currentSize -= value.f65324b;
            Object key = next.getKey();
            it.remove();
            onItemEvicted(key, value.f65323a);
        }
    }

    public void onItemEvicted(Object obj, Object obj2) {
    }
}

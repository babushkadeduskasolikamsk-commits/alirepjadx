package androidx.collection;

import androidx.annotation.IntRange;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p237g2.AbstractC14691d;
import p237g2.C14689b;
import p237g2.C14690c;

/* renamed from: androidx.collection.o */
/* loaded from: classes.dex */
public class C1401o {
    private int createCount;
    private int evictionCount;
    private int hitCount;

    @NotNull
    private final C14689b lock;

    @NotNull
    private final C14690c map;
    private int maxSize;
    private int missCount;
    private int putCount;
    private int size;

    public C1401o(int i11) {
        this.maxSize = i11;
        if (!(i11 > 0)) {
            AbstractC14691d.m51787a("maxSize <= 0");
        }
        this.map = new C14690c(0, 0.75f);
        this.lock = new C14689b();
    }

    /* renamed from: a */
    public final int m5572a(Object obj, Object obj2) {
        int iSizeOf = sizeOf(obj, obj2);
        if (!(iSizeOf >= 0)) {
            AbstractC14691d.m51788b("Negative size: " + obj + '=' + obj2);
        }
        return iSizeOf;
    }

    @Nullable
    public Object create(@NotNull Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    public final int createCount() {
        int i11;
        synchronized (this.lock) {
            i11 = this.createCount;
        }
        return i11;
    }

    public void entryRemoved(boolean z11, Object key, Object oldValue, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(oldValue, "oldValue");
    }

    public final void evictAll() {
        trimToSize(-1);
    }

    public final int evictionCount() {
        int i11;
        synchronized (this.lock) {
            i11 = this.evictionCount;
        }
        return i11;
    }

    @Nullable
    public final Object get(@NotNull Object key) {
        Object objM51785d;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.lock) {
            Object objM51782a = this.map.m51782a(key);
            if (objM51782a != null) {
                this.hitCount++;
                return objM51782a;
            }
            this.missCount++;
            Object objCreate = create(key);
            if (objCreate == null) {
                return null;
            }
            synchronized (this.lock) {
                try {
                    this.createCount++;
                    objM51785d = this.map.m51785d(key, objCreate);
                    if (objM51785d != null) {
                        this.map.m51785d(key, objM51785d);
                    } else {
                        this.size += m5572a(key, objCreate);
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (objM51785d != null) {
                entryRemoved(false, key, objCreate, objM51785d);
                return objM51785d;
            }
            trimToSize(this.maxSize);
            return objCreate;
        }
    }

    public final int hitCount() {
        int i11;
        synchronized (this.lock) {
            i11 = this.hitCount;
        }
        return i11;
    }

    public final int maxSize() {
        int i11;
        synchronized (this.lock) {
            i11 = this.maxSize;
        }
        return i11;
    }

    public final int missCount() {
        int i11;
        synchronized (this.lock) {
            i11 = this.missCount;
        }
        return i11;
    }

    @Nullable
    public final Object put(@NotNull Object key, @NotNull Object value) {
        Object objM51785d;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (this.lock) {
            try {
                this.putCount++;
                this.size += m5572a(key, value);
                objM51785d = this.map.m51785d(key, value);
                if (objM51785d != null) {
                    this.size -= m5572a(key, objM51785d);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (objM51785d != null) {
            entryRemoved(false, key, objM51785d, value);
        }
        trimToSize(this.maxSize);
        return objM51785d;
    }

    public final int putCount() {
        int i11;
        synchronized (this.lock) {
            i11 = this.putCount;
        }
        return i11;
    }

    @Nullable
    public final Object remove(@NotNull Object key) {
        Object objM51786e;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.lock) {
            try {
                objM51786e = this.map.m51786e(key);
                if (objM51786e != null) {
                    this.size -= m5572a(key, objM51786e);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (objM51786e != null) {
            entryRemoved(false, key, objM51786e, null);
        }
        return objM51786e;
    }

    public void resize(@IntRange int i11) {
        if (!(i11 > 0)) {
            AbstractC14691d.m51787a("maxSize <= 0");
        }
        synchronized (this.lock) {
            this.maxSize = i11;
            Unit unit = Unit.INSTANCE;
        }
        trimToSize(i11);
    }

    public final int size() {
        int i11;
        synchronized (this.lock) {
            i11 = this.size;
        }
        return i11;
    }

    public int sizeOf(@NotNull Object key, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return 1;
    }

    @NotNull
    public final Map<Object, Object> snapshot() {
        LinkedHashMap linkedHashMap;
        synchronized (this.lock) {
            linkedHashMap = new LinkedHashMap(this.map.m51783b().size());
            for (Map.Entry entry : this.map.m51783b()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @NotNull
    public String toString() {
        String str;
        synchronized (this.lock) {
            try {
                int i11 = this.hitCount;
                int i12 = this.missCount + i11;
                str = "LruCache[maxSize=" + this.maxSize + ",hits=" + this.hitCount + ",misses=" + this.missCount + ",hitRate=" + (i12 != 0 ? (i11 * 100) / i12 : 0) + "%]";
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0060, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void trimToSize(int r7) {
        /*
            r6 = this;
        L0:
            g2.b r0 = r6.lock
            monitor-enter(r0)
            int r1 = r6.size     // Catch: java.lang.Throwable -> L15
            r2 = 1
            if (r1 < 0) goto L19
            g2.c r1 = r6.map     // Catch: java.lang.Throwable -> L15
            boolean r1 = r1.m51784c()     // Catch: java.lang.Throwable -> L15
            if (r1 == 0) goto L17
            int r1 = r6.size     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L19
            goto L17
        L15:
            r7 = move-exception
            goto L61
        L17:
            r1 = 1
            goto L1a
        L19:
            r1 = 0
        L1a:
            if (r1 != 0) goto L21
            java.lang.String r1 = "LruCache.sizeOf() is reporting inconsistent results!"
            p237g2.AbstractC14691d.m51788b(r1)     // Catch: java.lang.Throwable -> L15
        L21:
            int r1 = r6.size     // Catch: java.lang.Throwable -> L15
            if (r1 <= r7) goto L5f
            g2.c r1 = r6.map     // Catch: java.lang.Throwable -> L15
            boolean r1 = r1.m51784c()     // Catch: java.lang.Throwable -> L15
            if (r1 == 0) goto L2e
            goto L5f
        L2e:
            g2.c r1 = r6.map     // Catch: java.lang.Throwable -> L15
            java.util.Set r1 = r1.m51783b()     // Catch: java.lang.Throwable -> L15
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r1)     // Catch: java.lang.Throwable -> L15
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L3e
            monitor-exit(r0)
            return
        L3e:
            java.lang.Object r3 = r1.getKey()     // Catch: java.lang.Throwable -> L15
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L15
            g2.c r4 = r6.map     // Catch: java.lang.Throwable -> L15
            r4.m51786e(r3)     // Catch: java.lang.Throwable -> L15
            int r4 = r6.size     // Catch: java.lang.Throwable -> L15
            int r5 = r6.m5572a(r3, r1)     // Catch: java.lang.Throwable -> L15
            int r4 = r4 - r5
            r6.size = r4     // Catch: java.lang.Throwable -> L15
            int r4 = r6.evictionCount     // Catch: java.lang.Throwable -> L15
            int r4 = r4 + r2
            r6.evictionCount = r4     // Catch: java.lang.Throwable -> L15
            monitor-exit(r0)
            r0 = 0
            r6.entryRemoved(r2, r3, r1, r0)
            goto L0
        L5f:
            monitor-exit(r0)
            return
        L61:
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.C1401o.trimToSize(int):void");
    }
}

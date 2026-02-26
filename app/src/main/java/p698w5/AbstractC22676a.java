package p698w5;

import anet.channel.util.ALog;
import anetwork.channel.cache.Cache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: w5.a */
/* loaded from: classes3.dex */
public abstract class AbstractC22676a {

    /* renamed from: a */
    public static List f67410a = new ArrayList();

    /* renamed from: b */
    public static final ReentrantReadWriteLock f67411b;

    /* renamed from: c */
    public static final ReentrantReadWriteLock.ReadLock f67412c;

    /* renamed from: d */
    public static final ReentrantReadWriteLock.WriteLock f67413d;

    /* renamed from: w5.a$a */
    public static class a implements Comparable {

        /* renamed from: a */
        public final Cache f67414a;

        /* renamed from: b */
        public final InterfaceC22677b f67415b;

        /* renamed from: c */
        public final int f67416c;

        public a(Cache cache, InterfaceC22677b interfaceC22677b, int i11) {
            this.f67414a = cache;
            this.f67415b = interfaceC22677b;
            this.f67416c = i11;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return this.f67416c - aVar.f67416c;
        }
    }

    static {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        f67411b = reentrantReadWriteLock;
        f67412c = reentrantReadWriteLock.readLock();
        f67413d = reentrantReadWriteLock.writeLock();
    }

    /* renamed from: a */
    public static void m72233a(Cache cache, InterfaceC22677b interfaceC22677b, int i11) {
        try {
            if (cache == null) {
                throw new IllegalArgumentException("cache is null");
            }
            if (interfaceC22677b == null) {
                throw new IllegalArgumentException("prediction is null");
            }
            ReentrantReadWriteLock.WriteLock writeLock = f67413d;
            writeLock.lock();
            f67410a.add(new a(cache, interfaceC22677b, i11));
            Collections.sort(f67410a);
            writeLock.unlock();
        } catch (Throwable th2) {
            f67413d.unlock();
            throw th2;
        }
    }

    /* renamed from: b */
    public static void m72234b() {
        ALog.m14365k("anet.CacheManager", "clearAllCache", null, new Object[0]);
        Iterator it = f67410a.iterator();
        while (it.hasNext()) {
            try {
                ((a) it.next()).f67414a.clear();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: c */
    public static Cache m72235c(String str, Map map) {
        try {
            f67412c.lock();
            for (a aVar : f67410a) {
                if (aVar.f67415b.mo14093a(str, map)) {
                    return aVar.f67414a;
                }
            }
            f67412c.unlock();
            return null;
        } finally {
            f67412c.unlock();
        }
    }
}

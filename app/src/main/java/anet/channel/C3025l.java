package anet.channel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p178e5.AbstractC14154d;

/* renamed from: anet.channel.l */
/* loaded from: classes.dex */
public class C3025l {

    /* renamed from: a */
    public final Map f10998a = new HashMap();

    /* renamed from: b */
    public final ReentrantReadWriteLock f10999b;

    /* renamed from: c */
    public final ReentrantReadWriteLock.ReadLock f11000c;

    /* renamed from: d */
    public final ReentrantReadWriteLock.WriteLock f11001d;

    public C3025l() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f10999b = reentrantReadWriteLock;
        this.f11000c = reentrantReadWriteLock.readLock();
        this.f11001d = reentrantReadWriteLock.writeLock();
    }

    /* renamed from: a */
    public void m14219a(C3026m c3026m, AbstractC3021h abstractC3021h) {
        if (c3026m == null || c3026m.m14243s() == null || abstractC3021h == null) {
            return;
        }
        this.f11001d.lock();
        try {
            List arrayList = (List) this.f10998a.get(c3026m);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f10998a.put(c3026m, arrayList);
            }
            if (arrayList.indexOf(abstractC3021h) == -1) {
                arrayList.add(abstractC3021h);
                Collections.sort(arrayList);
            }
            this.f11001d.unlock();
        } catch (Throwable th2) {
            this.f11001d.unlock();
            throw th2;
        }
    }

    /* renamed from: b */
    public boolean m14220b(C3026m c3026m, AbstractC3021h abstractC3021h) {
        this.f11000c.lock();
        try {
            List list = (List) this.f10998a.get(c3026m);
            boolean z11 = false;
            if (list != null) {
                if (list.indexOf(abstractC3021h) != -1) {
                    z11 = true;
                }
            }
            return z11;
        } finally {
            this.f11000c.unlock();
        }
    }

    /* renamed from: c */
    public List m14221c() {
        List arrayList = Collections.EMPTY_LIST;
        this.f11000c.lock();
        try {
            if (!this.f10998a.isEmpty()) {
                arrayList = new ArrayList(this.f10998a.keySet());
            }
            return arrayList;
        } finally {
            this.f11000c.unlock();
        }
    }

    /* renamed from: d */
    public AbstractC3021h m14222d(C3026m c3026m, int i11) {
        this.f11000c.lock();
        try {
            List<AbstractC3021h> list = (List) this.f10998a.get(c3026m);
            AbstractC3021h abstractC3021h = null;
            if (list != null && !list.isEmpty()) {
                for (AbstractC3021h abstractC3021h2 : list) {
                    if (abstractC3021h2 != null && abstractC3021h2.isAvailable() && (i11 == AbstractC14154d.f41845c || abstractC3021h2.mConnType.m14201e() == i11)) {
                        abstractC3021h = abstractC3021h2;
                        break;
                    }
                }
            }
            return abstractC3021h;
        } finally {
            this.f11000c.unlock();
        }
    }

    /* renamed from: e */
    public List m14223e(C3026m c3026m) {
        this.f11000c.lock();
        try {
            List list = (List) this.f10998a.get(c3026m);
            return list != null ? new ArrayList(list) : Collections.EMPTY_LIST;
        } finally {
            this.f11000c.unlock();
        }
    }

    /* renamed from: f */
    public void m14224f(C3026m c3026m, AbstractC3021h abstractC3021h) {
        this.f11001d.lock();
        try {
            List list = (List) this.f10998a.get(c3026m);
            if (list != null) {
                list.remove(abstractC3021h);
                if (list.size() == 0) {
                    this.f10998a.remove(c3026m);
                }
            }
        } finally {
            this.f11001d.unlock();
        }
    }
}

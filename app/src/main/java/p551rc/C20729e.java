package p551rc;

import java.util.LinkedHashMap;

/* renamed from: rc.e */
/* loaded from: classes4.dex */
public class C20729e {

    /* renamed from: a */
    public final LinkedHashMap f61300a;

    /* renamed from: b */
    public int f61301b;

    /* renamed from: c */
    public int f61302c;

    /* renamed from: d */
    public int f61303d;

    /* renamed from: e */
    public int f61304e;

    /* renamed from: f */
    public int f61305f;

    /* renamed from: g */
    public int f61306g;

    /* renamed from: h */
    public int f61307h;

    public C20729e(int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f61302c = i11;
        this.f61300a = new LinkedHashMap(0, 0.75f, true);
    }

    /* renamed from: a */
    public Object m66361a(Object obj) {
        return null;
    }

    /* renamed from: c */
    public final void m66363c() {
        m66368h(-1);
    }

    /* renamed from: d */
    public final Object m66364d(Object obj) {
        Object objPut;
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                Object obj2 = this.f61300a.get(obj);
                if (obj2 != null) {
                    this.f61306g++;
                    return obj2;
                }
                this.f61307h++;
                Object objM66361a = m66361a(obj);
                if (objM66361a == null) {
                    return null;
                }
                synchronized (this) {
                    try {
                        this.f61304e++;
                        objPut = this.f61300a.put(obj, objM66361a);
                        if (objPut != null) {
                            this.f61300a.put(obj, objPut);
                        } else {
                            this.f61301b += m66366f(obj, objM66361a);
                        }
                    } finally {
                    }
                }
                if (objPut != null) {
                    m66362b(false, obj, objM66361a, objPut);
                    return objPut;
                }
                m66368h(this.f61302c);
                return objM66361a;
            } finally {
            }
        }
    }

    /* renamed from: e */
    public final Object m66365e(Object obj, Object obj2) {
        Object objPut;
        if (obj == null || obj2 == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.f61303d++;
                this.f61301b += m66366f(obj, obj2);
                objPut = this.f61300a.put(obj, obj2);
                if (objPut != null) {
                    this.f61301b -= m66366f(obj, objPut);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (objPut != null) {
            m66362b(false, obj, objPut, obj2);
        }
        m66368h(this.f61302c);
        return objPut;
    }

    /* renamed from: f */
    public final int m66366f(Object obj, Object obj2) {
        int iM66367g = m66367g(obj, obj2);
        if (iM66367g >= 0) {
            return iM66367g;
        }
        throw new IllegalStateException("Negative size: " + obj + "=" + obj2);
    }

    /* renamed from: g */
    public int m66367g(Object obj, Object obj2) {
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0077, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m66368h(int r5) {
        /*
            r4 = this;
        L0:
            monitor-enter(r4)
            int r0 = r4.f61301b     // Catch: java.lang.Throwable -> L12
            if (r0 < 0) goto L59
            java.util.LinkedHashMap r0 = r4.f61300a     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            int r0 = r4.f61301b     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L59
            goto L14
        L12:
            r5 = move-exception
            goto L78
        L14:
            int r0 = r4.f61301b     // Catch: java.lang.Throwable -> L12
            if (r0 <= r5) goto L57
            java.util.LinkedHashMap r0 = r4.f61300a     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L21
            goto L57
        L21:
            java.util.LinkedHashMap r0 = r4.f61300a     // Catch: java.lang.Throwable -> L12
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L12
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L12
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L35
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L12
            return
        L35:
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L12
            java.util.LinkedHashMap r2 = r4.f61300a     // Catch: java.lang.Throwable -> L12
            r2.remove(r1)     // Catch: java.lang.Throwable -> L12
            int r2 = r4.f61301b     // Catch: java.lang.Throwable -> L12
            int r3 = r4.m66366f(r1, r0)     // Catch: java.lang.Throwable -> L12
            int r2 = r2 - r3
            r4.f61301b = r2     // Catch: java.lang.Throwable -> L12
            int r2 = r4.f61305f     // Catch: java.lang.Throwable -> L12
            r3 = 1
            int r2 = r2 + r3
            r4.f61305f = r2     // Catch: java.lang.Throwable -> L12
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L12
            r2 = 0
            r4.m66362b(r3, r1, r0, r2)
            goto L0
        L57:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L12
            return
        L59:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L12
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12
            r0.<init>()     // Catch: java.lang.Throwable -> L12
            java.lang.Class r1 = r4.getClass()     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L12
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L12
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L12
            throw r5     // Catch: java.lang.Throwable -> L12
        L78:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L12
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p551rc.C20729e.m66368h(int):void");
    }

    public final synchronized String toString() {
        int i11;
        int i12;
        try {
            i11 = this.f61306g;
            i12 = this.f61307h + i11;
        } catch (Throwable th2) {
            throw th2;
        }
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f61302c), Integer.valueOf(this.f61306g), Integer.valueOf(this.f61307h), Integer.valueOf(i12 != 0 ? (i11 * 100) / i12 : 0));
    }

    /* renamed from: b */
    public void m66362b(boolean z11, Object obj, Object obj2, Object obj3) {
    }
}

package p142d0;

import java.util.ArrayList;
import java.util.List;
import p235g0.AbstractC14671l;

/* renamed from: d0.d */
/* loaded from: classes.dex */
public class C13871d {

    /* renamed from: e */
    public static int f41220e = 1;

    /* renamed from: f */
    public static int f41221f = 0;

    /* renamed from: g */
    public static int f41222g = -1;

    /* renamed from: h */
    public static volatile C13871d f41223h;

    /* renamed from: a */
    public List f41224a = new ArrayList();

    /* renamed from: b */
    public List f41225b = new ArrayList();

    /* renamed from: c */
    public List f41226c = new ArrayList();

    /* renamed from: d */
    public InterfaceC13872e f41227d;

    /* renamed from: c */
    public static C13871d m49175c() {
        if (f41223h == null) {
            synchronized (C13871d.class) {
                try {
                    if (f41223h == null) {
                        f41223h = new C13871d();
                    }
                } finally {
                }
            }
        }
        return f41223h;
    }

    /* renamed from: a */
    public synchronized void m49176a(InterfaceC13869b interfaceC13869b) {
        m49177b(interfaceC13869b, f41221f);
    }

    /* renamed from: b */
    public synchronized void m49177b(InterfaceC13869b interfaceC13869b, int i11) {
        if (interfaceC13869b != null) {
            try {
                if (i11 == f41220e) {
                    this.f41224a.add(interfaceC13869b);
                } else if (i11 == f41221f) {
                    this.f41225b.add(interfaceC13869b);
                } else if (i11 == f41222g) {
                    this.f41226c.add(interfaceC13869b);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: d */
    public C13870c m49178d(int i11) {
        return m49179e(i11, null, null, new Object[0]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0033, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0034, code lost:
    
        r1 = r3.f41225b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0036, code lost:
    
        if (r1 == null) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003c, code lost:
    
        if (r6 >= r1.size()) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0044, code lost:
    
        if (r3.f41225b.get(r6) == null) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0046, code lost:
    
        r1 = ((p142d0.InterfaceC13869b) r3.f41225b.get(r6)).onEvent(r4, r0, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0052, code lost:
    
        if (r1 == null) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0056, code lost:
    
        if (r1.f41218a == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0059, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005a, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005d, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005e, code lost:
    
        r1 = r3.f41226c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0060, code lost:
    
        if (r1 == null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0066, code lost:
    
        if (r6 >= r1.size()) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x006e, code lost:
    
        if (r3.f41226c.get(r6) == null) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0070, code lost:
    
        r1 = ((p142d0.InterfaceC13869b) r3.f41226c.get(r6)).onEvent(r4, r0, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007c, code lost:
    
        if (r1 == null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0080, code lost:
    
        if (r1.f41218a == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0083, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0084, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x008d, code lost:
    
        return new p142d0.C13870c(false);
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized p142d0.C13870c m49179e(int r4, p317j0.InterfaceC17370c r5, java.lang.String r6, java.lang.Object... r7) {
        /*
            r3 = this;
            monitor-enter(r3)
            d0.a r0 = new d0.a     // Catch: java.lang.Throwable -> L2e
            r0.<init>(r5, r6)     // Catch: java.lang.Throwable -> L2e
            r5 = 0
            r6 = 0
        L8:
            java.util.List r1 = r3.f41224a     // Catch: java.lang.Throwable -> L2e
            if (r1 == 0) goto L33
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L2e
            if (r6 >= r1) goto L33
            java.util.List r1 = r3.f41224a     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r1 = r1.get(r6)     // Catch: java.lang.Throwable -> L2e
            if (r1 == 0) goto L30
            java.util.List r1 = r3.f41224a     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r1 = r1.get(r6)     // Catch: java.lang.Throwable -> L2e
            d0.b r1 = (p142d0.InterfaceC13869b) r1     // Catch: java.lang.Throwable -> L2e
            d0.c r1 = r1.onEvent(r4, r0, r7)     // Catch: java.lang.Throwable -> L2e
            if (r1 == 0) goto L30
            boolean r2 = r1.f41218a     // Catch: java.lang.Throwable -> L2e
            if (r2 == 0) goto L30
            monitor-exit(r3)
            return r1
        L2e:
            r4 = move-exception
            goto L8e
        L30:
            int r6 = r6 + 1
            goto L8
        L33:
            r6 = 0
        L34:
            java.util.List r1 = r3.f41225b     // Catch: java.lang.Throwable -> L2e
            if (r1 == 0) goto L5d
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L2e
            if (r6 >= r1) goto L5d
            java.util.List r1 = r3.f41225b     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r1 = r1.get(r6)     // Catch: java.lang.Throwable -> L2e
            if (r1 == 0) goto L5a
            java.util.List r1 = r3.f41225b     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r1 = r1.get(r6)     // Catch: java.lang.Throwable -> L2e
            d0.b r1 = (p142d0.InterfaceC13869b) r1     // Catch: java.lang.Throwable -> L2e
            d0.c r1 = r1.onEvent(r4, r0, r7)     // Catch: java.lang.Throwable -> L2e
            if (r1 == 0) goto L5a
            boolean r2 = r1.f41218a     // Catch: java.lang.Throwable -> L2e
            if (r2 == 0) goto L5a
            monitor-exit(r3)
            return r1
        L5a:
            int r6 = r6 + 1
            goto L34
        L5d:
            r6 = 0
        L5e:
            java.util.List r1 = r3.f41226c     // Catch: java.lang.Throwable -> L2e
            if (r1 == 0) goto L87
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L2e
            if (r6 >= r1) goto L87
            java.util.List r1 = r3.f41226c     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r1 = r1.get(r6)     // Catch: java.lang.Throwable -> L2e
            if (r1 == 0) goto L84
            java.util.List r1 = r3.f41226c     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r1 = r1.get(r6)     // Catch: java.lang.Throwable -> L2e
            d0.b r1 = (p142d0.InterfaceC13869b) r1     // Catch: java.lang.Throwable -> L2e
            d0.c r1 = r1.onEvent(r4, r0, r7)     // Catch: java.lang.Throwable -> L2e
            if (r1 == 0) goto L84
            boolean r2 = r1.f41218a     // Catch: java.lang.Throwable -> L2e
            if (r2 == 0) goto L84
            monitor-exit(r3)
            return r1
        L84:
            int r6 = r6 + 1
            goto L5e
        L87:
            d0.c r4 = new d0.c     // Catch: java.lang.Throwable -> L2e
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L2e
            monitor-exit(r3)
            return r4
        L8e:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2e
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p142d0.C13871d.m49179e(int, j0.c, java.lang.String, java.lang.Object[]):d0.c");
    }

    /* renamed from: f */
    public C13870c m49180f(int i11, Object... objArr) {
        return m49179e(i11, null, null, objArr);
    }

    /* renamed from: g */
    public C13870c m49181g(int i11, Object... objArr) {
        C13868a c13868a = new C13868a(null, null);
        InterfaceC13872e interfaceC13872e = this.f41227d;
        if (interfaceC13872e != null) {
            return interfaceC13872e.onInstantEvent(i11, c13868a, objArr);
        }
        return null;
    }

    /* renamed from: h */
    public synchronized void m49182h(InterfaceC13869b interfaceC13869b) {
        if (interfaceC13869b != null) {
            try {
                int iIndexOf = this.f41225b.indexOf(interfaceC13869b);
                if (-1 != iIndexOf) {
                    this.f41225b.remove(iIndexOf);
                }
                int iIndexOf2 = this.f41224a.indexOf(interfaceC13869b);
                if (-1 != iIndexOf2) {
                    this.f41224a.remove(iIndexOf2);
                }
                int iIndexOf3 = this.f41226c.indexOf(interfaceC13869b);
                if (-1 != this.f41226c.indexOf(interfaceC13869b)) {
                    this.f41226c.remove(iIndexOf3);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: i */
    public synchronized void m49183i(InterfaceC13872e interfaceC13872e) {
        if (interfaceC13872e == null) {
            AbstractC14671l.m51722d("WVEventService", "event can not be null");
        } else if (this.f41227d != null) {
            AbstractC14671l.m51722d("WVEventService", "an instance has already been set, please wait it end");
        } else {
            this.f41227d = interfaceC13872e;
        }
    }
}

package p315j$.util.concurrent;

import java.util.concurrent.locks.LockSupport;
import p315j$.sun.misc.C16907a;

/* renamed from: j$.util.concurrent.q */
/* loaded from: classes2.dex */
public final class C17069q extends C17064l {

    /* renamed from: h */
    public static final C16907a f49825h;

    /* renamed from: i */
    public static final long f49826i;

    /* renamed from: e */
    public C17070r f49827e;

    /* renamed from: f */
    public volatile C17070r f49828f;

    /* renamed from: g */
    public volatile Thread f49829g;
    volatile int lockState;

    static {
        C16907a c16907a = C16907a.f49383b;
        f49825h = c16907a;
        f49826i = c16907a.m55977h(C17069q.class, "lockState");
    }

    /* renamed from: i */
    public static int m56314i(Object obj, Object obj2) {
        int iCompareTo;
        return (obj == null || obj2 == null || (iCompareTo = obj.getClass().getName().compareTo(obj2.getClass().getName())) == 0) ? System.identityHashCode(obj) <= System.identityHashCode(obj2) ? -1 : 1 : iCompareTo;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004b A[PHI: r7
  0x004b: PHI (r7v3 java.lang.Class<?>) = (r7v2 java.lang.Class<?>), (r7v4 java.lang.Class<?>) binds: [B:24:0x0049, B:16:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C17069q(p315j$.util.concurrent.C17070r r11) {
        /*
            r10 = this;
            r0 = -2
            r1 = 0
            r10.<init>(r0, r1, r1)
            r10.f49828f = r11
            r0 = r1
        L8:
            if (r11 == 0) goto L6c
            j$.util.concurrent.l r2 = r11.f49812d
            j$.util.concurrent.r r2 = (p315j$.util.concurrent.C17070r) r2
            r11.f49832g = r1
            r11.f49831f = r1
            r3 = 0
            if (r0 != 0) goto L1b
            r11.f49830e = r1
            r11.f49834i = r3
        L19:
            r0 = r11
            goto L68
        L1b:
            java.lang.Object r4 = r11.f49810b
            int r5 = r11.f49809a
            r6 = r0
            r7 = r1
        L21:
            java.lang.Object r8 = r6.f49810b
            int r9 = r6.f49809a
            if (r9 <= r5) goto L29
            r8 = -1
            goto L51
        L29:
            if (r9 >= r5) goto L2d
            r8 = 1
            goto L51
        L2d:
            if (r7 != 0) goto L35
            java.lang.Class r7 = p315j$.util.concurrent.ConcurrentHashMap.m56286c(r4)
            if (r7 == 0) goto L4b
        L35:
            int r9 = p315j$.util.concurrent.ConcurrentHashMap.f49775g
            if (r8 == 0) goto L48
            java.lang.Class r9 = r8.getClass()
            if (r9 == r7) goto L40
            goto L48
        L40:
            r9 = r4
            java.lang.Comparable r9 = (java.lang.Comparable) r9
            int r9 = r9.compareTo(r8)
            goto L49
        L48:
            r9 = 0
        L49:
            if (r9 != 0) goto L50
        L4b:
            int r8 = m56314i(r4, r8)
            goto L51
        L50:
            r8 = r9
        L51:
            if (r8 > 0) goto L56
            j$.util.concurrent.r r9 = r6.f49831f
            goto L58
        L56:
            j$.util.concurrent.r r9 = r6.f49832g
        L58:
            if (r9 != 0) goto L6a
            r11.f49830e = r6
            if (r8 > 0) goto L61
            r6.f49831f = r11
            goto L63
        L61:
            r6.f49832g = r11
        L63:
            j$.util.concurrent.r r11 = m56311c(r0, r11)
            goto L19
        L68:
            r11 = r2
            goto L8
        L6a:
            r6 = r9
            goto L21
        L6c:
            r10.f49827e = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p315j$.util.concurrent.C17069q.<init>(j$.util.concurrent.r):void");
    }

    /* renamed from: d */
    public final void m56315d() {
        if (f49825h.m55973c(this, f49826i, 0, 1)) {
            return;
        }
        boolean z11 = false;
        while (true) {
            int i11 = this.lockState;
            if ((i11 & (-3)) == 0) {
                if (f49825h.m55973c(this, f49826i, i11, 1)) {
                    break;
                }
            } else if ((i11 & 2) == 0) {
                if (f49825h.m55973c(this, f49826i, i11, i11 | 2)) {
                    this.f49829g = Thread.currentThread();
                    z11 = true;
                }
            } else if (z11) {
                LockSupport.park(this);
            }
        }
        if (z11) {
            this.f49829g = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001b, code lost:
    
        return r0;
     */
    @Override // p315j$.util.concurrent.C17064l
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p315j$.util.concurrent.C17064l mo56308a(java.lang.Object r9, int r10) {
        /*
            r8 = this;
            j$.util.concurrent.r r0 = r8.f49828f
        L2:
            r1 = 0
            if (r0 == 0) goto L59
            int r6 = r8.lockState
            r2 = r6 & 3
            if (r2 == 0) goto L20
            int r1 = r0.f49809a
            if (r1 != r10) goto L1c
            java.lang.Object r1 = r0.f49810b
            if (r1 == r9) goto L1b
            if (r1 == 0) goto L1c
            boolean r1 = r9.equals(r1)
            if (r1 == 0) goto L1c
        L1b:
            return r0
        L1c:
            j$.util.concurrent.l r0 = r0.f49812d
            r3 = r8
            goto L2
        L20:
            j$.sun.misc.a r2 = p315j$.util.concurrent.C17069q.f49825h
            long r4 = p315j$.util.concurrent.C17069q.f49826i
            int r7 = r6 + 4
            r3 = r8
            boolean r6 = r2.m55973c(r3, r4, r6, r7)
            if (r6 == 0) goto L2
            r6 = 6
            j$.util.concurrent.r r0 = r3.f49827e     // Catch: java.lang.Throwable -> L45
            if (r0 != 0) goto L33
            goto L37
        L33:
            j$.util.concurrent.r r1 = r0.m56318b(r10, r9, r1)     // Catch: java.lang.Throwable -> L45
        L37:
            int r9 = r2.m55975e(r8, r4)
            if (r9 != r6) goto L44
            java.lang.Thread r9 = r3.f49829g
            if (r9 == 0) goto L44
            java.util.concurrent.locks.LockSupport.unpark(r9)
        L44:
            return r1
        L45:
            r0 = move-exception
            r9 = r0
            j$.sun.misc.a r10 = p315j$.util.concurrent.C17069q.f49825h
            long r0 = p315j$.util.concurrent.C17069q.f49826i
            int r10 = r10.m55975e(r8, r0)
            if (r10 != r6) goto L58
            java.lang.Thread r10 = r3.f49829g
            if (r10 == 0) goto L58
            java.util.concurrent.locks.LockSupport.unpark(r10)
        L58:
            throw r9
        L59:
            r3 = r8
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p315j$.util.concurrent.C17069q.mo56308a(java.lang.Object, int):j$.util.concurrent.l");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0050 A[PHI: r0
  0x0050: PHI (r0v4 java.lang.Class<?>) = (r0v3 java.lang.Class<?>), (r0v5 java.lang.Class<?>) binds: [B:27:0x004e, B:19:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p315j$.util.concurrent.C17070r m56316e(int r12, java.lang.Object r13, java.lang.Object r14) {
        /*
            r11 = this;
            j$.util.concurrent.r r0 = r11.f49827e
            r7 = 0
            r8 = 0
            r6 = r0
            r0 = r7
            r1 = 0
        L7:
            if (r6 != 0) goto L18
            j$.util.concurrent.r r1 = new j$.util.concurrent.r
            r5 = 0
            r6 = 0
            r2 = r12
            r3 = r13
            r4 = r14
            r1.<init>(r2, r3, r4, r5, r6)
            r11.f49827e = r1
            r11.f49828f = r1
            return r7
        L18:
            int r4 = r6.f49809a
            r9 = 1
            if (r4 <= r12) goto L20
            r4 = -1
            r10 = -1
            goto L71
        L20:
            if (r4 >= r12) goto L24
            r10 = 1
            goto L71
        L24:
            java.lang.Object r4 = r6.f49810b
            if (r4 == r13) goto Lad
            if (r4 == 0) goto L32
            boolean r5 = r13.equals(r4)
            if (r5 == 0) goto L32
            goto Lad
        L32:
            if (r0 != 0) goto L3a
            java.lang.Class r0 = p315j$.util.concurrent.ConcurrentHashMap.m56286c(r13)
            if (r0 == 0) goto L50
        L3a:
            int r5 = p315j$.util.concurrent.ConcurrentHashMap.f49775g
            if (r4 == 0) goto L4d
            java.lang.Class r5 = r4.getClass()
            if (r5 == r0) goto L45
            goto L4d
        L45:
            r5 = r13
            java.lang.Comparable r5 = (java.lang.Comparable) r5
            int r5 = r5.compareTo(r4)
            goto L4e
        L4d:
            r5 = 0
        L4e:
            if (r5 != 0) goto L70
        L50:
            if (r1 != 0) goto L6a
            j$.util.concurrent.r r1 = r6.f49831f
            if (r1 == 0) goto L5e
            j$.util.concurrent.r r1 = r1.m56318b(r12, r13, r0)
            if (r1 != 0) goto L5d
            goto L5e
        L5d:
            return r1
        L5e:
            j$.util.concurrent.r r1 = r6.f49832g
            if (r1 == 0) goto L69
            j$.util.concurrent.r r1 = r1.m56318b(r12, r13, r0)
            if (r1 == 0) goto L69
            return r1
        L69:
            r1 = 1
        L6a:
            int r4 = m56314i(r13, r4)
            r10 = r4
            goto L71
        L70:
            r10 = r5
        L71:
            if (r10 > 0) goto L76
            j$.util.concurrent.r r4 = r6.f49831f
            goto L78
        L76:
            j$.util.concurrent.r r4 = r6.f49832g
        L78:
            if (r4 != 0) goto Laa
            j$.util.concurrent.r r5 = r11.f49828f
            j$.util.concurrent.r r1 = new j$.util.concurrent.r
            r2 = r12
            r3 = r13
            r4 = r14
            r1.<init>(r2, r3, r4, r5, r6)
            r11.f49828f = r1
            if (r5 == 0) goto L8a
            r5.f49833h = r1
        L8a:
            if (r10 > 0) goto L8f
            r6.f49831f = r1
            goto L91
        L8f:
            r6.f49832g = r1
        L91:
            boolean r0 = r6.f49834i
            if (r0 != 0) goto L98
            r1.f49834i = r9
            return r7
        L98:
            r11.m56315d()
            j$.util.concurrent.r r0 = r11.f49827e     // Catch: java.lang.Throwable -> La6
            j$.util.concurrent.r r0 = m56311c(r0, r1)     // Catch: java.lang.Throwable -> La6
            r11.f49827e = r0     // Catch: java.lang.Throwable -> La6
            r11.lockState = r8
            return r7
        La6:
            r0 = move-exception
            r11.lockState = r8
            throw r0
        Laa:
            r6 = r4
            goto L7
        Lad:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p315j$.util.concurrent.C17069q.m56316e(int, java.lang.Object, java.lang.Object):j$.util.concurrent.r");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x008e A[PHI: r0
  0x008e: PHI (r0v4 j$.util.concurrent.r) = (r0v3 j$.util.concurrent.r), (r0v12 j$.util.concurrent.r) binds: [B:55:0x008a, B:51:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m56317f(p315j$.util.concurrent.C17070r r11) {
        /*
            Method dump skipped, instructions count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p315j$.util.concurrent.C17069q.m56317f(j$.util.concurrent.r):boolean");
    }

    /* renamed from: g */
    public static C17070r m56312g(C17070r c17070r, C17070r c17070r2) {
        C17070r c17070r3;
        if (c17070r2 != null && (c17070r3 = c17070r2.f49832g) != null) {
            C17070r c17070r4 = c17070r3.f49831f;
            c17070r2.f49832g = c17070r4;
            if (c17070r4 != null) {
                c17070r4.f49830e = c17070r2;
            }
            C17070r c17070r5 = c17070r2.f49830e;
            c17070r3.f49830e = c17070r5;
            if (c17070r5 == null) {
                c17070r3.f49834i = false;
                c17070r = c17070r3;
            } else if (c17070r5.f49831f == c17070r2) {
                c17070r5.f49831f = c17070r3;
            } else {
                c17070r5.f49832g = c17070r3;
            }
            c17070r3.f49831f = c17070r2;
            c17070r2.f49830e = c17070r3;
        }
        return c17070r;
    }

    /* renamed from: h */
    public static C17070r m56313h(C17070r c17070r, C17070r c17070r2) {
        C17070r c17070r3;
        if (c17070r2 != null && (c17070r3 = c17070r2.f49831f) != null) {
            C17070r c17070r4 = c17070r3.f49832g;
            c17070r2.f49831f = c17070r4;
            if (c17070r4 != null) {
                c17070r4.f49830e = c17070r2;
            }
            C17070r c17070r5 = c17070r2.f49830e;
            c17070r3.f49830e = c17070r5;
            if (c17070r5 == null) {
                c17070r3.f49834i = false;
                c17070r = c17070r3;
            } else if (c17070r5.f49832g == c17070r2) {
                c17070r5.f49832g = c17070r3;
            } else {
                c17070r5.f49831f = c17070r3;
            }
            c17070r3.f49832g = c17070r2;
            c17070r2.f49830e = c17070r3;
        }
        return c17070r;
    }

    /* renamed from: c */
    public static C17070r m56311c(C17070r c17070r, C17070r c17070r2) {
        C17070r c17070r3;
        c17070r2.f49834i = true;
        while (true) {
            C17070r c17070r4 = c17070r2.f49830e;
            if (c17070r4 == null) {
                c17070r2.f49834i = false;
                return c17070r2;
            }
            if (!c17070r4.f49834i || (c17070r3 = c17070r4.f49830e) == null) {
                break;
            }
            C17070r c17070r5 = c17070r3.f49831f;
            if (c17070r4 == c17070r5) {
                C17070r c17070r6 = c17070r3.f49832g;
                if (c17070r6 != null && c17070r6.f49834i) {
                    c17070r6.f49834i = false;
                    c17070r4.f49834i = false;
                    c17070r3.f49834i = true;
                    c17070r2 = c17070r3;
                } else {
                    if (c17070r2 == c17070r4.f49832g) {
                        c17070r = m56312g(c17070r, c17070r4);
                        C17070r c17070r7 = c17070r4.f49830e;
                        c17070r3 = c17070r7 == null ? null : c17070r7.f49830e;
                        c17070r4 = c17070r7;
                        c17070r2 = c17070r4;
                    }
                    if (c17070r4 != null) {
                        c17070r4.f49834i = false;
                        if (c17070r3 != null) {
                            c17070r3.f49834i = true;
                            c17070r = m56313h(c17070r, c17070r3);
                        }
                    }
                }
            } else if (c17070r5 != null && c17070r5.f49834i) {
                c17070r5.f49834i = false;
                c17070r4.f49834i = false;
                c17070r3.f49834i = true;
                c17070r2 = c17070r3;
            } else {
                if (c17070r2 == c17070r4.f49831f) {
                    c17070r = m56313h(c17070r, c17070r4);
                    C17070r c17070r8 = c17070r4.f49830e;
                    c17070r3 = c17070r8 == null ? null : c17070r8.f49830e;
                    c17070r4 = c17070r8;
                    c17070r2 = c17070r4;
                }
                if (c17070r4 != null) {
                    c17070r4.f49834i = false;
                    if (c17070r3 != null) {
                        c17070r3.f49834i = true;
                        c17070r = m56312g(c17070r, c17070r3);
                    }
                }
            }
        }
        return c17070r;
    }

    /* renamed from: b */
    public static C17070r m56310b(C17070r c17070r, C17070r c17070r2) {
        while (c17070r2 != null && c17070r2 != c17070r) {
            C17070r c17070r3 = c17070r2.f49830e;
            if (c17070r3 == null) {
                c17070r2.f49834i = false;
                return c17070r2;
            }
            if (c17070r2.f49834i) {
                c17070r2.f49834i = false;
                return c17070r;
            }
            C17070r c17070r4 = c17070r3.f49831f;
            if (c17070r4 == c17070r2) {
                C17070r c17070r5 = c17070r3.f49832g;
                if (c17070r5 != null && c17070r5.f49834i) {
                    c17070r5.f49834i = false;
                    c17070r3.f49834i = true;
                    c17070r = m56312g(c17070r, c17070r3);
                    c17070r3 = c17070r2.f49830e;
                    c17070r5 = c17070r3 == null ? null : c17070r3.f49832g;
                }
                if (c17070r5 != null) {
                    C17070r c17070r6 = c17070r5.f49831f;
                    C17070r c17070r7 = c17070r5.f49832g;
                    if ((c17070r7 == null || !c17070r7.f49834i) && (c17070r6 == null || !c17070r6.f49834i)) {
                        c17070r5.f49834i = true;
                    } else {
                        if (c17070r7 == null || !c17070r7.f49834i) {
                            if (c17070r6 != null) {
                                c17070r6.f49834i = false;
                            }
                            c17070r5.f49834i = true;
                            c17070r = m56313h(c17070r, c17070r5);
                            c17070r3 = c17070r2.f49830e;
                            c17070r5 = c17070r3 != null ? c17070r3.f49832g : null;
                        }
                        if (c17070r5 != null) {
                            c17070r5.f49834i = c17070r3 == null ? false : c17070r3.f49834i;
                            C17070r c17070r8 = c17070r5.f49832g;
                            if (c17070r8 != null) {
                                c17070r8.f49834i = false;
                            }
                        }
                        if (c17070r3 != null) {
                            c17070r3.f49834i = false;
                            c17070r = m56312g(c17070r, c17070r3);
                        }
                        c17070r2 = c17070r;
                    }
                }
                c17070r2 = c17070r3;
            } else {
                if (c17070r4 != null && c17070r4.f49834i) {
                    c17070r4.f49834i = false;
                    c17070r3.f49834i = true;
                    c17070r = m56313h(c17070r, c17070r3);
                    c17070r3 = c17070r2.f49830e;
                    c17070r4 = c17070r3 == null ? null : c17070r3.f49831f;
                }
                if (c17070r4 != null) {
                    C17070r c17070r9 = c17070r4.f49831f;
                    C17070r c17070r10 = c17070r4.f49832g;
                    if ((c17070r9 == null || !c17070r9.f49834i) && (c17070r10 == null || !c17070r10.f49834i)) {
                        c17070r4.f49834i = true;
                    } else {
                        if (c17070r9 == null || !c17070r9.f49834i) {
                            if (c17070r10 != null) {
                                c17070r10.f49834i = false;
                            }
                            c17070r4.f49834i = true;
                            c17070r = m56312g(c17070r, c17070r4);
                            c17070r3 = c17070r2.f49830e;
                            c17070r4 = c17070r3 != null ? c17070r3.f49831f : null;
                        }
                        if (c17070r4 != null) {
                            c17070r4.f49834i = c17070r3 == null ? false : c17070r3.f49834i;
                            C17070r c17070r11 = c17070r4.f49831f;
                            if (c17070r11 != null) {
                                c17070r11.f49834i = false;
                            }
                        }
                        if (c17070r3 != null) {
                            c17070r3.f49834i = false;
                            c17070r = m56313h(c17070r, c17070r3);
                        }
                        c17070r2 = c17070r;
                    }
                }
                c17070r2 = c17070r3;
            }
        }
        return c17070r;
    }
}

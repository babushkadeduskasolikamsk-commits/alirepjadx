package p033b5;

import java.util.Arrays;
import java.util.Random;
import java.util.TreeSet;

/* renamed from: b5.b */
/* loaded from: classes3.dex */
public class C3289b {

    /* renamed from: a */
    public final TreeSet f11697a = new TreeSet();

    /* renamed from: b */
    public final C3288a f11698b = C3288a.m14930b(0);

    /* renamed from: c */
    public final Random f11699c = new Random();

    /* renamed from: d */
    public long f11700d = 0;

    /* renamed from: b5.b$a */
    public static class a {

        /* renamed from: a */
        public static C3289b f11701a = new C3289b();
    }

    /* renamed from: a */
    public static C3289b m14939a() {
        return a.f11701a;
    }

    /* renamed from: b */
    public synchronized void m14940b(C3288a c3288a) {
        if (c3288a != null) {
            try {
                int i11 = c3288a.f11695b;
                if (i11 < 524288) {
                    this.f11700d += i11;
                    this.f11697a.add(c3288a);
                    while (this.f11700d > 524288) {
                        this.f11700d -= (this.f11699c.nextBoolean() ? (C3288a) this.f11697a.pollFirst() : (C3288a) this.f11697a.pollLast()).f11695b;
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: c */
    public synchronized C3288a m14941c(int i11) {
        if (i11 >= 524288) {
            return C3288a.m14930b(i11);
        }
        C3288a c3288a = this.f11698b;
        c3288a.f11695b = i11;
        C3288a c3288aM14930b = (C3288a) this.f11697a.ceiling(c3288a);
        if (c3288aM14930b == null) {
            c3288aM14930b = C3288a.m14930b(i11);
        } else {
            Arrays.fill(c3288aM14930b.f11694a, (byte) 0);
            c3288aM14930b.f11696c = 0;
            this.f11697a.remove(c3288aM14930b);
            this.f11700d -= c3288aM14930b.f11695b;
        }
        return c3288aM14930b;
    }

    /* renamed from: d */
    public C3288a m14942d(byte[] bArr, int i11) {
        C3288a c3288aM14941c = m14941c(i11);
        System.arraycopy(bArr, 0, c3288aM14941c.f11694a, 0, i11);
        c3288aM14941c.f11696c = i11;
        return c3288aM14941c;
    }
}

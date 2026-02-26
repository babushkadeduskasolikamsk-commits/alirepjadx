package n40;

import java.util.concurrent.TimeUnit;
import l40.C18865n;

/* renamed from: n40.a */
/* loaded from: classes.dex */
public class C19387a {

    /* renamed from: d */
    public static final long f56871d = TimeUnit.HOURS.toMillis(24);

    /* renamed from: e */
    public static final long f56872e = TimeUnit.MINUTES.toMillis(30);

    /* renamed from: a */
    public final C18865n f56873a = C18865n.m60594c();

    /* renamed from: b */
    public long f56874b;

    /* renamed from: c */
    public int f56875c;

    /* renamed from: c */
    public static boolean m62123c(int i11) {
        if (i11 != 429) {
            return i11 >= 500 && i11 < 600;
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m62124d(int i11) {
        return (i11 >= 200 && i11 < 300) || i11 == 401 || i11 == 404;
    }

    /* renamed from: a */
    public final synchronized long m62125a(int i11) {
        if (m62123c(i11)) {
            return (long) Math.min(Math.pow(2.0d, this.f56875c) + this.f56873a.m60600e(), f56872e);
        }
        return f56871d;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0016  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean m62126b() {
        /*
            r5 = this;
            monitor-enter(r5)
            int r0 = r5.f56875c     // Catch: java.lang.Throwable -> L14
            if (r0 == 0) goto L16
            l40.n r0 = r5.f56873a     // Catch: java.lang.Throwable -> L14
            long r0 = r0.m60598a()     // Catch: java.lang.Throwable -> L14
            long r2 = r5.f56874b     // Catch: java.lang.Throwable -> L14
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L12
            goto L16
        L12:
            r0 = 0
            goto L17
        L14:
            r0 = move-exception
            goto L19
        L16:
            r0 = 1
        L17:
            monitor-exit(r5)
            return r0
        L19:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L14
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: n40.C19387a.m62126b():boolean");
    }

    /* renamed from: e */
    public final synchronized void m62127e() {
        this.f56875c = 0;
    }

    /* renamed from: f */
    public synchronized void m62128f(int i11) {
        if (m62124d(i11)) {
            m62127e();
            return;
        }
        this.f56875c++;
        this.f56874b = this.f56873a.m60598a() + m62125a(i11);
    }
}

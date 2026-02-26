package p182e9;

import java.util.concurrent.atomic.AtomicInteger;
import p326j9.AbstractC17461k;

/* renamed from: e9.g */
/* loaded from: classes4.dex */
public class C14192g {

    /* renamed from: d */
    public static C14192g f41945d = new C14192g();

    /* renamed from: b */
    public final AtomicInteger f41947b = new AtomicInteger(0);

    /* renamed from: c */
    public final AtomicInteger f41948c = new AtomicInteger(0);

    /* renamed from: a */
    public long f41946a = System.currentTimeMillis();

    /* renamed from: a */
    public static C14192g m50190a() {
        return f41945d;
    }

    /* renamed from: b */
    public long m50191b() {
        return this.f41946a;
    }

    /* renamed from: c */
    public long m50192c() {
        return this.f41947b.incrementAndGet();
    }

    /* renamed from: d */
    public long m50193d() {
        return this.f41948c.incrementAndGet();
    }

    /* renamed from: e */
    public void m50194e() {
        AbstractC17461k.m57049f("SessionTimeAndIndexMgr", "changeSession");
        this.f41946a = System.currentTimeMillis();
        this.f41947b.set(0);
        this.f41948c.set(0);
    }
}

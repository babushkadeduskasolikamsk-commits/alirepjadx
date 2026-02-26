package com.twitter.sdk.android.core;

import c60.C3619c;
import c60.InterfaceC3617a;
import c60.InterfaceC3620d;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import p030b2.AbstractC3269r;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.twitter.sdk.android.core.g */
/* loaded from: classes5.dex */
public class C13020g implements InterfaceC13050o {

    /* renamed from: a */
    public final InterfaceC3617a f38600a;

    /* renamed from: b */
    public final InterfaceC3620d f38601b;

    /* renamed from: c */
    public final ConcurrentHashMap f38602c;

    /* renamed from: d */
    public final ConcurrentHashMap f38603d;

    /* renamed from: e */
    public final C3619c f38604e;

    /* renamed from: f */
    public final AtomicReference f38605f;

    /* renamed from: g */
    public final String f38606g;

    /* renamed from: h */
    public volatile boolean f38607h;

    public C13020g(InterfaceC3617a interfaceC3617a, InterfaceC3620d interfaceC3620d, String str, String str2) {
        this(interfaceC3617a, interfaceC3620d, new ConcurrentHashMap(1), new ConcurrentHashMap(1), new C3619c(interfaceC3617a, interfaceC3620d, str), str2);
    }

    @Override // com.twitter.sdk.android.core.InterfaceC13050o
    /* renamed from: a */
    public void mo46679a(long j11) {
        m46688j();
        if (this.f38605f.get() != null && ((Session) this.f38605f.get()).m46651b() == j11) {
            synchronized (this) {
                this.f38605f.set(null);
                this.f38604e.m15754a();
            }
        }
        this.f38602c.remove(Long.valueOf(j11));
        C3619c c3619c = (C3619c) this.f38603d.remove(Long.valueOf(j11));
        if (c3619c != null) {
            c3619c.m15754a();
        }
    }

    @Override // com.twitter.sdk.android.core.InterfaceC13050o
    /* renamed from: b */
    public void mo46680b(Session session) {
        if (session == null) {
            throw new IllegalArgumentException("Session must not be null!");
        }
        m46688j();
        m46684f(session.m46651b(), session, true);
    }

    @Override // com.twitter.sdk.android.core.InterfaceC13050o
    /* renamed from: c */
    public Map mo46681c() {
        m46688j();
        return Collections.unmodifiableMap(this.f38602c);
    }

    @Override // com.twitter.sdk.android.core.InterfaceC13050o
    /* renamed from: d */
    public Session mo46682d() {
        m46688j();
        return (Session) this.f38605f.get();
    }

    /* renamed from: e */
    public String m46683e(long j11) {
        return this.f38606g + "_" + j11;
    }

    /* renamed from: f */
    public final void m46684f(long j11, Session session, boolean z11) {
        this.f38602c.put(Long.valueOf(j11), session);
        C3619c c3619c = (C3619c) this.f38603d.get(Long.valueOf(j11));
        if (c3619c == null) {
            c3619c = new C3619c(this.f38600a, this.f38601b, m46683e(j11));
            this.f38603d.putIfAbsent(Long.valueOf(j11), c3619c);
        }
        c3619c.m15756c(session);
        Session session2 = (Session) this.f38605f.get();
        if (session2 == null || session2.m46651b() == j11 || z11) {
            synchronized (this) {
                AbstractC3269r.m14909a(this.f38605f, session2, session);
                this.f38604e.m15756c(session);
            }
        }
    }

    /* renamed from: g */
    public boolean m46685g(String str) {
        return str.startsWith(this.f38606g);
    }

    /* renamed from: h */
    public final void m46686h() {
        Session session = (Session) this.f38604e.m15755b();
        if (session != null) {
            m46684f(session.m46651b(), session, false);
        }
    }

    /* renamed from: i */
    public final synchronized void m46687i() {
        if (this.f38607h) {
            m46686h();
            m46689k();
            this.f38607h = false;
        }
    }

    /* renamed from: j */
    public void m46688j() {
        if (this.f38607h) {
            m46687i();
        }
    }

    /* renamed from: k */
    public final void m46689k() {
        Session session;
        for (Map.Entry<String, ?> entry : this.f38600a.get().getAll().entrySet()) {
            if (m46685g(entry.getKey()) && (session = (Session) this.f38601b.mo15757a((String) entry.getValue())) != null) {
                m46684f(session.m46651b(), session, false);
            }
        }
    }

    public C13020g(InterfaceC3617a interfaceC3617a, InterfaceC3620d interfaceC3620d, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, C3619c c3619c, String str) {
        this.f38607h = true;
        this.f38600a = interfaceC3617a;
        this.f38601b = interfaceC3620d;
        this.f38602c = concurrentHashMap;
        this.f38603d = concurrentHashMap2;
        this.f38604e = c3619c;
        this.f38605f = new AtomicReference();
        this.f38606g = str;
    }
}

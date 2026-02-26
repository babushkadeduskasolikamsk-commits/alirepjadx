package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.sessions.api.SessionSubscriber;
import t30.C21734g;
import y30.C23132g;

/* renamed from: com.google.firebase.crashlytics.internal.common.l */
/* loaded from: classes5.dex */
public class C12005l implements SessionSubscriber {

    /* renamed from: a */
    public final C11992e0 f36269a;

    /* renamed from: b */
    public final C12003k f36270b;

    public C12005l(C11992e0 c11992e0, C23132g c23132g) {
        this.f36269a = c11992e0;
        this.f36270b = new C12003k(c23132g);
    }

    @Override // com.google.firebase.sessions.api.SessionSubscriber
    /* renamed from: a */
    public boolean mo43246a() {
        return this.f36269a.m43193d();
    }

    @Override // com.google.firebase.sessions.api.SessionSubscriber
    /* renamed from: b */
    public SessionSubscriber.Name mo43247b() {
        return SessionSubscriber.Name.CRASHLYTICS;
    }

    @Override // com.google.firebase.sessions.api.SessionSubscriber
    /* renamed from: c */
    public void mo43248c(SessionSubscriber.C12289a c12289a) {
        C21734g.m69545f().m69547b("App Quality Sessions session changed: " + c12289a);
        this.f36270b.m43242f(c12289a.m44416a());
    }

    /* renamed from: d */
    public String m43249d(String str) {
        return this.f36270b.m43241c(str);
    }

    /* renamed from: e */
    public void m43250e(String str) {
        this.f36270b.m43243g(str);
    }
}

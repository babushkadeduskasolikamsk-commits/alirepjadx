package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.profile.UserProfile;

/* renamed from: io.appmetrica.analytics.impl.Q0 */
/* loaded from: classes6.dex */
public final class RunnableC15878Q0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ UserProfile f46701a;

    /* renamed from: b */
    public final /* synthetic */ C16444n1 f46702b;

    public RunnableC15878Q0(C16444n1 c16444n1, UserProfile userProfile) {
        this.f46702b = c16444n1;
        this.f46701a = userProfile;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16444n1.m55112a(this.f46702b).reportUserProfile(this.f46701a);
    }
}

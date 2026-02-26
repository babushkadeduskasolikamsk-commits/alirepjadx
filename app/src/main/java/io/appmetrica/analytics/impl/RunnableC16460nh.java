package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.profile.UserProfile;

/* renamed from: io.appmetrica.analytics.impl.nh */
/* loaded from: classes6.dex */
public final class RunnableC16460nh implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ UserProfile f48244a;

    /* renamed from: b */
    public final /* synthetic */ C15627Fh f48245b;

    public RunnableC16460nh(C15627Fh c15627Fh, UserProfile userProfile) {
        this.f48245b = c15627Fh;
        this.f48244a = userProfile;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15627Fh c15627Fh = this.f48245b;
        C15627Fh.m53804a(c15627Fh.f46110a, c15627Fh.f46113d, c15627Fh.f46114e).reportUserProfile(this.f48244a);
    }
}

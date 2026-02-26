package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import java.util.HashSet;

/* renamed from: io.appmetrica.analytics.impl.l2 */
/* loaded from: classes6.dex */
public final class C16395l2 {

    /* renamed from: a */
    public final ICommonExecutor f48078a;

    /* renamed from: b */
    public final HashSet f48079b;

    public C16395l2(long j11) {
        this(C16647v4.m55487h().m55493e().m55176b());
    }

    /* renamed from: a */
    public final synchronized void m55076a(C16008Vb c16008Vb, long j11) {
        this.f48079b.add(new C16370k2(c16008Vb, this.f48078a, j11));
    }

    public C16395l2(IHandlerExecutor iHandlerExecutor) {
        this.f48079b = new HashSet();
        this.f48078a = iHandlerExecutor;
    }
}

package com.aliexpress.aer.core.analytics.aer.trackedEventsStorage;

import kotlin.jvm.internal.Intrinsics;
import pe.C20168e;

/* renamed from: com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.j */
/* loaded from: classes.dex */
public final class C4767j implements InterfaceC4766i {
    @Override // com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.InterfaceC4766i
    /* renamed from: a */
    public C4764g mo19923a(C4758a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Long timestamp$core_analytics_release = C20168e.Companion.toTimestamp$core_analytics_release(event.m19908b());
        return new C4764g(event.m19907a(), timestamp$core_analytics_release != null ? timestamp$core_analytics_release.longValue() : System.currentTimeMillis(), event);
    }

    @Override // com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.InterfaceC4766i
    /* renamed from: b */
    public C4758a mo19924b(C4764g entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        C4758a c4758aM19919a = entity.m19919a();
        c4758aM19919a.m19909c(entity.m19920b());
        return c4758aM19919a;
    }
}

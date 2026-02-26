package com.aliexpress.aer.module.push.analytics.data.repository;

import com.aliexpress.aer.module.push.analytics.data.PushRealtimeAnalyticsTrackerService;
import com.aliexpress.aer.module.push.analytics.data.model.PushRealtimeAnalyticsTrackerIOException;
import com.aliexpress.aer.module.push.analytics.data.model.PushRealtimeAnalyticsTrackerResponseException;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.C18527z0;
import retrofit2.C20800u;
import s30.C21415i;

/* loaded from: classes4.dex */
public final class PushAnalyticsRepositoryImpl {

    /* renamed from: c */
    public static final C7048a f22189c = new C7048a(null);

    /* renamed from: a */
    public final PushRealtimeAnalyticsTrackerService f22190a;

    /* renamed from: b */
    public final AbstractC18385i0 f22191b;

    /* renamed from: com.aliexpress.aer.module.push.analytics.data.repository.PushAnalyticsRepositoryImpl$a */
    public static final class C7048a {
        public /* synthetic */ C7048a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7048a() {
        }
    }

    public PushAnalyticsRepositoryImpl(PushRealtimeAnalyticsTrackerService trackerService, AbstractC18385i0 coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(trackerService, "trackerService");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.f22190a = trackerService;
        this.f22191b = coroutineDispatcher;
    }

    /* renamed from: e */
    public final void m26888e(Throwable th2) {
        m26890g(new PushRealtimeAnalyticsTrackerIOException(th2));
    }

    /* renamed from: f */
    public final void m26889f(C20800u c20800u) {
        m26890g(new PushRealtimeAnalyticsTrackerResponseException("Response code: " + c20800u.m66601b() + "; trace id: " + c20800u.m66603e().m63262b("X-Aer-Trace-Id")));
    }

    /* renamed from: g */
    public final void m26890g(Exception exc) {
        C21415i.m68740b().m68743e(exc);
    }

    /* renamed from: h */
    public final long m26891h(int i11) {
        if (i11 != 1) {
            return i11 != 2 ? 10000L : 30000L;
        }
        return 120000L;
    }

    /* renamed from: i */
    public Object m26892i(List list, int i11, Continuation continuation) {
        Object objM58946g = AbstractC18380h.m58946g(this.f22191b, new PushAnalyticsRepositoryImpl$trackEvent$2(this, list, i11, null), continuation);
        return objM58946g == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM58946g : Unit.INSTANCE;
    }

    public /* synthetic */ PushAnalyticsRepositoryImpl(PushRealtimeAnalyticsTrackerService pushRealtimeAnalyticsTrackerService, AbstractC18385i0 abstractC18385i0, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? PushRealtimeAnalyticsTrackerService.INSTANCE.m26882a() : pushRealtimeAnalyticsTrackerService, (i11 & 2) != 0 ? C18527z0.m59437b() : abstractC18385i0);
    }
}

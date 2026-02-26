package com.aliexpress.aer.core.analytics.aer;

import android.app.Application;
import android.support.v4.media.AbstractC0272a;
import android.util.Log;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.aer.core.analytics.aer.mutexes.InterfaceC4740a;
import com.aliexpress.aer.core.analytics.aer.mutexes.InterprocessAnalyticsMutexImpl;
import com.aliexpress.aer.core.analytics.aer.p069db.AerAnalyticsDatabase;
import com.aliexpress.aer.core.analytics.aer.p069db.WithAnalyticsMutexAerEventDao;
import com.aliexpress.aer.core.analytics.aer.repository.InterfaceC4754a;
import com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository;
import com.aliexpress.aer.core.analytics.aer.scheduler.TimeIntervalScheduler;
import com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.C4767j;
import com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage;
import com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.WithAnalyticsMutexTrackedEventDao;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import me.C19104a;
import p389le.AbstractC18917b;
import p623te.C21850b;
import p745xh.C22991a;
import tf.AbstractC21854b;

/* renamed from: com.aliexpress.aer.core.analytics.aer.e */
/* loaded from: classes.dex */
public final class C4731e {

    /* renamed from: a */
    public static final C4731e f17052a = new C4731e();

    /* renamed from: b */
    public static final Lazy f17053b = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.analytics.aer.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            C4731e.m19766b();
            return null;
        }
    });

    /* renamed from: c */
    public static final Lazy f17054c = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.analytics.aer.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4731e.m19768d();
        }
    });

    /* renamed from: b */
    public static /* synthetic */ AbstractC18917b m19766b() {
        m19769e();
        return null;
    }

    /* renamed from: d */
    public static final InterprocessAnalyticsMutexImpl m19768d() {
        return new InterprocessAnalyticsMutexImpl("global", null, 2, null);
    }

    /* renamed from: e */
    public static final AbstractC18917b m19769e() {
        JSONObject jSONObjectM72853l = C22991a.f68269m.m72853l("aer_analytics_config");
        if (jSONObjectM72853l != null) {
            AbstractC0272a.m854a(AbstractC21854b.m69835b(jSONObjectM72853l, AbstractC18917b.class));
        }
        return null;
    }

    /* renamed from: g */
    public static final Unit m19770g(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Log.e("AERAnalytics", "Error occurred", it);
        return Unit.INSTANCE;
    }

    /* renamed from: f */
    public final AerAnalyticsTracker m19771f(Application application, AbstractC4733g key, InterfaceC4754a networkRepository) {
        Object objM74317constructorimpl;
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(networkRepository, "networkRepository");
        try {
            Result.Companion companion = Result.INSTANCE;
            m19773i();
            C19104a c19104a = new C19104a(new Function1() { // from class: com.aliexpress.aer.core.analytics.aer.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4731e.m19770g((Throwable) obj);
                }
            });
            AerAnalyticsDatabase aerAnalyticsDatabaseM19714b = AerAnalyticsDatabase.INSTANCE.m19714b(application, key);
            objM74317constructorimpl = Result.m74317constructorimpl(new AerAnalyticsTracker(networkRepository, new TrackerDatabaseRepository(new WithAnalyticsMutexAerEventDao(aerAnalyticsDatabaseM19714b.mo19711f0(), m19772h()), 20, null, null, 1000L, c19104a, 12, null), new TrackedEventsStorage(0, new WithAnalyticsMutexTrackedEventDao(m19772h(), aerAnalyticsDatabaseM19714b.mo19712g0()), new C4767j(), c19104a, null, null, 49, null), new TimeIntervalScheduler(30000L), c19104a, 10, 10));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM74320exceptionOrNullimpl = Result.m74320exceptionOrNullimpl(objM74317constructorimpl);
        if (thM74320exceptionOrNullimpl != null) {
            f17052a.m19774j(key.m19775a() + " analytics tracker is not initialized", thM74320exceptionOrNullimpl);
            objM74317constructorimpl = null;
        }
        return (AerAnalyticsTracker) objM74317constructorimpl;
    }

    /* renamed from: h */
    public final InterfaceC4740a m19772h() {
        return (InterfaceC4740a) f17054c.getValue();
    }

    /* renamed from: i */
    public final AbstractC18917b m19773i() {
        AbstractC0272a.m854a(f17053b.getValue());
        return null;
    }

    /* renamed from: j */
    public final void m19774j(String str, Throwable th2) {
        C21850b.f64903a.m69833n(str, th2);
    }
}

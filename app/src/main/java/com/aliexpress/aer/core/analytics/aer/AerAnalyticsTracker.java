package com.aliexpress.aer.core.analytics.aer;

import com.aliexpress.aer.core.analytics.aer.repository.InterfaceC4754a;
import com.aliexpress.aer.core.analytics.aer.repository.InterfaceC4755b;
import com.aliexpress.aer.core.analytics.aer.scheduler.InterfaceC4756a;
import com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage;
import io.appmetrica.analytics.impl.C16177c9;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import p364kf.C17759a;
import pe.AbstractC20164a;

/* loaded from: classes.dex */
public final class AerAnalyticsTracker {

    /* renamed from: h */
    public static final C4705a f16988h = new C4705a(null);

    /* renamed from: a */
    public final InterfaceC4754a f16989a;

    /* renamed from: b */
    public final InterfaceC4755b f16990b;

    /* renamed from: c */
    public final TrackedEventsStorage f16991c;

    /* renamed from: d */
    public final InterfaceC4756a f16992d;

    /* renamed from: e */
    public final InterfaceC18448n0 f16993e;

    /* renamed from: f */
    public final int f16994f;

    /* renamed from: g */
    public final AbstractC4707a f16995g;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.aer.AerAnalyticsTracker$1", m58029f = "AerAnalyticsTracker.kt", m58030i = {}, m58031l = {C16177c9.f47434K}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.core.analytics.aer.AerAnalyticsTracker$1 */
    public static final class C47041 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $minBucketSize;
        int label;

        /* renamed from: com.aliexpress.aer.core.analytics.aer.AerAnalyticsTracker$1$a */
        public static final class a implements InterfaceC18297e {

            /* renamed from: a */
            public final /* synthetic */ AerAnalyticsTracker f16996a;

            public a(AerAnalyticsTracker aerAnalyticsTracker) {
                this.f16996a = aerAnalyticsTracker;
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List list, Continuation continuation) {
                this.f16996a.m19683l(list, "bucketFilled");
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C47041(int i11, Continuation<? super C47041> continuation) {
            super(2, continuation);
            this.$minBucketSize = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AerAnalyticsTracker.this.new C47041(this.$minBucketSize, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18294d interfaceC18294dMo19875e = AerAnalyticsTracker.this.f16990b.mo19875e(this.$minBucketSize);
                a aVar = new a(AerAnalyticsTracker.this);
                this.label = 1;
                if (interfaceC18294dMo19875e.mo7947a(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C47041) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.aer.AerAnalyticsTracker$a */
    public static final class C4705a {
        public /* synthetic */ C4705a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C4705a() {
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.aer.AerAnalyticsTracker$b */
    public static final class C4706b extends AbstractC4707a {
        public C4706b() {
        }

        @Override // com.aliexpress.aer.core.analytics.aer.AbstractC4707a
        /* renamed from: d */
        public void mo19688d() {
            AerAnalyticsTracker.this.m19680i("activityResumed");
        }

        @Override // com.aliexpress.aer.core.analytics.aer.AbstractC4707a
        /* renamed from: g */
        public void mo19689g() {
            AerAnalyticsTracker.this.m19680i("activityStopped");
        }
    }

    public AerAnalyticsTracker(InterfaceC4754a networkRepository, InterfaceC4755b storageRepository, TrackedEventsStorage trackedEventsStorage, InterfaceC4756a scheduler, InterfaceC18448n0 scope, int i11, int i12) {
        Intrinsics.checkNotNullParameter(networkRepository, "networkRepository");
        Intrinsics.checkNotNullParameter(storageRepository, "storageRepository");
        Intrinsics.checkNotNullParameter(trackedEventsStorage, "trackedEventsStorage");
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f16989a = networkRepository;
        this.f16990b = storageRepository;
        this.f16991c = trackedEventsStorage;
        this.f16992d = scheduler;
        this.f16993e = scope;
        this.f16994f = i11;
        this.f16995g = new C4706b();
        AbstractC18431j.m59116d(scope, null, null, new C47041(i12, null), 3, null);
    }

    /* renamed from: n */
    public static final Unit m19679n(AerAnalyticsTracker aerAnalyticsTracker) {
        aerAnalyticsTracker.m19680i("schedule");
        return Unit.INSTANCE;
    }

    /* renamed from: i */
    public final void m19680i(String str) {
        AbstractC18431j.m59116d(this.f16993e, null, null, new AerAnalyticsTracker$forceTrackEvents$1(this, str, null), 3, null);
    }

    /* renamed from: j */
    public final AbstractC4707a m19681j() {
        return this.f16995g;
    }

    /* renamed from: k */
    public final void m19682k(AbstractC20164a abstractC20164a) {
        AbstractC18431j.m59116d(this.f16993e, null, null, new AerAnalyticsTracker$saveEvent$1(this, abstractC20164a, null), 3, null);
    }

    /* renamed from: l */
    public final void m19683l(List list, String str) {
        if (list.isEmpty()) {
            return;
        }
        this.f16992d.stop();
        AbstractC18431j.m59116d(this.f16993e, null, null, new AerAnalyticsTracker$sendEvents$1(this, list, str, null), 3, null);
    }

    /* renamed from: m */
    public final void m19684m() {
        this.f16992d.mo19882a(new Function0() { // from class: com.aliexpress.aer.core.analytics.aer.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerAnalyticsTracker.m19679n(this.f17055a);
            }
        });
    }

    /* renamed from: o */
    public final void m19685o(AbstractC20164a event, boolean z11) {
        Intrinsics.checkNotNullParameter(event, "event");
        AnalyticsCounter.f16998a.m19694e();
        if (z11 && C17759a.m57833b()) {
            m19686p(event);
            return;
        }
        m19682k(event);
        m19684m();
        this.f16991c.m19893k(event);
    }

    /* renamed from: p */
    public final void m19686p(AbstractC20164a abstractC20164a) {
        AbstractC18431j.m59116d(this.f16993e, null, null, new AerAnalyticsTracker$trackImmediately$1(this, abstractC20164a, null), 3, null);
    }
}

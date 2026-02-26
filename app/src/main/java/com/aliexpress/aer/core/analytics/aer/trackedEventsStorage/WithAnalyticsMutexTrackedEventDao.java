package com.aliexpress.aer.core.analytics.aer.trackedEventsStorage;

import com.aliexpress.aer.core.analytics.aer.mutexes.InterfaceC4740a;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class WithAnalyticsMutexTrackedEventDao implements InterfaceC4759b {

    /* renamed from: a */
    public final InterfaceC4740a f17135a;

    /* renamed from: b */
    public final InterfaceC4759b f17136b;

    public WithAnalyticsMutexTrackedEventDao(InterfaceC4740a mutex, InterfaceC4759b original) {
        Intrinsics.checkNotNullParameter(mutex, "mutex");
        Intrinsics.checkNotNullParameter(original, "original");
        this.f17135a = mutex;
        this.f17136b = original;
    }

    @Override // com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.InterfaceC4759b
    /* renamed from: a */
    public Object mo19904a(int i11, Continuation continuation) {
        return this.f17135a.mo19802a(new WithAnalyticsMutexTrackedEventDao$getEvents$2(this, i11, null), continuation);
    }

    @Override // com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.InterfaceC4759b
    /* renamed from: b */
    public Object mo19905b(List list, Continuation continuation) {
        Object objMo19802a = this.f17135a.mo19802a(new WithAnalyticsMutexTrackedEventDao$insertAll$2(this, list, null), continuation);
        return objMo19802a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo19802a : Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.InterfaceC4759b
    /* renamed from: c */
    public Object mo19906c(int i11, Continuation continuation) {
        Object objMo19802a = this.f17135a.mo19802a(new WithAnalyticsMutexTrackedEventDao$trim$2(this, i11, null), continuation);
        return objMo19802a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo19802a : Unit.INSTANCE;
    }
}

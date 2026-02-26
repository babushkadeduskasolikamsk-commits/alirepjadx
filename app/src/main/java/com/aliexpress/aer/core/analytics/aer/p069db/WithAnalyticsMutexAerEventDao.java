package com.aliexpress.aer.core.analytics.aer.p069db;

import com.aliexpress.aer.core.analytics.aer.mutexes.InterfaceC4740a;
import com.aliexpress.aer.core.analytics.aer.p069db.EventEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class WithAnalyticsMutexAerEventDao implements AerEventDao {

    /* renamed from: a */
    public final AerEventDao f17022a;

    /* renamed from: b */
    public final InterfaceC4740a f17023b;

    public WithAnalyticsMutexAerEventDao(AerEventDao original, InterfaceC4740a mutex) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(mutex, "mutex");
        this.f17022a = original;
        this.f17023b = mutex;
    }

    @Override // com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao
    /* renamed from: b */
    public Object mo19721b(List list, Continuation continuation) {
        Object objMo19802a = this.f17023b.mo19802a(new WithAnalyticsMutexAerEventDao$insertAll$2(this, list, null), continuation);
        return objMo19802a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo19802a : Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao
    /* renamed from: c */
    public Object mo19722c(List list, Continuation continuation) {
        return this.f17023b.mo19802a(new WithAnalyticsMutexAerEventDao$delete$2(this, list, null), continuation);
    }

    @Override // com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao
    /* renamed from: d */
    public Object mo19723d(int i11, int i12, Continuation continuation) {
        return this.f17023b.mo19802a(new C4718x65284e7f(this, i11, i12, null), continuation);
    }

    @Override // com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao
    /* renamed from: e */
    public Object mo19724e(List list, Continuation continuation) {
        return this.f17023b.mo19802a(new WithAnalyticsMutexAerEventDao$countSavedEvents$2(this, list, null), continuation);
    }

    @Override // com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao
    /* renamed from: f */
    public Object mo19725f(EventEntity.State state, int i11, int i12, Continuation continuation) {
        return this.f17023b.mo19802a(new WithAnalyticsMutexAerEventDao$getItems$2(this, state, i11, i12, null), continuation);
    }

    @Override // com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao
    /* renamed from: g */
    public Object mo19726g(Continuation continuation) {
        return this.f17023b.mo19802a(new WithAnalyticsMutexAerEventDao$deleteAll$2(this, null), continuation);
    }

    @Override // com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao
    /* renamed from: h */
    public Object mo19727h(EventEntity.State state, EventEntity.State state2, List list, Continuation continuation) {
        Object objMo19802a = this.f17023b.mo19802a(new WithAnalyticsMutexAerEventDao$updateState$4(this, state, state2, list, null), continuation);
        return objMo19802a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo19802a : Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao
    /* renamed from: i */
    public Object mo19728i(EventEntity eventEntity, Continuation continuation) {
        Object objMo19802a = this.f17023b.mo19802a(new WithAnalyticsMutexAerEventDao$insert$2(this, eventEntity, null), continuation);
        return objMo19802a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo19802a : Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao
    /* renamed from: j */
    public Object mo19729j(EventEntity.State state, EventEntity.State state2, Continuation continuation) {
        Object objMo19802a = this.f17023b.mo19802a(new WithAnalyticsMutexAerEventDao$updateState$2(this, state, state2, null), continuation);
        return objMo19802a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo19802a : Unit.INSTANCE;
    }
}

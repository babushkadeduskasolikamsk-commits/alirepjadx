package ru.aliexpress.buyer.core.p566ug.affiliate.repo;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "ru.aliexpress.buyer.core.ug.affiliate.repo.AffiliateTrackerRepositoryImpl", m58029f = "AffiliateTrackerRepositoryImpl.kt", m58030i = {}, m58031l = {20}, m58032m = "trackAffiliateTraffic", m58033n = {}, m58034s = {})
/* loaded from: classes6.dex */
public final class AffiliateTrackerRepositoryImpl$trackAffiliateTraffic$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AffiliateTrackerRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AffiliateTrackerRepositoryImpl$trackAffiliateTraffic$1(AffiliateTrackerRepositoryImpl affiliateTrackerRepositoryImpl, Continuation<? super AffiliateTrackerRepositoryImpl$trackAffiliateTraffic$1> continuation) {
        super(continuation);
        this.this$0 = affiliateTrackerRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo66870a(null, null, null, this);
    }
}

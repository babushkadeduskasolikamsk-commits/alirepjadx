package ru.aliexpress.buyer.core.p566ug.affiliate;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "ru.aliexpress.buyer.core.ug.affiliate.AffiliateTrafficReporter", m58029f = "AffiliateTrafficReporter.kt", m58030i = {0}, m58031l = {81}, m58032m = "isAffiliateUri", m58033n = {"uri"}, m58034s = {"L$0"})
/* loaded from: classes6.dex */
public final class AffiliateTrafficReporter$isAffiliateUri$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AffiliateTrafficReporter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AffiliateTrafficReporter$isAffiliateUri$1(AffiliateTrafficReporter affiliateTrafficReporter, Continuation<? super AffiliateTrafficReporter$isAffiliateUri$1> continuation) {
        super(continuation);
        this.this$0 = affiliateTrafficReporter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m66842i(null, this);
    }
}

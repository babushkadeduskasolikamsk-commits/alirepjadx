package com.aliexpress.aer.core.security;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator", m58029f = "SecureCacheRepositoryAggregator.kt", m58030i = {0, 0}, m58031l = {16, 17}, m58032m = "setCacheData", m58033n = {ExperimentGroupDO.COLUMN_KEY, "value"}, m58034s = {"L$0", "Z$0"})
/* loaded from: classes4.dex */
public final class SecureCacheRepositoryAggregator$setCacheData$3 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SecureCacheRepositoryAggregator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecureCacheRepositoryAggregator$setCacheData$3(SecureCacheRepositoryAggregator secureCacheRepositoryAggregator, Continuation<? super SecureCacheRepositoryAggregator$setCacheData$3> continuation) {
        super(continuation);
        this.this$0 = secureCacheRepositoryAggregator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo21447e(null, false, this);
    }
}

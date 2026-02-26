package com.aliexpress.aer.core.security;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator", m58029f = "SecureCacheRepositoryAggregator.kt", m58030i = {0, 1}, m58031l = {26, 26, C16177c9.f47433J}, m58032m = "getCacheData", m58033n = {ExperimentGroupDO.COLUMN_KEY, ExperimentGroupDO.COLUMN_KEY}, m58034s = {"L$0", "L$0"})
/* loaded from: classes.dex */
public final class SecureCacheRepositoryAggregator$getCacheData$3 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SecureCacheRepositoryAggregator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecureCacheRepositoryAggregator$getCacheData$3(SecureCacheRepositoryAggregator secureCacheRepositoryAggregator, Continuation<? super SecureCacheRepositoryAggregator$getCacheData$3> continuation) {
        super(continuation);
        this.this$0 = secureCacheRepositoryAggregator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo21443a(null, this);
    }
}

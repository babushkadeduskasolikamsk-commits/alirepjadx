package com.aliexpress.aer.core.analytics.network.aer.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.network.aer.repository.MonetizationTrackerNetworkRepository", m58029f = "MonetizationTrackerNetworkRepository.kt", m58030i = {0, 0, 0, 1, 1, 1}, m58031l = {45, 49}, m58032m = "sendWithRetry", m58033n = {"events", "retryLimit", "counter", "events", "retryLimit", "counter"}, m58034s = {"L$0", "I$0", "I$1", "L$0", "I$0", "I$1"})
/* loaded from: classes.dex */
public final class MonetizationTrackerNetworkRepository$sendWithRetry$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MonetizationTrackerNetworkRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MonetizationTrackerNetworkRepository$sendWithRetry$1(MonetizationTrackerNetworkRepository monetizationTrackerNetworkRepository, Continuation<? super MonetizationTrackerNetworkRepository$sendWithRetry$1> continuation) {
        super(continuation);
        this.this$0 = monetizationTrackerNetworkRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo19879a(null, 0, this);
    }
}

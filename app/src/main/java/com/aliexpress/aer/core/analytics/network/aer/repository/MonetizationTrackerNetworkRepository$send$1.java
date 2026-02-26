package com.aliexpress.aer.core.analytics.network.aer.repository;

import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.network.aer.repository.MonetizationTrackerNetworkRepository", m58029f = "MonetizationTrackerNetworkRepository.kt", m58030i = {}, m58031l = {25, C16177c9.f47433J}, m58032m = "send", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class MonetizationTrackerNetworkRepository$send$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MonetizationTrackerNetworkRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MonetizationTrackerNetworkRepository$send$1(MonetizationTrackerNetworkRepository monetizationTrackerNetworkRepository, Continuation<? super MonetizationTrackerNetworkRepository$send$1> continuation) {
        super(continuation);
        this.this$0 = monetizationTrackerNetworkRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo19880b(null, this);
    }
}

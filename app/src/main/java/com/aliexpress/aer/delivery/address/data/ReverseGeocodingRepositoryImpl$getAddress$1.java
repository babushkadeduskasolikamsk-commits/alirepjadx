package com.aliexpress.aer.delivery.address.data;

import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.data.ReverseGeocodingRepositoryImpl", m58029f = "ReverseGeocodingRepositoryImpl.kt", m58030i = {}, m58031l = {32, C16177c9.f47435L}, m58032m = "getAddress", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ReverseGeocodingRepositoryImpl$getAddress$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ReverseGeocodingRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReverseGeocodingRepositoryImpl$getAddress$1(ReverseGeocodingRepositoryImpl reverseGeocodingRepositoryImpl, Continuation<? super ReverseGeocodingRepositoryImpl$getAddress$1> continuation) {
        super(continuation);
        this.this$0 = reverseGeocodingRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo21743a(null, this);
    }
}

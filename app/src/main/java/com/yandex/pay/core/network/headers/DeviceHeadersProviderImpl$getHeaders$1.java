package com.yandex.pay.core.network.headers;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.core.network.headers.DeviceHeadersProviderImpl", m58029f = "DeviceHeadersProviderImpl.kt", m58030i = {0}, m58031l = {12}, m58032m = "getHeaders", m58033n = {"destination$iv$iv"}, m58034s = {"L$0"})
/* loaded from: classes4.dex */
final class DeviceHeadersProviderImpl$getHeaders$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC13530a this$0;

    public DeviceHeadersProviderImpl$getHeaders$1(AbstractC13530a abstractC13530a, Continuation<? super DeviceHeadersProviderImpl$getHeaders$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}

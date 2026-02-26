package com.aliexpress.aer.core.network.shared.headers;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p764y.C23082f;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.network.shared.headers.NetworkHeadersRepositoryImpl", m58029f = "NetworkHeadersRepositoryImpl.kt", m58030i = {0}, m58031l = {28, C23082f.HIGH_LIMITED_APP_NUM}, m58032m = "setHeaderEnabled", m58033n = {"enabled"}, m58034s = {"Z$0"})
/* loaded from: classes4.dex */
public final class NetworkHeadersRepositoryImpl$setHeaderEnabled$1 extends ContinuationImpl {
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ NetworkHeadersRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkHeadersRepositoryImpl$setHeaderEnabled$1(NetworkHeadersRepositoryImpl networkHeadersRepositoryImpl, Continuation<? super NetworkHeadersRepositoryImpl$setHeaderEnabled$1> continuation) {
        super(continuation);
        this.this$0 = networkHeadersRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m21170c(null, null, false, this);
    }
}

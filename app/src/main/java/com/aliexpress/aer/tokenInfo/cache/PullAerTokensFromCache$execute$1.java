package com.aliexpress.aer.tokenInfo.cache;

import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.tokenInfo.cache.PullAerTokensFromCache", m58029f = "PullAerTokensFromCache.kt", m58030i = {1, 2, 2, 3, 3, 3, 4, 4, 4, 4}, m58031l = {18, 19, 23, 24, C16177c9.f47434K}, m58032m = "execute", m58033n = {"accessToken", "accessToken", "accessTokenTimeout", "accessToken", "accessTokenTimeout", "refreshToken", "accessToken", "accessTokenTimeout", "refreshToken", "refreshTokenTimeout"}, m58034s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes.dex */
public final class PullAerTokensFromCache$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PullAerTokensFromCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PullAerTokensFromCache$execute$1(PullAerTokensFromCache pullAerTokensFromCache, Continuation<? super PullAerTokensFromCache$execute$1> continuation) {
        super(continuation);
        this.this$0 = pullAerTokensFromCache;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m28384a(this);
    }
}

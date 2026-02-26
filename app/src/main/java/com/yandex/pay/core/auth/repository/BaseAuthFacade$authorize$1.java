package com.yandex.pay.core.auth.repository;

import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.core.auth.repository.BaseAuthFacade", m58029f = "BaseAuthFacade.kt", m58030i = {1, 1, 1}, m58031l = {C16177c9.f47438O, 44, 45}, m58032m = "authorize-2bvfegE$suspendImpl", m58033n = {"$this", "token", "isYandexoid"}, m58034s = {"L$0", "L$1", "Z$0"})
/* loaded from: classes4.dex */
public final class BaseAuthFacade$authorize$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BaseAuthFacade this$0;

    public BaseAuthFacade$authorize$1(BaseAuthFacade baseAuthFacade, Continuation<? super BaseAuthFacade$authorize$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return BaseAuthFacade.m47972b(null, null, false, this);
    }
}

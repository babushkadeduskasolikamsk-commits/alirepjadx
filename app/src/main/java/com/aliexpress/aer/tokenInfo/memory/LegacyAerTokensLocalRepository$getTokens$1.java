package com.aliexpress.aer.tokenInfo.memory;

import com.aliexpress.aer.tokenInfo.cache.PullAerTokensFromCache;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lcom/aliexpress/aer/tokenInfo/memory/a;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/aliexpress/aer/tokenInfo/memory/a;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.tokenInfo.memory.LegacyAerTokensLocalRepository$getTokens$1", m58029f = "LegacyAerTokensLocalRepository.kt", m58030i = {}, m58031l = {14}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class LegacyAerTokensLocalRepository$getTokens$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super C7475a>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LegacyAerTokensLocalRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyAerTokensLocalRepository$getTokens$1(LegacyAerTokensLocalRepository legacyAerTokensLocalRepository, Continuation<? super LegacyAerTokensLocalRepository$getTokens$1> continuation) {
        super(2, continuation);
        this.this$0 = legacyAerTokensLocalRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LegacyAerTokensLocalRepository$getTokens$1 legacyAerTokensLocalRepository$getTokens$1 = new LegacyAerTokensLocalRepository$getTokens$1(this.this$0, continuation);
        legacyAerTokensLocalRepository$getTokens$1.L$0 = obj;
        return legacyAerTokensLocalRepository$getTokens$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM74317constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                LegacyAerTokensLocalRepository legacyAerTokensLocalRepository = this.this$0;
                Result.Companion companion = Result.INSTANCE;
                PullAerTokensFromCache pullAerTokensFromCache = legacyAerTokensLocalRepository.f23234a;
                this.label = 1;
                obj = pullAerTokensFromCache.m28384a(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            C7475a c7475a = (C7475a) obj;
            if (c7475a == null || c7475a.m28438a().getAccessToken().length() == 0 || c7475a.m28438a().getRefreshToken().length() == 0) {
                c7475a = null;
            }
            objM74317constructorimpl = Result.m74317constructorimpl(c7475a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            return null;
        }
        return objM74317constructorimpl;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super C7475a> continuation) {
        return ((LegacyAerTokensLocalRepository$getTokens$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

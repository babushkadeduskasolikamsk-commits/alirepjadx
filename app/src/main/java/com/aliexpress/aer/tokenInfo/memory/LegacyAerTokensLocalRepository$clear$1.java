package com.aliexpress.aer.tokenInfo.memory;

import com.aliexpress.aer.tokenInfo.cache.C7473a;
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

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.tokenInfo.memory.LegacyAerTokensLocalRepository$clear$1", m58029f = "LegacyAerTokensLocalRepository.kt", m58030i = {}, m58031l = {37}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class LegacyAerTokensLocalRepository$clear$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LegacyAerTokensLocalRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyAerTokensLocalRepository$clear$1(LegacyAerTokensLocalRepository legacyAerTokensLocalRepository, Continuation<? super LegacyAerTokensLocalRepository$clear$1> continuation) {
        super(2, continuation);
        this.this$0 = legacyAerTokensLocalRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LegacyAerTokensLocalRepository$clear$1 legacyAerTokensLocalRepository$clear$1 = new LegacyAerTokensLocalRepository$clear$1(this.this$0, continuation);
        legacyAerTokensLocalRepository$clear$1.L$0 = obj;
        return legacyAerTokensLocalRepository$clear$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                LegacyAerTokensLocalRepository legacyAerTokensLocalRepository = this.this$0;
                Result.Companion companion = Result.INSTANCE;
                C7473a c7473a = legacyAerTokensLocalRepository.f23236c;
                this.label = 1;
                if (c7473a.m28388a(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((LegacyAerTokensLocalRepository$clear$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

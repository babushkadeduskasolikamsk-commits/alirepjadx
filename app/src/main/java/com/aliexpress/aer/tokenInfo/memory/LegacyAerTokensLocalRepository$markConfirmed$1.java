package com.aliexpress.aer.tokenInfo.memory;

import com.aliexpress.aer.tokenInfo.cache.SaveAerTokenDataUseCase;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Z"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.tokenInfo.memory.LegacyAerTokensLocalRepository$markConfirmed$1", m58029f = "LegacyAerTokensLocalRepository.kt", m58030i = {}, m58031l = {31}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nLegacyAerTokensLocalRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyAerTokensLocalRepository.kt\ncom/aliexpress/aer/tokenInfo/memory/LegacyAerTokensLocalRepository$markConfirmed$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,42:1\n1#2:43\n*E\n"})
/* loaded from: classes4.dex */
public final class LegacyAerTokensLocalRepository$markConfirmed$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Boolean>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LegacyAerTokensLocalRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyAerTokensLocalRepository$markConfirmed$1(LegacyAerTokensLocalRepository legacyAerTokensLocalRepository, Continuation<? super LegacyAerTokensLocalRepository$markConfirmed$1> continuation) {
        super(2, continuation);
        this.this$0 = legacyAerTokensLocalRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LegacyAerTokensLocalRepository$markConfirmed$1 legacyAerTokensLocalRepository$markConfirmed$1 = new LegacyAerTokensLocalRepository$markConfirmed$1(this.this$0, continuation);
        legacyAerTokensLocalRepository$markConfirmed$1.L$0 = obj;
        return legacyAerTokensLocalRepository$markConfirmed$1;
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
                SaveAerTokenDataUseCase saveAerTokenDataUseCase = legacyAerTokensLocalRepository.f23235b;
                this.label = 1;
                if (saveAerTokenDataUseCase.m28386a(true, this) == coroutine_suspended) {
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
        return Boxing.boxBoolean(true);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Boolean> continuation) {
        return ((LegacyAerTokensLocalRepository$markConfirmed$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

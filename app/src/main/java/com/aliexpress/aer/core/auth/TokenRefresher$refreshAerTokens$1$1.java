package com.aliexpress.aer.core.auth;

import android.util.Log;
import com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;
import p652un.C22269a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Z"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.auth.TokenRefresher$refreshAerTokens$1$1", m58029f = "TokenRefresher.kt", m58030i = {}, m58031l = {69}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class TokenRefresher$refreshAerTokens$1$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Boolean>, Object> {
    final /* synthetic */ InterfaceC4840a $eventHandler;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TokenRefresher$refreshAerTokens$1$1(InterfaceC4840a interfaceC4840a, Continuation<? super TokenRefresher$refreshAerTokens$1$1> continuation) {
        super(2, continuation);
        this.$eventHandler = interfaceC4840a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TokenRefresher$refreshAerTokens$1$1(this.$eventHandler, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        boolean zM20199g = true;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            TokenRefresher.f17314a.m20198f().mo23193e();
            RefreshAerTokensUseCase refreshAerTokensUseCaseM70924b = C22269a.f66101a.m70924b();
            this.label = 1;
            obj = refreshAerTokensUseCaseM70924b.m28443c(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        RefreshAerTokensUseCase.AbstractC7492a abstractC7492a = (RefreshAerTokensUseCase.AbstractC7492a) obj;
        if (abstractC7492a instanceof RefreshAerTokensUseCase.AbstractC7492a.a.AbstractC23667a.C23668a) {
            zM20199g = TokenRefresher.f17314a.m20199g(this.$eventHandler, ((RefreshAerTokensUseCase.AbstractC7492a.a.AbstractC23667a.C23668a) abstractC7492a).m28454a());
        } else if (abstractC7492a instanceof RefreshAerTokensUseCase.AbstractC7492a.a.AbstractC23667a.b) {
            zM20199g = TokenRefresher.f17314a.m20199g(this.$eventHandler, ((RefreshAerTokensUseCase.AbstractC7492a.a.AbstractC23667a.b) abstractC7492a).m28455a());
        } else if (abstractC7492a instanceof RefreshAerTokensUseCase.AbstractC7492a.a.AbstractC23667a.c) {
            zM20199g = TokenRefresher.f17314a.m20199g(this.$eventHandler, ((RefreshAerTokensUseCase.AbstractC7492a.a.AbstractC23667a.c) abstractC7492a).m28456a());
        } else if (Intrinsics.areEqual(abstractC7492a, RefreshAerTokensUseCase.AbstractC7492a.a.e.f23250a)) {
            zM20199g = TokenRefresher.f17314a.m20199g(this.$eventHandler, null);
        } else {
            if (Intrinsics.areEqual(abstractC7492a, RefreshAerTokensUseCase.AbstractC7492a.a.b.f23247a)) {
                Log.e("TokenRefresher", "Failed to get current token");
                TokenRefresher.f17314a.m20198f().mo23192d(false, "GET_CURRENT_TOKEN_FAILED");
            } else if (Intrinsics.areEqual(abstractC7492a, RefreshAerTokensUseCase.AbstractC7492a.a.d.f23249a)) {
                Log.e("TokenRefresher", "Failed to save new token");
                TokenRefresher.f17314a.m20198f().mo23192d(false, "TOKEN_SAVE_FAILED");
            } else if (Intrinsics.areEqual(abstractC7492a, RefreshAerTokensUseCase.AbstractC7492a.a.c.f23248a)) {
                Log.e("TokenRefresher", "Error occurred when refreshing token");
                TokenRefresher.f17314a.m20198f().mo23192d(false, "CONNECTION_ERROR");
            } else {
                if (!Intrinsics.areEqual(abstractC7492a, RefreshAerTokensUseCase.AbstractC7492a.b.f23251a)) {
                    throw new NoWhenBranchMatchedException();
                }
                TokenRefresher.f17314a.m20198f().mo23192d(true, "SUCCESS");
            }
            zM20199g = false;
        }
        return Boxing.boxBoolean(zM20199g);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Boolean> continuation) {
        return ((TokenRefresher$refreshAerTokens$1$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

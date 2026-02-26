package com.aliexpress.aer.core.cookie.usecase;

import android.util.Log;
import android.webkit.ValueCallback;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import s30.C21415i;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.cookie.usecase.ClearUserCookiesUseCase$setCookie$1", m58029f = "ClearUserCookiesUseCase.kt", m58030i = {}, m58031l = {46}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ClearUserCookiesUseCase$setCookie$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $cookie;
    final /* synthetic */ String $domain;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ClearUserCookiesUseCase this$0;

    /* renamed from: com.aliexpress.aer.core.cookie.usecase.ClearUserCookiesUseCase$setCookie$1$a */
    public static final class C4865a implements ValueCallback {

        /* renamed from: a */
        public final /* synthetic */ String f17360a;

        /* renamed from: b */
        public final /* synthetic */ String f17361b;

        /* renamed from: c */
        public final /* synthetic */ ClearUserCookiesUseCase f17362c;

        /* renamed from: d */
        public final /* synthetic */ Continuation f17363d;

        public C4865a(String str, String str2, ClearUserCookiesUseCase clearUserCookiesUseCase, Continuation continuation) {
            this.f17360a = str;
            this.f17361b = str2;
            this.f17362c = clearUserCookiesUseCase;
            this.f17363d = continuation;
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onReceiveValue(Boolean bool) {
            if (!bool.booleanValue()) {
                String str = "Set failed for domain=" + this.f17360a + " cookieName=" + this.f17361b;
                Log.e(this.f17362c.f17359c, "   " + str);
                C21415i.m68740b().m68743e(new AerClearCookieFailedException(str));
            }
            Continuation continuation = this.f17363d;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m74317constructorimpl(Unit.INSTANCE));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClearUserCookiesUseCase$setCookie$1(ClearUserCookiesUseCase clearUserCookiesUseCase, String str, String str2, Continuation<? super ClearUserCookiesUseCase$setCookie$1> continuation) {
        super(2, continuation);
        this.this$0 = clearUserCookiesUseCase;
        this.$domain = str;
        this.$cookie = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ClearUserCookiesUseCase$setCookie$1(this.this$0, this.$domain, this.$cookie, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            ClearUserCookiesUseCase clearUserCookiesUseCase = this.this$0;
            String str = this.$domain;
            String str2 = this.$cookie;
            this.L$0 = clearUserCookiesUseCase;
            this.L$1 = str;
            this.L$2 = str2;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
            String unused = clearUserCookiesUseCase.f17359c;
            clearUserCookiesUseCase.f17357a.setCookie(str, str2, new C4865a(str, str2, clearUserCookiesUseCase, safeContinuation));
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((ClearUserCookiesUseCase$setCookie$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

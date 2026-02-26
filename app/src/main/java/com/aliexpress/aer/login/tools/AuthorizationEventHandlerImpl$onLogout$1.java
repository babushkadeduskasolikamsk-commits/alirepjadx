package com.aliexpress.aer.login.tools;

import android.content.Context;
import com.aliexpress.aer.login.tools.usecase.LogoutUseCase;
import com.aliexpress.framework.inject.traffic.TrafficService;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import p196eq.C14286a;
import p548r9.AbstractC20694c;
import p764y.C23082f;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.tools.AuthorizationEventHandlerImpl$onLogout$1", m58029f = "AuthorizationEventHandlerImpl.kt", m58030i = {}, m58031l = {C23082f.MEDIUM_LIMITED_APP_NUM}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class AuthorizationEventHandlerImpl$onLogout$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isShowDialog;
    int label;
    final /* synthetic */ AuthorizationEventHandlerImpl this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Z"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.login.tools.AuthorizationEventHandlerImpl$onLogout$1$1", m58029f = "AuthorizationEventHandlerImpl.kt", m58030i = {}, m58031l = {52}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    @SourceDebugExtension({"SMAP\nAuthorizationEventHandlerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthorizationEventHandlerImpl.kt\ncom/aliexpress/aer/login/tools/AuthorizationEventHandlerImpl$onLogout$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,66:1\n1#2:67\n*E\n"})
    /* renamed from: com.aliexpress.aer.login.tools.AuthorizationEventHandlerImpl$onLogout$1$1 */
    public static final class C57401 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Boolean>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AuthorizationEventHandlerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C57401(AuthorizationEventHandlerImpl authorizationEventHandlerImpl, Continuation<? super C57401> continuation) {
            super(2, continuation);
            this.this$0 = authorizationEventHandlerImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C57401 c57401 = new C57401(this.this$0, continuation);
            c57401.L$0 = obj;
            return c57401;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Unit unit;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            try {
                Result.Companion companion = Result.INSTANCE;
                TrafficService trafficService = (TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class);
                if (trafficService != null) {
                    trafficService.trackEvent("logout");
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m74317constructorimpl(unit);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m74317constructorimpl(ResultKt.createFailure(th2));
            }
            LogoutUseCase logoutUseCase = this.this$0.f19751a;
            this.label = 1;
            Object objM23331a = logoutUseCase.m23331a(true, "SESSION_VERIFY_LOGOUT", this);
            return objM23331a == coroutine_suspended ? coroutine_suspended : objM23331a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Boolean> continuation) {
            return ((C57401) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthorizationEventHandlerImpl$onLogout$1(boolean z11, AuthorizationEventHandlerImpl authorizationEventHandlerImpl, Continuation<? super AuthorizationEventHandlerImpl$onLogout$1> continuation) {
        super(2, continuation);
        this.$isShowDialog = z11;
        this.this$0 = authorizationEventHandlerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AuthorizationEventHandlerImpl$onLogout$1(this.$isShowDialog, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            AbstractC18385i0 abstractC18385i0M59437b = C18527z0.m59437b();
            C57401 c57401 = new C57401(this.this$0, null);
            this.label = 1;
            if (AbstractC18380h.m58946g(abstractC18385i0M59437b, c57401, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Context contextM50433f = C14286a.m50428c().m50433f();
        Nav.m30740h(contextM50433f).m30750D("https://aliexpress.ru/account.html");
        if (contextM50433f == null) {
            contextM50433f = AbstractC8160a.m30717b();
        }
        Nav.m30740h(contextM50433f).m30750D("aliexpress://" + (this.$isShowDialog ? "member/signin/dialog" : "member/signin"));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((AuthorizationEventHandlerImpl$onLogout$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

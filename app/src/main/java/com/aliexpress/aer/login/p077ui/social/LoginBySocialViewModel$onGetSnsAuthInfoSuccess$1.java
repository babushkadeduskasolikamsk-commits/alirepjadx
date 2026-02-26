package com.aliexpress.aer.login.p077ui.social;

import androidx.view.AbstractC2167p0;
import com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo;
import com.aliexpress.aer.login.data.models.PreCheckRequestBody;
import com.aliexpress.aer.login.data.models.PreCheckResponse;
import com.aliexpress.aer.login.data.repositories.InterfaceC5680f0;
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
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.social.LoginBySocialViewModel$onGetSnsAuthInfoSuccess$1", m58029f = "LoginBySocialViewModel.kt", m58030i = {}, m58031l = {91}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class LoginBySocialViewModel$onGetSnsAuthInfoSuccess$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseSnsUserInfo $userInfo;
    int label;
    final /* synthetic */ LoginBySocialViewModel this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.social.LoginBySocialViewModel$onGetSnsAuthInfoSuccess$1$1", m58029f = "LoginBySocialViewModel.kt", m58030i = {}, m58031l = {104, 103}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.login.ui.social.LoginBySocialViewModel$onGetSnsAuthInfoSuccess$1$1 */
    public static final class C66991 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseSnsUserInfo $userInfo;
        Object L$0;
        int label;
        final /* synthetic */ LoginBySocialViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C66991(LoginBySocialViewModel loginBySocialViewModel, BaseSnsUserInfo baseSnsUserInfo, Continuation<? super C66991> continuation) {
            super(2, continuation);
            this.this$0 = loginBySocialViewModel;
            this.$userInfo = baseSnsUserInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C66991(this.this$0, this.$userInfo, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
        
            if (r1.m25820c0((com.aliexpress.aer.login.domain.LoginBySnsUseCase.AbstractC5715a) r9, r8) == r0) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L23
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.throwOnFailure(r9)
                goto L62
            L13:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L1b:
                java.lang.Object r1 = r8.L$0
                com.aliexpress.aer.login.ui.social.LoginBySocialViewModel r1 = (com.aliexpress.aer.login.p077ui.social.LoginBySocialViewModel) r1
                kotlin.ResultKt.throwOnFailure(r9)
                goto L55
            L23:
                kotlin.ResultKt.throwOnFailure(r9)
                com.aliexpress.aer.login.ui.social.LoginBySocialViewModel r1 = r8.this$0
                com.aliexpress.aer.login.domain.LoginBySnsUseCase r9 = com.aliexpress.aer.login.p077ui.social.LoginBySocialViewModel.m25813R(r1)
                com.aliexpress.aer.login.ui.social.LoginBySocialViewModel r5 = r8.this$0
                com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody$ProcessType r5 = com.aliexpress.aer.login.p077ui.social.LoginBySocialViewModel.m25815T(r5)
                if (r5 != 0) goto L3a
                java.lang.String r5 = "processType"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                r5 = r4
            L3a:
                com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo r6 = r8.$userInfo
                com.aliexpress.aer.login.ui.social.LoginBySocialViewModel r7 = r8.this$0
                java.lang.String r7 = com.aliexpress.aer.login.p077ui.social.LoginBySocialViewModel.m25816U(r7)
                if (r7 != 0) goto L4a
                java.lang.String r7 = "snsAuthType"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
                r7 = r4
            L4a:
                r8.L$0 = r1
                r8.label = r3
                java.lang.Object r9 = r9.m23058g(r5, r6, r7, r8)
                if (r9 != r0) goto L55
                goto L61
            L55:
                com.aliexpress.aer.login.domain.LoginBySnsUseCase$a r9 = (com.aliexpress.aer.login.domain.LoginBySnsUseCase.AbstractC5715a) r9
                r8.L$0 = r4
                r8.label = r2
                java.lang.Object r9 = com.aliexpress.aer.login.p077ui.social.LoginBySocialViewModel.m25817V(r1, r9, r8)
                if (r9 != r0) goto L62
            L61:
                return r0
            L62:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.social.LoginBySocialViewModel$onGetSnsAuthInfoSuccess$1.C66991.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C66991) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginBySocialViewModel$onGetSnsAuthInfoSuccess$1(LoginBySocialViewModel loginBySocialViewModel, BaseSnsUserInfo baseSnsUserInfo, Continuation<? super LoginBySocialViewModel$onGetSnsAuthInfoSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = loginBySocialViewModel;
        this.$userInfo = baseSnsUserInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginBySocialViewModel$onGetSnsAuthInfoSuccess$1(this.this$0, this.$userInfo, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC5680f0 interfaceC5680f0 = this.this$0.f21455d;
            String str = this.$userInfo.userId;
            String str2 = this.this$0.f21462k;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("snsAuthType");
                str2 = null;
            }
            PreCheckRequestBody preCheckRequestBody = new PreCheckRequestBody(null, null, new PreCheckRequestBody.SnsInfo(str, str2), 3, null);
            this.label = 1;
            obj = interfaceC5680f0.mo22872a(preCheckRequestBody, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        InterfaceC5680f0.a aVar = (InterfaceC5680f0.a) obj;
        if (aVar instanceof InterfaceC5680f0.a.c) {
            PreCheckResponse.Result resultM22922a = ((InterfaceC5680f0.a.c) aVar).m22922a();
            if (resultM22922a != null ? Intrinsics.areEqual(resultM22922a.getUseAegEndpoints(), Boxing.boxBoolean(true)) : false) {
                LoginBySocialViewModel.m25819b0(this.this$0, Boxing.boxInt(1009), null, null, null, null, 30, null);
            } else {
                AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this.this$0), null, null, new C66991(this.this$0, this.$userInfo, null), 3, null);
            }
        } else if (aVar instanceof InterfaceC5680f0.a.C23576a) {
            LoginBySocialViewModel.m25819b0(this.this$0, null, ((InterfaceC5680f0.a.C23576a) aVar).m22921a(), null, null, null, 29, null);
        } else {
            if (!(aVar instanceof InterfaceC5680f0.a.b) && !(aVar instanceof InterfaceC5680f0.a.d)) {
                throw new NoWhenBranchMatchedException();
            }
            LoginBySocialViewModel.m25819b0(this.this$0, null, null, null, null, null, 31, null);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((LoginBySocialViewModel$onGetSnsAuthInfoSuccess$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

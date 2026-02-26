package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.login.data.repositories.InterfaceC5673c;
import com.aliexpress.aer.login.domain.C5723a;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.BindPhoneWithSnsUiState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p301ik.InterfaceC15406a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsFreshViewModel$onLoginBySocialSuccess$1", m58029f = "BindPhoneWithSnsFreshViewModel.kt", m58030i = {}, m58031l = {100}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nBindPhoneWithSnsFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BindPhoneWithSnsFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithSnsFreshViewModel$onLoginBySocialSuccess$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,201:1\n230#2,5:202\n230#2,5:207\n230#2,5:212\n230#2,5:217\n230#2,5:222\n230#2,5:227\n*S KotlinDebug\n*F\n+ 1 BindPhoneWithSnsFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithSnsFreshViewModel$onLoginBySocialSuccess$1\n*L\n99#1:202,5\n103#1:207,5\n104#1:212,5\n111#1:217,5\n112#1:222,5\n117#1:227,5\n*E\n"})
/* loaded from: classes4.dex */
public final class BindPhoneWithSnsFreshViewModel$onLoginBySocialSuccess$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BindPhoneWithSnsFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindPhoneWithSnsFreshViewModel$onLoginBySocialSuccess$1(BindPhoneWithSnsFreshViewModel bindPhoneWithSnsFreshViewModel, Continuation<? super BindPhoneWithSnsFreshViewModel$onLoginBySocialSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = bindPhoneWithSnsFreshViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$6(InterfaceC15406a interfaceC15406a) {
        interfaceC15406a.mo53494l();
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BindPhoneWithSnsFreshViewModel$onLoginBySocialSuccess$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18369w0 interfaceC18369w0 = this.this$0.f20622g;
            do {
                value = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value, BindPhoneWithSnsUiState.m24568b((BindPhoneWithSnsUiState) value, null, true, null, null, null, null, null, SecExceptionCode.SEC_ERROR_INIT_PARSE_USER_CONFIG_ERROR, null)));
            C5723a c5723a = this.this$0.f20620e;
            String str = this.this$0.f20627l;
            this.label = 1;
            obj = c5723a.m23151a(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        InterfaceC5673c.a aVar = (InterfaceC5673c.a) obj;
        if (aVar instanceof InterfaceC5673c.a.AbstractC23570a) {
            InterfaceC5673c.a.AbstractC23570a abstractC23570a = (InterfaceC5673c.a.AbstractC23570a) aVar;
            this.this$0.f20621f.mo24617s(null, abstractC23570a.mo22888a());
            InterfaceC18369w0 interfaceC18369w02 = this.this$0.f20622g;
            do {
                value5 = interfaceC18369w02.getValue();
            } while (!interfaceC18369w02.mo58754e(value5, BindPhoneWithSnsUiState.m24568b((BindPhoneWithSnsUiState) value5, null, false, null, null, null, null, null, SecExceptionCode.SEC_ERROR_INIT_PARSE_USER_CONFIG_ERROR, null)));
            InterfaceC18369w0 interfaceC18369w03 = this.this$0.f20622g;
            do {
                value6 = interfaceC18369w03.getValue();
            } while (!interfaceC18369w03.mo58754e(value6, BindPhoneWithSnsUiState.m24568b((BindPhoneWithSnsUiState) value6, null, false, null, null, new BindPhoneWithSnsUiState.AbstractC6172b.a(abstractC23570a.mo22888a()), null, null, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_LOAD_FAILED, null)));
        } else if (aVar instanceof InterfaceC5673c.a.b) {
            this.this$0.f20621f.mo24617s(null, ((InterfaceC5673c.a.b) aVar).m22889a());
            InterfaceC18369w0 interfaceC18369w04 = this.this$0.f20622g;
            do {
                value3 = interfaceC18369w04.getValue();
            } while (!interfaceC18369w04.mo58754e(value3, BindPhoneWithSnsUiState.m24568b((BindPhoneWithSnsUiState) value3, null, false, null, null, null, null, null, SecExceptionCode.SEC_ERROR_INIT_PARSE_USER_CONFIG_ERROR, null)));
            InterfaceC18369w0 interfaceC18369w05 = this.this$0.f20622g;
            do {
                value4 = interfaceC18369w05.getValue();
            } while (!interfaceC18369w05.mo58754e(value4, BindPhoneWithSnsUiState.m24568b((BindPhoneWithSnsUiState) value4, null, false, null, null, new BindPhoneWithSnsUiState.AbstractC6172b.a(null), null, null, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_LOAD_FAILED, null)));
        } else {
            if (!Intrinsics.areEqual(aVar, InterfaceC5673c.a.c.f19371a)) {
                throw new NoWhenBranchMatchedException();
            }
            this.this$0.f20621f.mo24613P(Boxing.boxBoolean(true));
            InterfaceC18369w0 interfaceC18369w06 = this.this$0.f20622g;
            do {
                value2 = interfaceC18369w06.getValue();
            } while (!interfaceC18369w06.mo58754e(value2, BindPhoneWithSnsUiState.m24568b((BindPhoneWithSnsUiState) value2, null, false, null, null, null, null, null, SecExceptionCode.SEC_ERROR_INIT_PARSE_USER_CONFIG_ERROR, null)));
            this.this$0.m24555a0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.z1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return BindPhoneWithSnsFreshViewModel$onLoginBySocialSuccess$1.invokeSuspend$lambda$6((InterfaceC15406a) obj2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((BindPhoneWithSnsFreshViewModel$onLoginBySocialSuccess$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import com.aliexpress.aer.login.p077ui.TranslationProvider;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginByEmailUiState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18369w0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithEmailFreshViewModel$loadTranslations$2", m58029f = "BindPhoneWithEmailFreshViewModel.kt", m58030i = {}, m58031l = {74}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nBindPhoneWithEmailFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BindPhoneWithEmailFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithEmailFreshViewModel$loadTranslations$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,155:1\n230#2,5:156\n230#2,5:161\n*S KotlinDebug\n*F\n+ 1 BindPhoneWithEmailFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithEmailFreshViewModel$loadTranslations$2\n*L\n76#1:156,5\n78#1:161,5\n*E\n"})
/* loaded from: classes4.dex */
public final class BindPhoneWithEmailFreshViewModel$loadTranslations$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BindPhoneWithEmailFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindPhoneWithEmailFreshViewModel$loadTranslations$2(BindPhoneWithEmailFreshViewModel bindPhoneWithEmailFreshViewModel, Continuation<? super BindPhoneWithEmailFreshViewModel$loadTranslations$2> continuation) {
        super(2, continuation);
        this.this$0 = bindPhoneWithEmailFreshViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BindPhoneWithEmailFreshViewModel$loadTranslations$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object value2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            TranslationProvider.C5791a c5791a = TranslationProvider.f19863d;
            List list = this.this$0.f20569t;
            this.label = 1;
            obj = c5791a.m23381b(list, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        TranslationProvider translationProvider = (TranslationProvider) obj;
        if (translationProvider == null) {
            InterfaceC18369w0 interfaceC18369w0M23525d0 = this.this$0.m23525d0();
            do {
                value2 = interfaceC18369w0M23525d0.getValue();
            } while (!interfaceC18369w0M23525d0.mo58754e(value2, LoginByEmailUiState.m23569b((LoginByEmailUiState) value2, LoginByEmailUiState.ScreenState.ERROR, false, false, null, null, null, null, null, null, 510, null)));
        } else {
            InterfaceC18369w0 interfaceC18369w0M23525d02 = this.this$0.m23525d0();
            do {
                value = interfaceC18369w0M23525d02.getValue();
            } while (!interfaceC18369w0M23525d02.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, LoginByEmailUiState.ScreenState.SUCCESS, false, false, null, null, null, null, translationProvider, null, 382, null)));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((BindPhoneWithEmailFreshViewModel$loadTranslations$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

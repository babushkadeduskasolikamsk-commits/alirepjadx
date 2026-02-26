package com.aliexpress.aer.login.p077ui.loginByPhone.confirm;

import com.aliexpress.aer.login.p077ui.TranslationProvider;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel$loadTranslations$1", m58029f = "LoginByPhoneConfirmViewModel.kt", m58030i = {}, m58031l = {189}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class LoginByPhoneConfirmViewModel$loadTranslations$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LoginByPhoneConfirmViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginByPhoneConfirmViewModel$loadTranslations$1(LoginByPhoneConfirmViewModel loginByPhoneConfirmViewModel, Continuation<? super LoginByPhoneConfirmViewModel$loadTranslations$1> continuation) {
        super(2, continuation);
        this.this$0 = loginByPhoneConfirmViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginByPhoneConfirmViewModel$loadTranslations$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            TranslationProvider.C5791a c5791a = TranslationProvider.f19863d;
            List list = this.this$0.f20817s;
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
            this.this$0.mo19562h().mo24695N(InterfaceC6335q0.a.C23650a.f20883a);
        } else {
            this.this$0.mo19562h().getApplyTranslations().invoke(translationProvider);
            this.this$0.mo19562h().mo24695N(InterfaceC6335q0.a.c.f20885a);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((LoginByPhoneConfirmViewModel$loadTranslations$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

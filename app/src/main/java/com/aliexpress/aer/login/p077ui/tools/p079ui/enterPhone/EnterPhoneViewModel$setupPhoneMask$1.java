package com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone;

import com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.InterfaceC6987q;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.tools.ui.enterPhone.EnterPhoneViewModel$setupPhoneMask$1", m58029f = "EnterPhoneViewModel.kt", m58030i = {}, m58031l = {104}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class EnterPhoneViewModel$setupPhoneMask$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ EnterPhoneViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterPhoneViewModel$setupPhoneMask$1(EnterPhoneViewModel enterPhoneViewModel, Continuation<? super EnterPhoneViewModel$setupPhoneMask$1> continuation) {
        super(2, continuation);
        this.this$0 = enterPhoneViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterPhoneViewModel$setupPhoneMask$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EnterPhoneViewModel enterPhoneViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            EnterPhoneViewModel enterPhoneViewModel2 = this.this$0;
            this.L$0 = enterPhoneViewModel2;
            this.label = 1;
            Object objM26651u0 = enterPhoneViewModel2.m26651u0(this);
            if (objM26651u0 == coroutine_suspended) {
                return coroutine_suspended;
            }
            enterPhoneViewModel = enterPhoneViewModel2;
            obj = objM26651u0;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            enterPhoneViewModel = (EnterPhoneViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        enterPhoneViewModel.f22002q = (List) obj;
        if (this.this$0.f22002q.isEmpty()) {
            this.this$0.mo19562h().mo26620m0(InterfaceC6987q.a.b.f22027a);
        } else {
            this.this$0.mo19562h().mo26616T1().invoke(this.this$0.f22002q);
            this.this$0.mo19562h().mo26620m0(InterfaceC6987q.a.C23658a.f22026a);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((EnterPhoneViewModel$setupPhoneMask$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

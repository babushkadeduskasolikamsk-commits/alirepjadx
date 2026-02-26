package com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhoneV2;

import com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhoneV2.InterfaceC7009i;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18369w0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.EnterPhoneV2ViewModel$setupPhoneMasks$1", m58029f = "EnterPhoneV2ViewModel.kt", m58030i = {}, m58031l = {79}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nEnterPhoneV2ViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterPhoneV2ViewModel.kt\ncom/aliexpress/aer/login/ui/tools/ui/enterPhoneV2/EnterPhoneV2ViewModel$setupPhoneMasks$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,214:1\n230#2,5:215\n230#2,5:220\n230#2,5:225\n*S KotlinDebug\n*F\n+ 1 EnterPhoneV2ViewModel.kt\ncom/aliexpress/aer/login/ui/tools/ui/enterPhoneV2/EnterPhoneV2ViewModel$setupPhoneMasks$1\n*L\n80#1:215,5\n82#1:220,5\n83#1:225,5\n*E\n"})
/* loaded from: classes4.dex */
public final class EnterPhoneV2ViewModel$setupPhoneMasks$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ EnterPhoneV2ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterPhoneV2ViewModel$setupPhoneMasks$1(EnterPhoneV2ViewModel enterPhoneV2ViewModel, Continuation<? super EnterPhoneV2ViewModel$setupPhoneMasks$1> continuation) {
        super(2, continuation);
        this.this$0 = enterPhoneV2ViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterPhoneV2ViewModel$setupPhoneMasks$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object value2;
        Object value3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC5757b interfaceC5757b = this.this$0.f22048f;
            this.label = 1;
            obj = interfaceC5757b.mo23222a(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        InterfaceC5757b.a aVar = (InterfaceC5757b.a) obj;
        if (Intrinsics.areEqual(aVar, InterfaceC5757b.a.C23631a.f19781a)) {
            InterfaceC18369w0 interfaceC18369w0 = this.this$0.f22051i;
            do {
                value3 = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value3, InterfaceC7009i.a.f22065a));
        } else {
            if (!(aVar instanceof InterfaceC5757b.a.b)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC18369w0 interfaceC18369w02 = this.this$0.f22053k;
            do {
                value = interfaceC18369w02.getValue();
            } while (!interfaceC18369w02.mo58754e(value, ((InterfaceC5757b.a.b) aVar).m23238a()));
            InterfaceC18369w0 interfaceC18369w03 = this.this$0.f22051i;
            do {
                value2 = interfaceC18369w03.getValue();
            } while (!interfaceC18369w03.mo58754e(value2, new InterfaceC7009i.c.a(null, null, 3, null)));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((EnterPhoneV2ViewModel$setupPhoneMasks$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

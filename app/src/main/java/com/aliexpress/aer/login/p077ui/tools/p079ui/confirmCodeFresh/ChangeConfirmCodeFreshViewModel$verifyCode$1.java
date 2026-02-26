package com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh;

import al.InterfaceC0248a;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.InterfaceC6842m;
import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import uk.InterfaceC22261f;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.ChangeConfirmCodeFreshViewModel$verifyCode$1", m58029f = "ChangeConfirmCodeFreshViewModel.kt", m58030i = {}, m58031l = {C16177c9.f47438O}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nChangeConfirmCodeFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChangeConfirmCodeFreshViewModel.kt\ncom/aliexpress/aer/login/ui/tools/ui/confirmCodeFresh/ChangeConfirmCodeFreshViewModel$verifyCode$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,93:1\n230#2,5:94\n*S KotlinDebug\n*F\n+ 1 ChangeConfirmCodeFreshViewModel.kt\ncom/aliexpress/aer/login/ui/tools/ui/confirmCodeFresh/ChangeConfirmCodeFreshViewModel$verifyCode$1\n*L\n41#1:94,5\n*E\n"})
/* loaded from: classes4.dex */
public final class ChangeConfirmCodeFreshViewModel$verifyCode$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ChangeConfirmCodeFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChangeConfirmCodeFreshViewModel$verifyCode$1(ChangeConfirmCodeFreshViewModel changeConfirmCodeFreshViewModel, Continuation<? super ChangeConfirmCodeFreshViewModel$verifyCode$1> continuation) {
        super(2, continuation);
        this.this$0 = changeConfirmCodeFreshViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChangeConfirmCodeFreshViewModel$verifyCode$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18369w0 interfaceC18369w0M26147Y = this.this$0.m26147Y();
            do {
                value = interfaceC18369w0M26147Y.getValue();
            } while (!interfaceC18369w0M26147Y.mo58754e(value, InterfaceC6842m.c.f21723a));
            InterfaceC0248a interfaceC0248a = this.this$0.f21691o;
            String strM26146X = this.this$0.m26146X();
            String strM26142T = this.this$0.m26142T();
            boolean zM26154f0 = this.this$0.m26154f0();
            this.label = 1;
            obj = interfaceC0248a.mo795a(zM26154f0, strM26146X, strM26142T, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        InterfaceC22261f.b bVar = (InterfaceC22261f.b) obj;
        if (bVar instanceof InterfaceC22261f.b.C23847b) {
            this.this$0.f21692p.mo15264d(this.this$0.m26154f0(), this.this$0.m26146X());
        } else if (bVar instanceof InterfaceC22261f.b.a.AbstractC23843a) {
            this.this$0.m26174o0((InterfaceC22261f.b.a.AbstractC23843a) bVar);
        } else if (bVar instanceof InterfaceC22261f.b.a.C23846b) {
            this.this$0.m26150b0(((InterfaceC22261f.b.a.C23846b) bVar).m70918a());
        } else {
            if (!(bVar instanceof InterfaceC22261f.b.a.c)) {
                throw new NoWhenBranchMatchedException();
            }
            this.this$0.m26150b0(((InterfaceC22261f.b.a.c) bVar).m70919a());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((ChangeConfirmCodeFreshViewModel$verifyCode$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

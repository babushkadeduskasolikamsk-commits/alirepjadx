package com.aliexpress.aer.change.p068ui.chooseVerificationMethod;

import com.aliexpress.aer.change.data.repositories.InterfaceC4634a;
import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.change.ui.chooseVerificationMethod.ChooseVerificationMethodViewModel$requestVerificationFlows$1", m58029f = "ChooseVerificationMethodViewModel.kt", m58030i = {}, m58031l = {53}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ChooseVerificationMethodViewModel$requestVerificationFlows$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ChooseVerificationMethodViewModel this$0;

    @Metadata(m57990d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m57991d2 = {"<anonymous>", ""}, m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
    @DebugMetadata(m58028c = "com.aliexpress.aer.change.ui.chooseVerificationMethod.ChooseVerificationMethodViewModel$requestVerificationFlows$1$1", m58029f = "ChooseVerificationMethodViewModel.kt", m58030i = {}, m58031l = {54}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.change.ui.chooseVerificationMethod.ChooseVerificationMethodViewModel$requestVerificationFlows$1$1 */
    public static final class C46571 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ChooseVerificationMethodViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C46571(ChooseVerificationMethodViewModel chooseVerificationMethodViewModel, Continuation<? super C46571> continuation) {
            super(1, continuation);
            this.this$0 = chooseVerificationMethodViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C46571(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC4634a interfaceC4634a = this.this$0.f16909i;
                this.label = 1;
                obj = interfaceC4634a.mo19478a(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            InterfaceC4634a.a aVar = (InterfaceC4634a.a) obj;
            if (aVar instanceof InterfaceC4634a.a.c) {
                this.this$0.m19564j0((InterfaceC4634a.a.c) aVar);
            } else if (aVar instanceof InterfaceC4634a.a.C23541a) {
                this.this$0.mo19562h().mo19545T(((InterfaceC4634a.a.C23541a) aVar).m19484a());
            } else {
                if (!(aVar instanceof InterfaceC4634a.a.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                InterfaceC4670l interfaceC4670lMo19562h = this.this$0.mo19562h();
                Exception excM19485a = ((InterfaceC4634a.a.b) aVar).m19485a();
                interfaceC4670lMo19562h.mo19545T(excM19485a != null ? excM19485a.getMessage() : null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C46571) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseVerificationMethodViewModel$requestVerificationFlows$1(ChooseVerificationMethodViewModel chooseVerificationMethodViewModel, Continuation<? super ChooseVerificationMethodViewModel$requestVerificationFlows$1> continuation) {
        super(2, continuation);
        this.this$0 = chooseVerificationMethodViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChooseVerificationMethodViewModel$requestVerificationFlows$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.mo19562h().mo19545T(null);
            ChooseVerificationMethodViewModel chooseVerificationMethodViewModel = this.this$0;
            C46571 c46571 = new C46571(chooseVerificationMethodViewModel, null);
            this.label = 1;
            if (LoadingViewKt.m21587e(chooseVerificationMethodViewModel, c46571, this) == coroutine_suspended) {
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
        return ((ChooseVerificationMethodViewModel$requestVerificationFlows$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

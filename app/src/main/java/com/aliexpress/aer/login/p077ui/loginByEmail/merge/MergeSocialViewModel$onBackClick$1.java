package com.aliexpress.aer.login.p077ui.loginByEmail.merge;

import com.aliexpress.aer.login.domain.ProcessUseCase;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByEmail.merge.MergeSocialViewModel$onBackClick$1", m58029f = "MergeSocialViewModel.kt", m58030i = {}, m58031l = {483}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MergeSocialViewModel$onBackClick$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ MergeSocialViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MergeSocialViewModel$onBackClick$1(MergeSocialViewModel mergeSocialViewModel, Continuation<? super MergeSocialViewModel$onBackClick$1> continuation) {
        super(2, continuation);
        this.this$0 = mergeSocialViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MergeSocialViewModel$onBackClick$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.f20264I.length() != 0) {
                this.this$0.mo19562h().getOnBack().invoke();
                return Unit.INSTANCE;
            }
            this.this$0.mo19562h().setLoading(true);
            ProcessUseCase processUseCaseM23545l0 = this.this$0.m23545l0();
            this.label = 1;
            obj = processUseCaseM23545l0.m23134y(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((ProcessUseCase.AbstractC5719a) obj) instanceof ProcessUseCase.AbstractC5719a.g) {
            this.this$0.mo19562h().getOnBack().invoke();
        } else {
            this.this$0.mo19562h().setLoading(false);
            this.this$0.mo19562h().getDisplayUndefinedError().invoke();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((MergeSocialViewModel$onBackClick$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

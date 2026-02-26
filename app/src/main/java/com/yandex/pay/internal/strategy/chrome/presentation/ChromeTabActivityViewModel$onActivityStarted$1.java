package com.yandex.pay.internal.strategy.chrome.presentation;

import com.yandex.pay.internal.strategy.chrome.presentation.InterfaceC13764b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel$onActivityStarted$1", m58029f = "ChromeTabActivityViewModel.kt", m58030i = {}, m58031l = {57}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ChromeTabActivityViewModel$onActivityStarted$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ChromeTabActivityViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChromeTabActivityViewModel$onActivityStarted$1(ChromeTabActivityViewModel chromeTabActivityViewModel, Continuation<? super ChromeTabActivityViewModel$onActivityStarted$1> continuation) {
        super(2, continuation);
        this.this$0 = chromeTabActivityViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChromeTabActivityViewModel$onActivityStarted$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC13764b interfaceC13764b = (InterfaceC13764b) this.this$0.f41024l.getValue();
            if (interfaceC13764b instanceof InterfaceC13764b.d) {
                this.this$0.m48919a0();
            } else if (interfaceC13764b instanceof InterfaceC13764b.c) {
                ChromeTabActivityViewModel chromeTabActivityViewModel = this.this$0;
                this.label = 1;
                if (chromeTabActivityViewModel.m48930l0(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (interfaceC13764b instanceof InterfaceC13764b.b) {
                this.this$0.m48928j0();
            } else if (!(interfaceC13764b instanceof InterfaceC13764b.a)) {
                throw new NoWhenBranchMatchedException();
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
        return ((ChromeTabActivityViewModel$onActivityStarted$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

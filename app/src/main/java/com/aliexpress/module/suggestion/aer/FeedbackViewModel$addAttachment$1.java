package com.aliexpress.module.suggestion.aer;

import androidx.view.C2141c0;
import io.appmetrica.analytics.impl.C16177c9;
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
@DebugMetadata(m58028c = "com.aliexpress.module.suggestion.aer.FeedbackViewModel$addAttachment$1", m58029f = "FeedbackViewModel.kt", m58030i = {}, m58031l = {C16177c9.f47434K}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class FeedbackViewModel$addAttachment$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $filePath;
    Object L$0;
    int label;
    final /* synthetic */ FeedbackViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackViewModel$addAttachment$1(FeedbackViewModel feedbackViewModel, String str, Continuation<? super FeedbackViewModel$addAttachment$1> continuation) {
        super(2, continuation);
        this.this$0 = feedbackViewModel;
        this.$filePath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedbackViewModel$addAttachment$1(this.this$0, this.$filePath, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C2141c0 c2141c0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            C2141c0 c2141c02 = this.this$0.f24899e;
            InterfaceC8095a interfaceC8095a = this.this$0.f24898d;
            String str = this.$filePath;
            this.L$0 = c2141c02;
            this.label = 1;
            Object objMo30372a = interfaceC8095a.mo30372a(str, this);
            if (objMo30372a == coroutine_suspended) {
                return coroutine_suspended;
            }
            c2141c0 = c2141c02;
            obj = objMo30372a;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2141c0 = (C2141c0) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        c2141c0.mo10283o(obj);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((FeedbackViewModel$addAttachment$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

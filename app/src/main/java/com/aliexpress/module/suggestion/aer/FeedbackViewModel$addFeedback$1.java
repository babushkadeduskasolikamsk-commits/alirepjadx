package com.aliexpress.module.suggestion.aer;

import android.content.Context;
import androidx.view.C2141c0;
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
@DebugMetadata(m58028c = "com.aliexpress.module.suggestion.aer.FeedbackViewModel$addFeedback$1", m58029f = "FeedbackViewModel.kt", m58030i = {}, m58031l = {23}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class FeedbackViewModel$addFeedback$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $email;
    final /* synthetic */ List<Integer> $imgIds;
    final /* synthetic */ String $suggestion;
    final /* synthetic */ String $suggestionType;
    Object L$0;
    int label;
    final /* synthetic */ FeedbackViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackViewModel$addFeedback$1(FeedbackViewModel feedbackViewModel, Context context, String str, String str2, String str3, List<Integer> list, Continuation<? super FeedbackViewModel$addFeedback$1> continuation) {
        super(2, continuation);
        this.this$0 = feedbackViewModel;
        this.$context = context;
        this.$suggestion = str;
        this.$suggestionType = str2;
        this.$email = str3;
        this.$imgIds = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedbackViewModel$addFeedback$1(this.this$0, this.$context, this.$suggestion, this.$suggestionType, this.$email, this.$imgIds, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C2141c0 c2141c0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            C2141c0 c2141c02 = this.this$0.f24900f;
            InterfaceC8095a interfaceC8095a = this.this$0.f24898d;
            Context context = this.$context;
            String str = this.$suggestion;
            String str2 = this.$suggestionType;
            String str3 = this.$email;
            List<Integer> list = this.$imgIds;
            this.L$0 = c2141c02;
            this.label = 1;
            Object objMo30373b = interfaceC8095a.mo30373b(context, str, str2, str3, list, this);
            if (objMo30373b == coroutine_suspended) {
                return coroutine_suspended;
            }
            c2141c0 = c2141c02;
            obj = objMo30373b;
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
        return ((FeedbackViewModel$addFeedback$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

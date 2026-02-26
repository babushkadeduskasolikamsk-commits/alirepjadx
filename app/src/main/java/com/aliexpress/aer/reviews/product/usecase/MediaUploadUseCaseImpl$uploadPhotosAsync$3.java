package com.aliexpress.aer.reviews.product.usecase;

import com.aliexpress.aer.reviews.product.usecase.InterfaceC7356a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18468s0;

@Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0000j\u0002`\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m57991d2 = {"Lkotlin/Pair;", "", "Lkotlinx/coroutines/s0;", "", "Lcom/aliexpress/aer/reviews/product/viewmodel/controller/MediaJob;", "it", "<anonymous>", "(Lkotlin/Pair;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadPhotosAsync$3", m58029f = "MediaUploadUseCaseImpl.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MediaUploadUseCaseImpl$uploadPhotosAsync$3 extends SuspendLambda implements Function2<Pair<? extends String, ? extends InterfaceC18468s0>, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<InterfaceC18468s0> $jobs;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MediaUploadUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaUploadUseCaseImpl$uploadPhotosAsync$3(List<InterfaceC18468s0> list, MediaUploadUseCaseImpl mediaUploadUseCaseImpl, Continuation<? super MediaUploadUseCaseImpl$uploadPhotosAsync$3> continuation) {
        super(2, continuation);
        this.$jobs = list;
        this.this$0 = mediaUploadUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MediaUploadUseCaseImpl$uploadPhotosAsync$3 mediaUploadUseCaseImpl$uploadPhotosAsync$3 = new MediaUploadUseCaseImpl$uploadPhotosAsync$3(this.$jobs, this.this$0, continuation);
        mediaUploadUseCaseImpl$uploadPhotosAsync$3.L$0 = obj;
        return mediaUploadUseCaseImpl$uploadPhotosAsync$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Pair<? extends String, ? extends InterfaceC18468s0> pair, Continuation<? super Unit> continuation) {
        return invoke2((Pair<String, ? extends InterfaceC18468s0>) pair, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Pair pair = (Pair) this.L$0;
        this.$jobs.add(pair.getSecond());
        this.this$0.m27889f().invoke(new InterfaceC7356a.g.h(pair));
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Pair<String, ? extends InterfaceC18468s0> pair, Continuation<? super Unit> continuation) {
        return ((MediaUploadUseCaseImpl$uploadPhotosAsync$3) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

package com.aliexpress.aer.search.image.result;

import android.graphics.RectF;
import com.aliexpress.aer.search.image.crop.CropOverlay;
import com.aliexpress.aer.search.image.mixer.events.BaseResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.search.image.result.SearchByPhotoResultsActivity$onUploadImageResult$2$1", m58029f = "SearchByPhotoResultsActivity.kt", m58030i = {}, m58031l = {240}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class SearchByPhotoResultsActivity$onUploadImageResult$2$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseResponse $result;
    final /* synthetic */ CropOverlay $this_with;
    int label;
    final /* synthetic */ SearchByPhotoResultsActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchByPhotoResultsActivity$onUploadImageResult$2$1(SearchByPhotoResultsActivity searchByPhotoResultsActivity, CropOverlay cropOverlay, BaseResponse baseResponse, Continuation<? super SearchByPhotoResultsActivity$onUploadImageResult$2$1> continuation) {
        super(2, continuation);
        this.this$0 = searchByPhotoResultsActivity;
        this.$this_with = cropOverlay;
        this.$result = baseResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchByPhotoResultsActivity$onUploadImageResult$2$1(this.this$0, this.$this_with, this.$result, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.m58190b(50L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        float width = this.this$0.m28277C2().f53154f.getWidth();
        Intrinsics.checkNotNull(this.this$0.currentBitmap);
        float width2 = (width - (r0.getWidth() * this.this$0.m28280F2())) / 2;
        this.$this_with.m28205a(new RectF((this.$result.getData().getPictureRegion().getTopLeftX() * this.this$0.m28280F2()) + width2, this.$result.getData().getPictureRegion().getTopLeftY() * this.this$0.m28280F2(), (this.$result.getData().getPictureRegion().getBottomRightX() * this.this$0.m28280F2()) + width2, this.$result.getData().getPictureRegion().getBottomRightY() * this.this$0.m28280F2()));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((SearchByPhotoResultsActivity$onUploadImageResult$2$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

package com.aliexpress.aer.module.reviews.gallery.p080ui;

import androidx.paging.C2359g0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18294d;
import tl.C21895c;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.module.reviews.gallery.ui.ReviewsGalleryFragment$onViewCreated$1$3", m58029f = "ReviewsGalleryFragment.kt", m58030i = {}, m58031l = {371}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ReviewsGalleryFragment$onViewCreated$1$3 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ReviewsGalleryFragment this$0;

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m57991d2 = {"Landroidx/paging/g0;", "Lcom/aliexpress/aer/module/reviews/gallery/ui/model/GalleryItem;", "it", "", "<anonymous>", "(Landroidx/paging/g0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.module.reviews.gallery.ui.ReviewsGalleryFragment$onViewCreated$1$3$1", m58029f = "ReviewsGalleryFragment.kt", m58030i = {}, m58031l = {372}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.ReviewsGalleryFragment$onViewCreated$1$3$1 */
    public static final class C70681 extends SuspendLambda implements Function2<C2359g0, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ReviewsGalleryFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C70681(ReviewsGalleryFragment reviewsGalleryFragment, Continuation<? super C70681> continuation) {
            super(2, continuation);
            this.this$0 = reviewsGalleryFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C70681 c70681 = new C70681(this.this$0, continuation);
            c70681.L$0 = obj;
            return c70681;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C2359g0 c2359g0, Continuation<? super Unit> continuation) {
            return ((C70681) create(c2359g0, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                C2359g0 c2359g0 = (C2359g0) this.L$0;
                C21895c c21895cM27003b6 = this.this$0.m27003b6();
                this.label = 1;
                if (c21895cM27003b6.m11120O(c2359g0, this) == coroutine_suspended) {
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
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReviewsGalleryFragment$onViewCreated$1$3(ReviewsGalleryFragment reviewsGalleryFragment, Continuation<? super ReviewsGalleryFragment$onViewCreated$1$3> continuation) {
        super(2, continuation);
        this.this$0 = reviewsGalleryFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReviewsGalleryFragment$onViewCreated$1$3(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18294d interfaceC18294dM27175T = this.this$0.m27006f6().m27175T();
            C70681 c70681 = new C70681(this.this$0, null);
            this.label = 1;
            if (AbstractC18300f.m58827n(interfaceC18294dM27175T, c70681, this) == coroutine_suspended) {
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
        return ((ReviewsGalleryFragment$onViewCreated$1$3) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

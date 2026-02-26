package com.aliexpress.aer.reviews.delivery.p082ui;

import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.reviews.delivery.data.pojo.GetDeliveryReviewConfigResponse;
import com.aliexpress.aer.reviews.delivery.presentation.viewmodel.InterfaceC7190a;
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
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import p649uj.AbstractC22255g;
import p680vm.C22545a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.delivery.ui.DeliveryReviewCreateFragment$subscribeForConfigEvents$1$1", m58029f = "DeliveryReviewCreateFragment.kt", m58030i = {}, m58031l = {143}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class DeliveryReviewCreateFragment$subscribeForConfigEvents$1$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ C22545a $this_with;
    int label;
    final /* synthetic */ DeliveryReviewCreateFragment this$0;

    /* renamed from: com.aliexpress.aer.reviews.delivery.ui.DeliveryReviewCreateFragment$subscribeForConfigEvents$1$1$a */
    public static final class C7202a implements InterfaceC18297e {

        /* renamed from: a */
        public final /* synthetic */ C22545a f22645a;

        /* renamed from: b */
        public final /* synthetic */ DeliveryReviewCreateFragment f22646b;

        public C7202a(C22545a c22545a, DeliveryReviewCreateFragment deliveryReviewCreateFragment) {
            this.f22645a = c22545a;
            this.f22646b = deliveryReviewCreateFragment;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(InterfaceC7190a interfaceC7190a, Continuation continuation) {
            if (Intrinsics.areEqual(interfaceC7190a, InterfaceC7190a.a.f22613a)) {
                ConstraintLayout appBarContainer = this.f22645a.f67022b.f67057b;
                Intrinsics.checkNotNullExpressionValue(appBarContainer, "appBarContainer");
                AbstractC22255g.m70901a(appBarContainer);
                ScrollView reviewScrollview = this.f22645a.f67028h;
                Intrinsics.checkNotNullExpressionValue(reviewScrollview, "reviewScrollview");
                AbstractC22255g.m70901a(reviewScrollview);
                FrameLayout sendReviewButtonLayout = this.f22645a.f67030j;
                Intrinsics.checkNotNullExpressionValue(sendReviewButtonLayout, "sendReviewButtonLayout");
                AbstractC22255g.m70901a(sendReviewButtonLayout);
            } else if (Intrinsics.areEqual(interfaceC7190a, InterfaceC7190a.b.f22614a)) {
                ConstraintLayout appBarContainer2 = this.f22645a.f67022b.f67057b;
                Intrinsics.checkNotNullExpressionValue(appBarContainer2, "appBarContainer");
                AbstractC22255g.m70901a(appBarContainer2);
                ScrollView reviewScrollview2 = this.f22645a.f67028h;
                Intrinsics.checkNotNullExpressionValue(reviewScrollview2, "reviewScrollview");
                AbstractC22255g.m70901a(reviewScrollview2);
                FrameLayout sendReviewButtonLayout2 = this.f22645a.f67030j;
                Intrinsics.checkNotNullExpressionValue(sendReviewButtonLayout2, "sendReviewButtonLayout");
                AbstractC22255g.m70901a(sendReviewButtonLayout2);
            } else {
                if (!(interfaceC7190a instanceof InterfaceC7190a.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                GetDeliveryReviewConfigResponse getDeliveryReviewConfigResponseM27424a = ((InterfaceC7190a.c) interfaceC7190a).m27424a();
                this.f22646b.m27479T5(getDeliveryReviewConfigResponseM27424a.getStaticText());
                this.f22645a.f67023c.m27553v(getDeliveryReviewConfigResponseM27424a.getTextLimit(), getDeliveryReviewConfigResponseM27424a.getStaticText().getTextLimitExceededError());
                ConstraintLayout appBarContainer3 = this.f22645a.f67022b.f67057b;
                Intrinsics.checkNotNullExpressionValue(appBarContainer3, "appBarContainer");
                AbstractC22255g.m70904d(appBarContainer3);
                this.f22645a.f67022b.f67058c.setText(getDeliveryReviewConfigResponseM27424a.getDeliveryDate());
                ScrollView reviewScrollview3 = this.f22645a.f67028h;
                Intrinsics.checkNotNullExpressionValue(reviewScrollview3, "reviewScrollview");
                AbstractC22255g.m70904d(reviewScrollview3);
                FrameLayout sendReviewButtonLayout3 = this.f22645a.f67030j;
                Intrinsics.checkNotNullExpressionValue(sendReviewButtonLayout3, "sendReviewButtonLayout");
                AbstractC22255g.m70904d(sendReviewButtonLayout3);
                this.f22646b.getAnalytics().m27427P(getDeliveryReviewConfigResponseM27424a.getTrackInfo());
                this.f22646b.getAnalytics().m27428Q();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeliveryReviewCreateFragment$subscribeForConfigEvents$1$1(DeliveryReviewCreateFragment deliveryReviewCreateFragment, C22545a c22545a, Continuation<? super DeliveryReviewCreateFragment$subscribeForConfigEvents$1$1> continuation) {
        super(2, continuation);
        this.this$0 = deliveryReviewCreateFragment;
        this.$this_with = c22545a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeliveryReviewCreateFragment$subscribeForConfigEvents$1$1(this.this$0, this.$this_with, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18294d interfaceC18294dM27413Z = this.this$0.m27477R5().m27413Z();
            C7202a c7202a = new C7202a(this.$this_with, this.this$0);
            this.label = 1;
            if (interfaceC18294dM27413Z.mo7947a(c7202a, this) == coroutine_suspended) {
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
        return ((DeliveryReviewCreateFragment$subscribeForConfigEvents$1$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

package com.aliexpress.aer.reviews.delivery.p082ui;

import androidx.fragment.app.Fragment;
import com.aliexpress.aer.reviews.delivery.presentation.viewmodel.InterfaceC7190a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import p649uj.AbstractC22255g;
import p651um.AbstractC22266d;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.delivery.ui.DeliveryReviewCreateLoaderFragment$subscribeForConfigEvents$1", m58029f = "DeliveryReviewCreateLoaderFragment.kt", m58030i = {}, m58031l = {64}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class DeliveryReviewCreateLoaderFragment$subscribeForConfigEvents$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DeliveryReviewCreateLoaderFragment this$0;

    /* renamed from: com.aliexpress.aer.reviews.delivery.ui.DeliveryReviewCreateLoaderFragment$subscribeForConfigEvents$1$a */
    public static final class C7211a implements InterfaceC18297e {

        /* renamed from: a */
        public final /* synthetic */ DeliveryReviewCreateLoaderFragment f22655a;

        public C7211a(DeliveryReviewCreateLoaderFragment deliveryReviewCreateLoaderFragment) {
            this.f22655a = deliveryReviewCreateLoaderFragment;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(InterfaceC7190a interfaceC7190a, Continuation continuation) {
            if (Intrinsics.areEqual(interfaceC7190a, InterfaceC7190a.a.f22613a)) {
                AbstractC22255g.m70901a(this.f22655a.m27507Y4());
                AbstractC22255g.m70904d(this.f22655a.m27508Z4());
            } else if (Intrinsics.areEqual(interfaceC7190a, InterfaceC7190a.b.f22614a)) {
                AbstractC22255g.m70904d(this.f22655a.m27507Y4());
                AbstractC22255g.m70901a(this.f22655a.m27508Z4());
            } else {
                if (!(interfaceC7190a instanceof InterfaceC7190a.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                AbstractC22255g.m70901a(this.f22655a.m27508Z4());
                AbstractC22255g.m70901a(this.f22655a.m27507Y4());
                Fragment fragmentM27484a = DeliveryReviewCreateFragment.INSTANCE.m27484a(String.valueOf(this.f22655a.m27499b5()), this.f22655a.m27509c5(), this.f22655a.m27498a5());
                this.f22655a.m27511j5();
                Boxing.boxInt(this.f22655a.m9591i2().m9794r().m10024p(AbstractC22266d.f66073n, fragmentM27484a).mo9920i());
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeliveryReviewCreateLoaderFragment$subscribeForConfigEvents$1(DeliveryReviewCreateLoaderFragment deliveryReviewCreateLoaderFragment, Continuation<? super DeliveryReviewCreateLoaderFragment$subscribeForConfigEvents$1> continuation) {
        super(2, continuation);
        this.this$0 = deliveryReviewCreateLoaderFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeliveryReviewCreateLoaderFragment$subscribeForConfigEvents$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18294d interfaceC18294dM27413Z = this.this$0.m27500d5().m27413Z();
            C7211a c7211a = new C7211a(this.this$0);
            this.label = 1;
            if (interfaceC18294dM27413Z.mo7947a(c7211a, this) == coroutine_suspended) {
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
        return ((DeliveryReviewCreateLoaderFragment$subscribeForConfigEvents$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

package com.aliexpress.aer.reviews.delivery.p082ui;

import androidx.fragment.app.FragmentActivity;
import com.aliexpress.aer.reviews.delivery.presentation.viewmodel.InterfaceC7194e;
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

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.delivery.ui.DeliveryReviewCreateFragment$subscribeForUIEvents$1", m58029f = "DeliveryReviewCreateFragment.kt", m58030i = {}, m58031l = {107}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class DeliveryReviewCreateFragment$subscribeForUIEvents$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DeliveryReviewCreateFragment this$0;

    /* renamed from: com.aliexpress.aer.reviews.delivery.ui.DeliveryReviewCreateFragment$subscribeForUIEvents$1$a */
    public static final class C7203a implements InterfaceC18297e {

        /* renamed from: a */
        public final /* synthetic */ DeliveryReviewCreateFragment f22647a;

        public C7203a(DeliveryReviewCreateFragment deliveryReviewCreateFragment) {
            this.f22647a = deliveryReviewCreateFragment;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(InterfaceC7194e interfaceC7194e, Continuation continuation) {
            if (Intrinsics.areEqual(interfaceC7194e, InterfaceC7194e.d.f22633a)) {
                this.f22647a.m27467B5();
            } else if (Intrinsics.areEqual(interfaceC7194e, InterfaceC7194e.e.f22634a)) {
                this.f22647a.m27469D5();
            } else if (interfaceC7194e instanceof InterfaceC7194e.c) {
                this.f22647a.m27478S5((InterfaceC7194e.c) interfaceC7194e);
            } else if (interfaceC7194e instanceof InterfaceC7194e.a) {
                this.f22647a.navigator.m27855u((InterfaceC7194e.a) interfaceC7194e);
            } else {
                if (!Intrinsics.areEqual(interfaceC7194e, InterfaceC7194e.b.f22623a)) {
                    throw new NoWhenBranchMatchedException();
                }
                FragmentActivity fragmentActivityM9576d2 = this.f22647a.m9576d2();
                if (fragmentActivityM9576d2 != null) {
                    fragmentActivityM9576d2.onBackPressed();
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeliveryReviewCreateFragment$subscribeForUIEvents$1(DeliveryReviewCreateFragment deliveryReviewCreateFragment, Continuation<? super DeliveryReviewCreateFragment$subscribeForUIEvents$1> continuation) {
        super(2, continuation);
        this.this$0 = deliveryReviewCreateFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeliveryReviewCreateFragment$subscribeForUIEvents$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18294d interfaceC18294dM27414a0 = this.this$0.m27477R5().m27414a0();
            C7203a c7203a = new C7203a(this.this$0);
            this.label = 1;
            if (interfaceC18294dM27414a0.mo7947a(c7203a, this) == coroutine_suspended) {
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
        return ((DeliveryReviewCreateFragment$subscribeForUIEvents$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

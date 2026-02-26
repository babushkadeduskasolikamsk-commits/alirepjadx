package com.aliexpress.aer.reviews.product.p084ui;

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
import p193en.InterfaceC14274a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.product.ui.ReviewCreateFragment$subscribeForEffects$1", m58029f = "ReviewCreateFragment.kt", m58030i = {}, m58031l = {262}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ReviewCreateFragment$subscribeForEffects$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ReviewCreateFragment this$0;

    /* renamed from: com.aliexpress.aer.reviews.product.ui.ReviewCreateFragment$subscribeForEffects$1$a */
    public static final class C7286a implements InterfaceC18297e {

        /* renamed from: a */
        public final /* synthetic */ ReviewCreateFragment f22804a;

        public C7286a(ReviewCreateFragment reviewCreateFragment) {
            this.f22804a = reviewCreateFragment;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(InterfaceC14274a interfaceC14274a, Continuation continuation) {
            if (interfaceC14274a instanceof InterfaceC14274a.g) {
                this.f22804a.m27738f6((InterfaceC14274a.g) interfaceC14274a);
                Unit unit = Unit.INSTANCE;
            } else if (Intrinsics.areEqual(interfaceC14274a, InterfaceC14274a.b.f42131a)) {
                this.f22804a.navigator.m27853s();
            } else if (Intrinsics.areEqual(interfaceC14274a, InterfaceC14274a.d.f42136a)) {
                this.f22804a.navigator.m27859y();
            } else if (interfaceC14274a instanceof InterfaceC14274a.h) {
                C7315i0.m27832C(this.f22804a.navigator, ((InterfaceC14274a.h) interfaceC14274a).m50393a(), false, 2, null);
            } else if (interfaceC14274a instanceof InterfaceC14274a.i) {
                this.f22804a.navigator.m27838B(((InterfaceC14274a.i) interfaceC14274a).m50394a(), true);
            } else if (interfaceC14274a instanceof InterfaceC14274a.j) {
                C7315i0.m27832C(this.f22804a.navigator, ((InterfaceC14274a.j) interfaceC14274a).m50395a(), false, 2, null);
            } else if (interfaceC14274a instanceof InterfaceC14274a.k) {
                C7315i0.m27832C(this.f22804a.navigator, ((InterfaceC14274a.k) interfaceC14274a).m50396a(), false, 2, null);
            } else if (Intrinsics.areEqual(interfaceC14274a, InterfaceC14274a.a.f42130a)) {
                this.f22804a.navigator.m27839c();
                Unit unit2 = Unit.INSTANCE;
            } else if (interfaceC14274a instanceof InterfaceC14274a.f) {
                this.f22804a.navigator.m27860z((InterfaceC14274a.f) interfaceC14274a);
                Unit unit3 = Unit.INSTANCE;
            } else if (interfaceC14274a instanceof InterfaceC14274a.c) {
                this.f22804a.navigator.m27856v((InterfaceC14274a.c) interfaceC14274a);
                Unit unit4 = Unit.INSTANCE;
            } else {
                if (!(interfaceC14274a instanceof InterfaceC14274a.e)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.f22804a.navigator.m27857w((InterfaceC14274a.e) interfaceC14274a);
                Unit unit5 = Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReviewCreateFragment$subscribeForEffects$1(ReviewCreateFragment reviewCreateFragment, Continuation<? super ReviewCreateFragment$subscribeForEffects$1> continuation) {
        super(2, continuation);
        this.this$0 = reviewCreateFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReviewCreateFragment$subscribeForEffects$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18294d interfaceC18294dM27941p0 = this.this$0.m27737e6().m27941p0();
            C7286a c7286a = new C7286a(this.this$0);
            this.label = 1;
            if (interfaceC18294dM27941p0.mo7947a(c7286a, this) == coroutine_suspended) {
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
        return ((ReviewCreateFragment$subscribeForEffects$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

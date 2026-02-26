package com.aliexpress.aer.reviews.list.p083ui;

import androidx.fragment.app.FragmentActivity;
import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18297e;
import kotlinx.coroutines.flow.InterfaceC18367v0;
import p364kf.C17759a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.list.ui.ReviewsListFragment$onViewCreated$1", m58029f = "ReviewsListFragment.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_PACKAGE_EXCEPTION_ERROR}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ReviewsListFragment$onViewCreated$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ReviewsListFragment this$0;

    /* renamed from: com.aliexpress.aer.reviews.list.ui.ReviewsListFragment$onViewCreated$1$a */
    public static final class C7260a implements InterfaceC18297e {

        /* renamed from: a */
        public final /* synthetic */ ReviewsListFragment f22739a;

        public C7260a(ReviewsListFragment reviewsListFragment) {
            this.f22739a = reviewsListFragment;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(Unit unit, Continuation continuation) {
            if (!C17759a.m57808F0()) {
                FragmentActivity fragmentActivityM9576d2 = this.f22739a.m9576d2();
                if (fragmentActivityM9576d2 != null) {
                    fragmentActivityM9576d2.finish();
                }
            } else if (!this.f22739a.mo20627C0().mo21004m()) {
                this.f22739a.mo20627C0().mo21005n();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReviewsListFragment$onViewCreated$1(ReviewsListFragment reviewsListFragment, Continuation<? super ReviewsListFragment$onViewCreated$1> continuation) {
        super(2, continuation);
        this.this$0 = reviewsListFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReviewsListFragment$onViewCreated$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18367v0 interfaceC18367v0M20560n1 = this.this$0.m27598w5().m20560n1();
            C7260a c7260a = new C7260a(this.this$0);
            this.label = 1;
            if (interfaceC18367v0M20560n1.mo7947a(c7260a, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((ReviewsListFragment$onViewCreated$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

package com.aliexpress.aer.inappupdate;

import androidx.fragment.app.FragmentManager;
import com.aliexpress.aer.inappupdate.data.Update;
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
import kotlinx.coroutines.InterfaceC18514w;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.inappupdate.AppUpdateOnBoardingStepOldNav$start$1", m58029f = "AppUpdateOnBoardingStepOldNav.kt", m58030i = {}, m58031l = {58}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class AppUpdateOnBoardingStepOldNav$start$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AppUpdateOnBoardingStepOldNav this$0;

    /* renamed from: com.aliexpress.aer.inappupdate.AppUpdateOnBoardingStepOldNav$start$1$a */
    /* loaded from: classes4.dex */
    public /* synthetic */ class C5545a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f18976a;

        static {
            int[] iArr = new int[Update.values().length];
            try {
                iArr[Update.FORCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Update.SOFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f18976a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppUpdateOnBoardingStepOldNav$start$1(AppUpdateOnBoardingStepOldNav appUpdateOnBoardingStepOldNav, Continuation<? super AppUpdateOnBoardingStepOldNav$start$1> continuation) {
        super(2, continuation);
        this.this$0 = appUpdateOnBoardingStepOldNav;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppUpdateOnBoardingStepOldNav$start$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18514w interfaceC18514w = this.this$0.f18975f;
            this.label = 1;
            obj = interfaceC18514w.mo59218k(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Update update = (Update) obj;
        int i12 = update == null ? -1 : C5545a.f18976a[update.ordinal()];
        if (i12 == -1) {
            this.this$0.mo22134c(false);
        } else if (i12 == 1) {
            AppUpdateOnBoardingStepOldNav appUpdateOnBoardingStepOldNav = this.this$0;
            FragmentManager fragmentManagerM9661l1 = appUpdateOnBoardingStepOldNav.f18973d.m9661l1();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9661l1, "getSupportFragmentManager(...)");
            appUpdateOnBoardingStepOldNav.m22342p(fragmentManagerM9661l1);
        } else {
            if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            AppUpdateOnBoardingStepOldNav appUpdateOnBoardingStepOldNav2 = this.this$0;
            FragmentManager fragmentManagerM9661l12 = appUpdateOnBoardingStepOldNav2.f18973d.m9661l1();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9661l12, "getSupportFragmentManager(...)");
            appUpdateOnBoardingStepOldNav2.m22343q(fragmentManagerM9661l12);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((AppUpdateOnBoardingStepOldNav$start$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

package com.aliexpress.aer.inappupdate;

import com.aliexpress.aer.inappupdate.data.Update;
import com.aliexpress.aer.inappupdate.data.Version;
import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18514w;
import org.jetbrains.kotlin.konan.util.DependencyDownloader;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.inappupdate.AppUpdateOnBoardingStepOldNav$prepare$1", m58029f = "AppUpdateOnBoardingStepOldNav.kt", m58030i = {}, m58031l = {C16177c9.f47438O}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class AppUpdateOnBoardingStepOldNav$prepare$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $currentAppVersion;
    int label;
    final /* synthetic */ AppUpdateOnBoardingStepOldNav this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppUpdateOnBoardingStepOldNav$prepare$1(AppUpdateOnBoardingStepOldNav appUpdateOnBoardingStepOldNav, int i11, Continuation<? super AppUpdateOnBoardingStepOldNav$prepare$1> continuation) {
        super(2, continuation);
        this.this$0 = appUpdateOnBoardingStepOldNav;
        this.$currentAppVersion = i11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppUpdateOnBoardingStepOldNav$prepare$1(this.this$0, this.$currentAppVersion, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.m58190b(DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Version versionM22340n = this.this$0.m22340n();
        InterfaceC18514w interfaceC18514w = this.this$0.f18975f;
        Update update = null;
        if (versionM22340n != null) {
            if (this.$currentAppVersion < versionM22340n.getRequired()) {
                update = Update.FORCE;
            } else if (this.$currentAppVersion < versionM22340n.getRecommended()) {
                update = Update.SOFT;
            }
        }
        interfaceC18514w.mo59406I(update);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((AppUpdateOnBoardingStepOldNav$prepare$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

package com.aliexpress.aer.inappupdate.dialog;

import com.aliexpress.aer.inappupdate.AbstractC5572e;
import com.aliexpress.aer.inappupdate.dialog.AbstractC5571k;
import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.inappupdate.dialog.AppForceUpdateFragment$onViewCreated$1", m58029f = "AppForceUpdateFragment.kt", m58030i = {}, m58031l = {C16177c9.f47436M}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class AppForceUpdateFragment$onViewCreated$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AppForceUpdateFragment this$0;

    /* renamed from: com.aliexpress.aer.inappupdate.dialog.AppForceUpdateFragment$onViewCreated$1$a */
    public static final class C5555a implements InterfaceC18297e {

        /* renamed from: a */
        public final /* synthetic */ AppForceUpdateFragment f18993a;

        public C5555a(AppForceUpdateFragment appForceUpdateFragment) {
            this.f18993a = appForceUpdateFragment;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC5571k abstractC5571k, Continuation continuation) {
            if (abstractC5571k instanceof AbstractC5571k.c) {
                AppForceUpdateFragment appForceUpdateFragment = this.f18993a;
                AbstractC5572e.m22410c(appForceUpdateFragment, (AbstractC5571k.c) abstractC5571k, appForceUpdateFragment.m22371U4());
            } else {
                if (!(abstractC5571k instanceof AbstractC5571k.a) && !(abstractC5571k instanceof AbstractC5571k.b) && !(abstractC5571k instanceof AbstractC5571k.d)) {
                    throw new NoWhenBranchMatchedException();
                }
                AbstractC5572e.m22409b(this.f18993a, (InterfaceC5570j) abstractC5571k);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppForceUpdateFragment$onViewCreated$1(AppForceUpdateFragment appForceUpdateFragment, Continuation<? super AppForceUpdateFragment$onViewCreated$1> continuation) {
        super(2, continuation);
        this.this$0 = appForceUpdateFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppForceUpdateFragment$onViewCreated$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18294d interfaceC18294dM22401U = this.this$0.m22372W4().m22401U();
            C5555a c5555a = new C5555a(this.this$0);
            this.label = 1;
            if (interfaceC18294dM22401U.mo7947a(c5555a, this) == coroutine_suspended) {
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
        return ((AppForceUpdateFragment$onViewCreated$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

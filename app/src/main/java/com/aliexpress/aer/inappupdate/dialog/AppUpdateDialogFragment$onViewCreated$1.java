package com.aliexpress.aer.inappupdate.dialog;

import com.aliexpress.aer.inappupdate.AbstractC5572e;
import com.aliexpress.aer.inappupdate.dialog.AbstractC5571k;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogFragment$onViewCreated$1", m58029f = "AppUpdateDialogFragment.kt", m58030i = {}, m58031l = {51}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class AppUpdateDialogFragment$onViewCreated$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AppUpdateDialogFragment this$0;

    /* renamed from: com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogFragment$onViewCreated$1$a */
    public static final class C5557a implements InterfaceC18297e {

        /* renamed from: a */
        public final /* synthetic */ AppUpdateDialogFragment f18998a;

        public C5557a(AppUpdateDialogFragment appUpdateDialogFragment) {
            this.f18998a = appUpdateDialogFragment;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC5571k abstractC5571k, Continuation continuation) {
            if (abstractC5571k instanceof AbstractC5571k.c) {
                AppUpdateDialogFragment appUpdateDialogFragment = this.f18998a;
                AbstractC5572e.m22410c(appUpdateDialogFragment, (AbstractC5571k.c) abstractC5571k, appUpdateDialogFragment.m22392r5());
            } else {
                if (!(abstractC5571k instanceof AbstractC5571k.a) && !(abstractC5571k instanceof AbstractC5571k.b) && !(abstractC5571k instanceof AbstractC5571k.d)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.f18998a.m22394t5((InterfaceC5570j) abstractC5571k);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppUpdateDialogFragment$onViewCreated$1(AppUpdateDialogFragment appUpdateDialogFragment, Continuation<? super AppUpdateDialogFragment$onViewCreated$1> continuation) {
        super(2, continuation);
        this.this$0 = appUpdateDialogFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppUpdateDialogFragment$onViewCreated$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18294d interfaceC18294dM22401U = this.this$0.m22393s5().m22401U();
            C5557a c5557a = new C5557a(this.this$0);
            this.label = 1;
            if (interfaceC18294dM22401U.mo7947a(c5557a, this) == coroutine_suspended) {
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
        return ((AppUpdateDialogFragment$onViewCreated$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

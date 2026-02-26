package com.aliexpress.aer.webview.presentation.fragment;

import com.aliexpress.aer.webview.presentation.fragment.InterfaceC7582a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;
import p194eo.InterfaceC14277b;
import p194eo.InterfaceC14278c;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Leo/c;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Leo/c;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel$onGetContactsEventHandler$2", m58029f = "AerInAppBrowserViewModel.kt", m58030i = {}, m58031l = {551}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class AerInAppBrowserViewModel$onGetContactsEventHandler$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super InterfaceC14278c>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ AerInAppBrowserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerInAppBrowserViewModel$onGetContactsEventHandler$2(AerInAppBrowserViewModel aerInAppBrowserViewModel, Continuation<? super AerInAppBrowserViewModel$onGetContactsEventHandler$2> continuation) {
        super(2, continuation);
        this.this$0 = aerInAppBrowserViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AerInAppBrowserViewModel$onGetContactsEventHandler$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            AerInAppBrowserViewModel aerInAppBrowserViewModel = this.this$0;
            this.L$0 = aerInAppBrowserViewModel;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
            aerInAppBrowserViewModel.m28823F0().mo58426f(new InterfaceC7582a.q(safeContinuation));
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        InterfaceC14277b interfaceC14277b = (InterfaceC14277b) obj;
        if (Intrinsics.areEqual(interfaceC14277b, InterfaceC14277b.a.f42183a)) {
            return InterfaceC14278c.b.f42187a;
        }
        if (Intrinsics.areEqual(interfaceC14277b, InterfaceC14277b.b.f42184a)) {
            return InterfaceC14278c.a.f42186a;
        }
        if (Intrinsics.areEqual(interfaceC14277b, InterfaceC14277b.c.f42185a)) {
            return this.this$0.f23510w.m55701a();
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super InterfaceC14278c> continuation) {
        return ((AerInAppBrowserViewModel$onGetContactsEventHandler$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

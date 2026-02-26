package com.aliexpress.aer.webview.presentation.fragment;

import android.view.View;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import androidx.view.RepeatOnLifecycleKt;
import com.aliexpress.aer.webview.domain.usecase.AerWebViewParameters;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import kotlin.Metadata;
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
import p462oi.AbstractC19674a;
import p754xq.C23030d;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V", "com/aliexpress/aer/webview/presentation/utils/CoroutineExtensionsKt$collect$1"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserFragment$observeState$$inlined$collect$default$1", m58029f = "AerInAppBrowserFragment.kt", m58030i = {}, m58031l = {18}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class AerInAppBrowserFragment$observeState$$inlined$collect$default$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC2178v $lifecycleOwner;
    final /* synthetic */ Lifecycle.State $lifecycleState;
    final /* synthetic */ InterfaceC18294d $this_collect;
    int label;
    final /* synthetic */ AerInAppBrowserFragment this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V", "com/aliexpress/aer/webview/presentation/utils/CoroutineExtensionsKt$collect$1$1"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserFragment$observeState$$inlined$collect$default$1$1", m58029f = "AerInAppBrowserFragment.kt", m58030i = {}, m58031l = {19}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserFragment$observeState$$inlined$collect$default$1$1 */
    public static final class C75701 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC18294d $this_collect;
        int label;
        final /* synthetic */ AerInAppBrowserFragment this$0;

        /* renamed from: com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserFragment$observeState$$inlined$collect$default$1$1$a */
        public static final class a implements InterfaceC18297e {

            /* renamed from: a */
            public final /* synthetic */ AerInAppBrowserFragment f23479a;

            public a(AerInAppBrowserFragment aerInAppBrowserFragment) {
                this.f23479a = aerInAppBrowserFragment;
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            public final Object emit(Object obj, Continuation continuation) {
                C7606y c7606y = (C7606y) obj;
                LinearProgressIndicator loadingIndicator = this.f23479a.m28755q6().f12025i;
                Intrinsics.checkNotNullExpressionValue(loadingIndicator, "loadingIndicator");
                loadingIndicator.setVisibility(c7606y.m28900d().m50414a() ? 0 : 8);
                if (!c7606y.m28900d().m50414a()) {
                    AerInAppBrowserFragment aerInAppBrowserFragment = this.f23479a;
                    String str = aerInAppBrowserFragment.currentUrl;
                    C23030d.m72944c(aerInAppBrowserFragment, str != null ? AbstractC19674a.m62812b(str) : null);
                }
                if (c7606y.m28899c() == null) {
                    this.f23479a.m28766y6();
                } else {
                    this.f23479a.m28743k7(c7606y.m28899c());
                }
                View emptyStub = this.f23479a.m28755q6().f12024h;
                Intrinsics.checkNotNullExpressionValue(emptyStub, "emptyStub");
                emptyStub.setVisibility(c7606y.m28903g() ? 0 : 8);
                AerWebViewParameters.C7533c c7533cM28902f = c7606y.m28902f();
                if (c7533cM28902f != null) {
                    this.f23479a.m28748n6(c7533cM28902f);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C75701(InterfaceC18294d interfaceC18294d, Continuation continuation, AerInAppBrowserFragment aerInAppBrowserFragment) {
            super(2, continuation);
            this.$this_collect = interfaceC18294d;
            this.this$0 = aerInAppBrowserFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C75701(this.$this_collect, continuation, this.this$0);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18294d interfaceC18294d = this.$this_collect;
                a aVar = new a(this.this$0);
                this.label = 1;
                if (interfaceC18294d.mo7947a(aVar, this) == coroutine_suspended) {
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
            return ((C75701) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerInAppBrowserFragment$observeState$$inlined$collect$default$1(InterfaceC2178v interfaceC2178v, Lifecycle.State state, InterfaceC18294d interfaceC18294d, Continuation continuation, AerInAppBrowserFragment aerInAppBrowserFragment) {
        super(2, continuation);
        this.$lifecycleOwner = interfaceC2178v;
        this.$lifecycleState = state;
        this.$this_collect = interfaceC18294d;
        this.this$0 = aerInAppBrowserFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AerInAppBrowserFragment$observeState$$inlined$collect$default$1(this.$lifecycleOwner, this.$lifecycleState, this.$this_collect, continuation, this.this$0);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC2178v interfaceC2178v = this.$lifecycleOwner;
            Lifecycle.State state = this.$lifecycleState;
            C75701 c75701 = new C75701(this.$this_collect, null, this.this$0);
            this.label = 1;
            if (RepeatOnLifecycleKt.m10298b(interfaceC2178v, state, c75701, this) == coroutine_suspended) {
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
        return ((AerInAppBrowserFragment$observeState$$inlined$collect$default$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

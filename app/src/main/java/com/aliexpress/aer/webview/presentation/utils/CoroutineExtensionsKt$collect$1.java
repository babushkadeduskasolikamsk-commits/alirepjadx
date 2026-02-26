package com.aliexpress.aer.webview.presentation.utils;

import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import androidx.view.RepeatOnLifecycleKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.webview.presentation.utils.CoroutineExtensionsKt$collect$1", m58029f = "CoroutineExtensions.kt", m58030i = {}, m58031l = {18}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class CoroutineExtensionsKt$collect$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<Object, Continuation<? super Unit>, Object> $action;
    final /* synthetic */ InterfaceC2178v $lifecycleOwner;
    final /* synthetic */ Lifecycle.State $lifecycleState;
    final /* synthetic */ InterfaceC18294d $this_collect;
    int label;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.webview.presentation.utils.CoroutineExtensionsKt$collect$1$1", m58029f = "CoroutineExtensions.kt", m58030i = {}, m58031l = {19}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.webview.presentation.utils.CoroutineExtensionsKt$collect$1$1 */
    public static final class C76071 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<Object, Continuation<? super Unit>, Object> $action;
        final /* synthetic */ InterfaceC18294d $this_collect;
        int label;

        /* renamed from: com.aliexpress.aer.webview.presentation.utils.CoroutineExtensionsKt$collect$1$1$1, reason: invalid class name */
        public static final class AnonymousClass1 implements InterfaceC18297e {

            /* renamed from: a */
            public final /* synthetic */ Function2 f23579a;

            public AnonymousClass1(Function2 function2) {
                this.f23579a = function2;
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            public final Object emit(Object obj, Continuation continuation) {
                Object objInvoke = this.f23579a.invoke(obj, continuation);
                return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C76071(InterfaceC18294d interfaceC18294d, Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C76071> continuation) {
            super(2, continuation);
            this.$this_collect = interfaceC18294d;
            this.$action = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C76071(this.$this_collect, this.$action, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18294d interfaceC18294d = this.$this_collect;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$action);
                this.label = 1;
                if (interfaceC18294d.mo7947a(anonymousClass1, this) == coroutine_suspended) {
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

        public final Object invokeSuspend$$forInline(Object obj) {
            InterfaceC18294d interfaceC18294d = this.$this_collect;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$action);
            InlineMarker.mark(0);
            interfaceC18294d.mo7947a(anonymousClass1, this);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C76071) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CoroutineExtensionsKt$collect$1(InterfaceC2178v interfaceC2178v, Lifecycle.State state, InterfaceC18294d interfaceC18294d, Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super CoroutineExtensionsKt$collect$1> continuation) {
        super(2, continuation);
        this.$lifecycleOwner = interfaceC2178v;
        this.$lifecycleState = state;
        this.$this_collect = interfaceC18294d;
        this.$action = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoroutineExtensionsKt$collect$1(this.$lifecycleOwner, this.$lifecycleState, this.$this_collect, this.$action, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC2178v interfaceC2178v = this.$lifecycleOwner;
            Lifecycle.State state = this.$lifecycleState;
            C76071 c76071 = new C76071(this.$this_collect, this.$action, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.m10298b(interfaceC2178v, state, c76071, this) == coroutine_suspended) {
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

    public final Object invokeSuspend$$forInline(Object obj) {
        InterfaceC2178v interfaceC2178v = this.$lifecycleOwner;
        Lifecycle.State state = this.$lifecycleState;
        C76071 c76071 = new C76071(this.$this_collect, this.$action, null);
        InlineMarker.mark(0);
        RepeatOnLifecycleKt.m10298b(interfaceC2178v, state, c76071, this);
        InlineMarker.mark(1);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((CoroutineExtensionsKt$collect$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

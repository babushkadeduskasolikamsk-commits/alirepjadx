package com.yandex.pay.core.mvi.components;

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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.core.mvi.components.StoreExtensionsKt$observe$1$1", m58029f = "storeExtensions.kt", m58030i = {}, m58031l = {46}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class StoreExtensionsKt$observe$1$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Lifecycle.State $lifecycleState;
    final /* synthetic */ Function1<Object, Unit> $sideEffect;
    final /* synthetic */ Function1<Object, Unit> $state;
    final /* synthetic */ InterfaceC13495f $this_observe;
    final /* synthetic */ InterfaceC2178v $this_with;
    int label;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 0, 0})
    @DebugMetadata(m58028c = "com.yandex.pay.core.mvi.components.StoreExtensionsKt$observe$1$1$1", m58029f = "storeExtensions.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    @SourceDebugExtension({"SMAP\nstoreExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 storeExtensions.kt\ncom/yandex/pay/core/mvi/components/StoreExtensionsKt$observe$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1#2:54\n*E\n"})
    /* renamed from: com.yandex.pay.core.mvi.components.StoreExtensionsKt$observe$1$1$1 */
    public static final class C134881 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Object, Unit> $sideEffect;
        final /* synthetic */ Function1<Object, Unit> $state;
        final /* synthetic */ InterfaceC13495f $this_observe;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C134881(Function1<Object, Unit> function1, Function1<Object, Unit> function12, InterfaceC13495f interfaceC13495f, Continuation<? super C134881> continuation) {
            super(2, continuation);
            this.$state = function1;
            this.$sideEffect = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C134881 c134881 = new C134881(this.$state, this.$sideEffect, null, continuation);
            c134881.L$0 = obj;
            return c134881;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            InterfaceC18448n0 interfaceC18448n0 = (InterfaceC18448n0) this.L$0;
            Function1<Object, Unit> function1 = this.$state;
            if (function1 != null) {
                AbstractC18431j.m59116d(interfaceC18448n0, null, null, new StoreExtensionsKt$observe$1$1$1$1$1(null, function1, null), 3, null);
            }
            Function1<Object, Unit> function12 = this.$sideEffect;
            if (function12 != null) {
                AbstractC18431j.m59116d(interfaceC18448n0, null, null, new StoreExtensionsKt$observe$1$1$1$2$1(null, function12, null), 3, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C134881) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreExtensionsKt$observe$1$1(InterfaceC2178v interfaceC2178v, Lifecycle.State state, Function1<Object, Unit> function1, Function1<Object, Unit> function12, InterfaceC13495f interfaceC13495f, Continuation<? super StoreExtensionsKt$observe$1$1> continuation) {
        super(2, continuation);
        this.$this_with = interfaceC2178v;
        this.$lifecycleState = state;
        this.$state = function1;
        this.$sideEffect = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StoreExtensionsKt$observe$1$1(this.$this_with, this.$lifecycleState, this.$state, this.$sideEffect, null, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle lifecycleMo1133U1 = this.$this_with.mo1133U1();
            Lifecycle.State state = this.$lifecycleState;
            C134881 c134881 = new C134881(this.$state, this.$sideEffect, null, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.m10297a(lifecycleMo1133U1, state, c134881, this) == coroutine_suspended) {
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
        return ((StoreExtensionsKt$observe$1$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

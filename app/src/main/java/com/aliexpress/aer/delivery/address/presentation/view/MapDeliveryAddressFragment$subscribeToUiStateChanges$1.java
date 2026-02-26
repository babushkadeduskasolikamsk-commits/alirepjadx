package com.aliexpress.aer.delivery.address.presentation.view;

import androidx.view.Lifecycle;
import androidx.view.RepeatOnLifecycleKt;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.InterfaceC5472h;
import kotlin.KotlinNothingValueException;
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
import kotlinx.coroutines.flow.InterfaceC18297e;
import kotlinx.coroutines.flow.InterfaceC18308h1;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment$subscribeToUiStateChanges$1", m58029f = "MapDeliveryAddressFragment.kt", m58030i = {}, m58031l = {291}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MapDeliveryAddressFragment$subscribeToUiStateChanges$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ MapDeliveryAddressFragment this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment$subscribeToUiStateChanges$1$1", m58029f = "MapDeliveryAddressFragment.kt", m58030i = {}, m58031l = {292}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment$subscribeToUiStateChanges$1$1 */
    public static final class C54011 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ MapDeliveryAddressFragment this$0;

        /* renamed from: com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment$subscribeToUiStateChanges$1$1$a */
        public static final class a implements InterfaceC18297e {

            /* renamed from: a */
            public final /* synthetic */ MapDeliveryAddressFragment f18614a;

            public a(MapDeliveryAddressFragment mapDeliveryAddressFragment) {
                this.f18614a = mapDeliveryAddressFragment;
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(InterfaceC5472h interfaceC5472h, Continuation continuation) {
                if (interfaceC5472h != null) {
                    if (this.f18614a.isFirstRendering) {
                        this.f18614a.isFirstRendering = false;
                        this.f18614a.m21877T5().m21970B0();
                    }
                    C5420i0 c5420i0 = this.f18614a.stateRenderer;
                    if (c5420i0 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stateRenderer");
                        c5420i0 = null;
                    }
                    c5420i0.m21930v((InterfaceC5472h.a) interfaceC5472h);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C54011(MapDeliveryAddressFragment mapDeliveryAddressFragment, Continuation<? super C54011> continuation) {
            super(2, continuation);
            this.this$0 = mapDeliveryAddressFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C54011(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18308h1 interfaceC18308h1M22006s = this.this$0.m21877T5().m22006s();
                a aVar = new a(this.this$0);
                this.label = 1;
                if (interfaceC18308h1M22006s.mo7947a(aVar, this) == coroutine_suspended) {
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
            return ((C54011) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapDeliveryAddressFragment$subscribeToUiStateChanges$1(MapDeliveryAddressFragment mapDeliveryAddressFragment, Continuation<? super MapDeliveryAddressFragment$subscribeToUiStateChanges$1> continuation) {
        super(2, continuation);
        this.this$0 = mapDeliveryAddressFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MapDeliveryAddressFragment$subscribeToUiStateChanges$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle lifecycleMo1133U1 = this.this$0.mo1133U1();
            Intrinsics.checkNotNullExpressionValue(lifecycleMo1133U1, "<get-lifecycle>(...)");
            Lifecycle.State state = Lifecycle.State.STARTED;
            C54011 c54011 = new C54011(this.this$0, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.m10297a(lifecycleMo1133U1, state, c54011, this) == coroutine_suspended) {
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
        return ((MapDeliveryAddressFragment$subscribeToUiStateChanges$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

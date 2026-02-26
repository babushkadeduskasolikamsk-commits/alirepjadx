package com.aliexpress.aer.delivery.address.presentation.view;

import android.os.Handler;
import androidx.view.Lifecycle;
import androidx.view.RepeatOnLifecycleKt;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment$subscribeToUiStateChanges$2;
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
import kotlinx.coroutines.flow.InterfaceC18287a1;
import kotlinx.coroutines.flow.InterfaceC18297e;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment$subscribeToUiStateChanges$2", m58029f = "MapDeliveryAddressFragment.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_STA_INCORRECT_DATA_FILE_DATA}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MapDeliveryAddressFragment$subscribeToUiStateChanges$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ MapDeliveryAddressFragment this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment$subscribeToUiStateChanges$2$1", m58029f = "MapDeliveryAddressFragment.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_STA_KEY_NOT_EXISTED}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment$subscribeToUiStateChanges$2$1 */
    public static final class C54021 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ MapDeliveryAddressFragment this$0;

        /* renamed from: com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment$subscribeToUiStateChanges$2$1$a */
        public static final class a implements InterfaceC18297e {

            /* renamed from: a */
            public final /* synthetic */ MapDeliveryAddressFragment f18615a;

            public a(MapDeliveryAddressFragment mapDeliveryAddressFragment) {
                this.f18615a = mapDeliveryAddressFragment;
            }

            /* renamed from: g */
            public static final void m21897g(MapDeliveryAddressFragment mapDeliveryAddressFragment) {
                mapDeliveryAddressFragment.m21877T5().m21975H0();
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public final Object emit(Unit unit, Continuation continuation) {
                Handler handler = this.f18615a.mainHandler;
                final MapDeliveryAddressFragment mapDeliveryAddressFragment = this.f18615a;
                handler.post(new Runnable() { // from class: com.aliexpress.aer.delivery.address.presentation.view.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        MapDeliveryAddressFragment$subscribeToUiStateChanges$2.C54021.a.m21897g(mapDeliveryAddressFragment);
                    }
                });
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C54021(MapDeliveryAddressFragment mapDeliveryAddressFragment, Continuation<? super C54021> continuation) {
            super(2, continuation);
            this.this$0 = mapDeliveryAddressFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C54021(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18287a1 interfaceC18287a1M22002o0 = this.this$0.m21877T5().m22002o0();
                a aVar = new a(this.this$0);
                this.label = 1;
                if (interfaceC18287a1M22002o0.mo7947a(aVar, this) == coroutine_suspended) {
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
            return ((C54021) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapDeliveryAddressFragment$subscribeToUiStateChanges$2(MapDeliveryAddressFragment mapDeliveryAddressFragment, Continuation<? super MapDeliveryAddressFragment$subscribeToUiStateChanges$2> continuation) {
        super(2, continuation);
        this.this$0 = mapDeliveryAddressFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MapDeliveryAddressFragment$subscribeToUiStateChanges$2(this.this$0, continuation);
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
            C54021 c54021 = new C54021(this.this$0, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.m10297a(lifecycleMo1133U1, state, c54021, this) == coroutine_suspended) {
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
        return ((MapDeliveryAddressFragment$subscribeToUiStateChanges$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

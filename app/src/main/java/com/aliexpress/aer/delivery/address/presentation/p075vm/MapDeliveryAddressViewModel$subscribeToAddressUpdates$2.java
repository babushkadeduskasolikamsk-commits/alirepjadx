package com.aliexpress.aer.delivery.address.presentation.p075vm;

import com.aliexpress.aer.delivery.address.domain.GetAddressByLocationUseCase;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18287a1;
import kotlinx.coroutines.flow.InterfaceC18297e;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.presentation.vm.MapDeliveryAddressViewModel$subscribeToAddressUpdates$2", m58029f = "MapDeliveryAddressViewModel.kt", m58030i = {}, m58031l = {391}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MapDeliveryAddressViewModel$subscribeToAddressUpdates$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ MapDeliveryAddressViewModel this$0;

    /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.MapDeliveryAddressViewModel$subscribeToAddressUpdates$2$a */
    public static final class C5441a implements InterfaceC18297e {

        /* renamed from: a */
        public final /* synthetic */ MapDeliveryAddressViewModel f18698a;

        public C5441a(MapDeliveryAddressViewModel mapDeliveryAddressViewModel) {
            this.f18698a = mapDeliveryAddressViewModel;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(GetAddressByLocationUseCase.InterfaceC5378b interfaceC5378b, Continuation continuation) {
            this.f18698a.m22004q0(interfaceC5378b);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapDeliveryAddressViewModel$subscribeToAddressUpdates$2(MapDeliveryAddressViewModel mapDeliveryAddressViewModel, Continuation<? super MapDeliveryAddressViewModel$subscribeToAddressUpdates$2> continuation) {
        super(2, continuation);
        this.this$0 = mapDeliveryAddressViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MapDeliveryAddressViewModel$subscribeToAddressUpdates$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18287a1 interfaceC18287a1Mo22082a = this.this$0.f18684n.mo22082a();
            C5441a c5441a = new C5441a(this.this$0);
            this.label = 1;
            if (interfaceC18287a1Mo22082a.mo7947a(c5441a, this) == coroutine_suspended) {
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
        return ((MapDeliveryAddressViewModel$subscribeToAddressUpdates$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

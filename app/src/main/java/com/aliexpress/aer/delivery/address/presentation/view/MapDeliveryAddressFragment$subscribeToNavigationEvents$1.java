package com.aliexpress.aer.delivery.address.presentation.view;

import com.aliexpress.aer.delivery.address.presentation.p075vm.C5455m;
import com.aliexpress.aer.delivery.address.presentation.p075vm.InterfaceC5445c;
import com.aliexpress.service.nav.Nav;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18297e;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import p364kf.C17759a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment$subscribeToNavigationEvents$1", m58029f = "MapDeliveryAddressFragment.kt", m58030i = {}, m58031l = {325}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MapDeliveryAddressFragment$subscribeToNavigationEvents$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ MapDeliveryAddressFragment this$0;

    /* renamed from: com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment$subscribeToNavigationEvents$1$a */
    public static final class C5399a implements InterfaceC18297e {

        /* renamed from: a */
        public final /* synthetic */ MapDeliveryAddressFragment f18612a;

        public C5399a(MapDeliveryAddressFragment mapDeliveryAddressFragment) {
            this.f18612a = mapDeliveryAddressFragment;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(C5455m c5455m, Continuation continuation) {
            InterfaceC5445c interfaceC5445c;
            if (c5455m != null && (interfaceC5445c = (InterfaceC5445c) c5455m.m22041a()) != null) {
                MapDeliveryAddressFragment mapDeliveryAddressFragment = this.f18612a;
                if (interfaceC5445c instanceof InterfaceC5445c.b) {
                    Boxing.boxBoolean(Nav.m30740h(mapDeliveryAddressFragment.m9594j2()).m30750D(((InterfaceC5445c.b) interfaceC5445c).m22033a()));
                } else {
                    if (!Intrinsics.areEqual(interfaceC5445c, InterfaceC5445c.a.f18704a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (C17759a.m57808F0()) {
                        mapDeliveryAddressFragment.m9613p4().mo1132N0().m1175l();
                    } else {
                        mapDeliveryAddressFragment.m9613p4().finish();
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapDeliveryAddressFragment$subscribeToNavigationEvents$1(MapDeliveryAddressFragment mapDeliveryAddressFragment, Continuation<? super MapDeliveryAddressFragment$subscribeToNavigationEvents$1> continuation) {
        super(2, continuation);
        this.this$0 = mapDeliveryAddressFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MapDeliveryAddressFragment$subscribeToNavigationEvents$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18308h1 interfaceC18308h1M22000n0 = this.this$0.m21877T5().m22000n0();
            C5399a c5399a = new C5399a(this.this$0);
            this.label = 1;
            if (interfaceC18308h1M22000n0.mo7947a(c5399a, this) == coroutine_suspended) {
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
        return ((MapDeliveryAddressFragment$subscribeToNavigationEvents$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

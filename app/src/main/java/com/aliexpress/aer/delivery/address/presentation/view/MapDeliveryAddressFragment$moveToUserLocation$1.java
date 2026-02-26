package com.aliexpress.aer.delivery.address.presentation.view;

import com.yandex.mapkit.map.CameraPosition;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@Metadata(m57990d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, m57991d2 = {"<anonymous>", "Lcom/yandex/mapkit/map/CameraPosition;"}, m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment$moveToUserLocation$1", m58029f = "MapDeliveryAddressFragment.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MapDeliveryAddressFragment$moveToUserLocation$1 extends SuspendLambda implements Function1<Continuation<? super CameraPosition>, Object> {
    int label;
    final /* synthetic */ MapDeliveryAddressFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapDeliveryAddressFragment$moveToUserLocation$1(MapDeliveryAddressFragment mapDeliveryAddressFragment, Continuation<? super MapDeliveryAddressFragment$moveToUserLocation$1> continuation) {
        super(1, continuation);
        this.this$0 = mapDeliveryAddressFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MapDeliveryAddressFragment$moveToUserLocation$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.m21876S5().cameraPosition();
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super CameraPosition> continuation) {
        return ((MapDeliveryAddressFragment$moveToUserLocation$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

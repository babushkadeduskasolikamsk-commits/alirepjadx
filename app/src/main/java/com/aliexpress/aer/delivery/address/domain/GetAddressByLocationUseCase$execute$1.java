package com.aliexpress.aer.delivery.address.domain;

import com.aliexpress.aer.delivery.address.domain.model.Location;
import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import p502q.InterfaceC20330q;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.domain.GetAddressByLocationUseCase$execute$1", m58029f = "GetAddressByLocationUseCase.kt", m58030i = {0, 0, 1}, m58031l = {C16177c9.f47435L, InterfaceC20330q.FROM_UC_WEBVIEW, 84}, m58032m = "invokeSuspend", m58033n = {"$this$launch", "addressStateFlow", "addressStateFlow"}, m58034s = {"L$0", "L$1", "L$0"})
/* loaded from: classes4.dex */
public final class GetAddressByLocationUseCase$execute$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Location $location;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ GetAddressByLocationUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetAddressByLocationUseCase$execute$1(GetAddressByLocationUseCase getAddressByLocationUseCase, Location location, Continuation<? super GetAddressByLocationUseCase$execute$1> continuation) {
        super(2, continuation);
        this.this$0 = getAddressByLocationUseCase;
        this.$location = location;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GetAddressByLocationUseCase$execute$1 getAddressByLocationUseCase$execute$1 = new GetAddressByLocationUseCase$execute$1(this.this$0, this.$location, continuation);
        getAddressByLocationUseCase$execute$1.L$0 = obj;
        return getAddressByLocationUseCase$execute$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x015b, code lost:
    
        if (r1.emit(r3, r12) != r0) goto L49;
     */
    /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.flow.w0] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.delivery.address.domain.GetAddressByLocationUseCase$execute$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((GetAddressByLocationUseCase$execute$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

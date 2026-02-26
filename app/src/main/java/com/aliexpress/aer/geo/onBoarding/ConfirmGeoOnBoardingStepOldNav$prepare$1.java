package com.aliexpress.aer.geo.onBoarding;

import bj.InterfaceC3409a;
import com.aliexpress.aer.geo.dto.AccountGeo;
import com.aliexpress.aer.geo.dto.GeoInfo;
import com.aliexpress.aer.geo.dto.GeoItem;
import com.aliexpress.aer.geo.repository.GetAutoGeoInfoRepositoryImpl;
import com.aliexpress.aer.geo.repository.InterfaceC5501c;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.geo.onBoarding.ConfirmGeoOnBoardingStepOldNav$prepare$1", m58029f = "ConfirmGeoOnBoardingStepOldNav.kt", m58030i = {}, m58031l = {44}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nConfirmGeoOnBoardingStepOldNav.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfirmGeoOnBoardingStepOldNav.kt\ncom/aliexpress/aer/geo/onBoarding/ConfirmGeoOnBoardingStepOldNav$prepare$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1#2:162\n*E\n"})
/* loaded from: classes.dex */
public final class ConfirmGeoOnBoardingStepOldNav$prepare$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ConfirmGeoOnBoardingStepOldNav this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfirmGeoOnBoardingStepOldNav$prepare$1(ConfirmGeoOnBoardingStepOldNav confirmGeoOnBoardingStepOldNav, Continuation<? super ConfirmGeoOnBoardingStepOldNav$prepare$1> continuation) {
        super(2, continuation);
        this.this$0 = confirmGeoOnBoardingStepOldNav;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConfirmGeoOnBoardingStepOldNav$prepare$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AccountGeo accountGeoM22190a;
        GeoInfo autoGeoInfo;
        GeoItem city;
        GeoInfo autoGeoInfo2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            GeoInfo geoInfoM22185a = this.this$0.f18820h.m22185a();
            GetAutoGeoInfoRepositoryImpl getAutoGeoInfoRepositoryImpl = this.this$0.f18819g;
            this.label = 1;
            obj = getAutoGeoInfoRepositoryImpl.m22182a(geoInfoM22185a, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        InterfaceC5501c interfaceC5501c = (InterfaceC5501c) obj;
        String code = null;
        if ((interfaceC5501c instanceof InterfaceC5501c.a.C23565a) || (interfaceC5501c instanceof InterfaceC5501c.a.b) || (interfaceC5501c instanceof InterfaceC5501c.a.c)) {
            accountGeoM22190a = null;
        } else {
            if (!(interfaceC5501c instanceof InterfaceC5501c.b)) {
                throw new NoWhenBranchMatchedException();
            }
            accountGeoM22190a = ((InterfaceC5501c.b) interfaceC5501c).m22190a();
        }
        if (accountGeoM22190a != null && (autoGeoInfo2 = accountGeoM22190a.getAutoGeoInfo()) != null) {
            this.this$0.f18820h.m22186b(autoGeoInfo2);
        }
        InterfaceC3409a interfaceC3409a = this.this$0.f18817e;
        if (accountGeoM22190a != null && (autoGeoInfo = accountGeoM22190a.getAutoGeoInfo()) != null && (city = autoGeoInfo.getCity()) != null) {
            code = city.getCode();
        }
        interfaceC3409a.mo15253a(code);
        this.this$0.f18821i.mo59406I(accountGeoM22190a);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((ConfirmGeoOnBoardingStepOldNav$prepare$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

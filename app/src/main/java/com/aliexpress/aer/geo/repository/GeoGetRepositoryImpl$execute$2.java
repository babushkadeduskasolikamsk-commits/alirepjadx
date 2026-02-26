package com.aliexpress.aer.geo.repository;

import com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult;
import com.aliexpress.aer.aernetwork.core.AERNetworkClient;
import com.aliexpress.aer.geo.dto.GeoSettingsDto;
import com.aliexpress.aer.geo.repository.GeoGetRepositoryImpl;
import com.aliexpress.aer.geo.repository.InterfaceC5500b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lcom/aliexpress/aer/geo/repository/b$a;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/aliexpress/aer/geo/repository/b$a;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.geo.repository.GeoGetRepositoryImpl$execute$2", m58029f = "GeoGetRepositoryImpl.kt", m58030i = {}, m58031l = {16}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class GeoGetRepositoryImpl$execute$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super InterfaceC5500b.a>, Object> {
    int label;
    final /* synthetic */ GeoGetRepositoryImpl this$0;

    /* renamed from: com.aliexpress.aer.geo.repository.GeoGetRepositoryImpl$execute$2$a */
    public /* synthetic */ class C5497a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f18870a;

        static {
            int[] iArr = new int[GeoGetRepositoryImpl.ResponseData.StatusCode.values().length];
            try {
                iArr[GeoGetRepositoryImpl.ResponseData.StatusCode.f18860OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GeoGetRepositoryImpl.ResponseData.StatusCode.NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f18870a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeoGetRepositoryImpl$execute$2(GeoGetRepositoryImpl geoGetRepositoryImpl, Continuation<? super GeoGetRepositoryImpl$execute$2> continuation) {
        super(2, continuation);
        this.this$0 = geoGetRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GeoGetRepositoryImpl$execute$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            AERNetworkClient aERNetworkClient = this.this$0.f18859a;
            GeoGetRepositoryImpl.C5496a c5496a = new GeoGetRepositoryImpl.C5496a(null, 1, null);
            this.label = 1;
            obj = AERNetworkClient.m19193D(aERNetworkClient, c5496a, false, this, 2, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Object data = ((AERBusinessResult) obj).getData();
        if (!(data instanceof GeoGetRepositoryImpl.ResponseData)) {
            return InterfaceC5500b.a.C23564a.f18883a;
        }
        GeoGetRepositoryImpl.ResponseData responseData = (GeoGetRepositoryImpl.ResponseData) data;
        int i12 = C5497a.f18870a[responseData.getCode().ordinal()];
        if (i12 != 1) {
            if (i12 == 2) {
                return InterfaceC5500b.a.b.f18884a;
            }
            throw new NoWhenBranchMatchedException();
        }
        GeoSettingsDto result = responseData.getResult();
        Intrinsics.checkNotNull(result);
        return new InterfaceC5500b.a.c(result);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super InterfaceC5500b.a> continuation) {
        return ((GeoGetRepositoryImpl$execute$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

package com.yandex.pay.domain.usecases;

import c70.C3623b;
import com.yandex.pay.C13777n;
import com.yandex.pay.core.mvi.usecases.UseCase;
import com.yandex.pay.data.network.mobpayment.MobilePaymentApiImpl;
import com.yandex.pay.data.network.mobpayment.models.redirection.FeatureFlagDto;
import com.yandex.pay.data.network.mobpayment.models.redirection.HostAppDto;
import com.yandex.pay.data.network.mobpayment.models.redirection.RedirectionConfigResponseDto;
import com.yandex.pay.data.redirection.models.RedirectionStrategy;
import f80.C14454a;
import f80.C14455b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.C18527z0;

/* loaded from: classes4.dex */
public final class GetRedirectionConfigUseCase extends UseCase {

    /* renamed from: b */
    public final MobilePaymentApiImpl f40990b;

    /* renamed from: c */
    public final C13777n f40991c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetRedirectionConfigUseCase(MobilePaymentApiImpl api, C13777n config) {
        super(C18527z0.m59437b());
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(config, "config");
        this.f40990b = api;
        this.f40991c = config;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.yandex.pay.core.mvi.usecases.UseCase
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo48015c(kotlin.Unit r4, kotlin.coroutines.Continuation r5) {
        /*
            r3 = this;
            boolean r4 = r5 instanceof com.yandex.pay.domain.usecases.GetRedirectionConfigUseCase$run$1
            if (r4 == 0) goto L13
            r4 = r5
            com.yandex.pay.domain.usecases.GetRedirectionConfigUseCase$run$1 r4 = (com.yandex.pay.domain.usecases.GetRedirectionConfigUseCase$run$1) r4
            int r0 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r4.label = r0
            goto L18
        L13:
            com.yandex.pay.domain.usecases.GetRedirectionConfigUseCase$run$1 r4 = new com.yandex.pay.domain.usecases.GetRedirectionConfigUseCase$run$1
            r4.<init>(r3, r5)
        L18:
            java.lang.Object r5 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2d
            java.lang.Object r4 = r4.L$0
            com.yandex.pay.domain.usecases.GetRedirectionConfigUseCase r4 = (com.yandex.pay.domain.usecases.GetRedirectionConfigUseCase) r4
            kotlin.ResultKt.throwOnFailure(r5)
            goto L50
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.throwOnFailure(r5)
            com.yandex.pay.data.network.mobpayment.MobilePaymentApiImpl r5 = r3.f40990b
            com.yandex.pay.n r1 = r3.f40991c
            com.yandex.pay.c r1 = r1.m48990b()
            java.lang.String r1 = r1.m47970a()
            r4.L$0 = r3
            r4.label = r2
            java.lang.Object r5 = r5.m48781m(r1, r4)
            if (r5 != r0) goto L4f
            return r0
        L4f:
            r4 = r3
        L50:
            com.yandex.pay.data.network.mobpayment.models.redirection.RedirectionConfigResponseDto r5 = (com.yandex.pay.data.network.mobpayment.models.redirection.RedirectionConfigResponseDto) r5
            if (r5 == 0) goto L59
            f80.b r4 = r4.m48873f(r5)
            return r4
        L59:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.domain.usecases.GetRedirectionConfigUseCase.mo48015c(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: e */
    public final C14454a m48872e(HostAppDto hostAppDto) {
        return new C14454a(hostAppDto.getMinPaySdkVersion(), hostAppDto.getMinAmSdkVersion(), hostAppDto.getPackageName(), hostAppDto.getFingerprints(), RedirectionStrategy.INSTANCE.m48836a(hostAppDto.getRedirectionStrategy()));
    }

    /* renamed from: f */
    public final C14455b m48873f(RedirectionConfigResponseDto redirectionConfigResponseDto) {
        List features = redirectionConfigResponseDto.getFeatures();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(features, 10));
        Iterator it = features.iterator();
        while (it.hasNext()) {
            arrayList.add(new C3623b(((FeatureFlagDto) it.next()).getName()));
        }
        Set set = CollectionsKt.toSet(arrayList);
        List hostApps = redirectionConfigResponseDto.getHostApps();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(hostApps, 10));
        Iterator it2 = hostApps.iterator();
        while (it2.hasNext()) {
            arrayList2.add(m48872e((HostAppDto) it2.next()));
        }
        return new C14455b(set, arrayList2, redirectionConfigResponseDto.getChromeTabEnabled());
    }
}

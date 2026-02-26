package com.aliexpress.aer.delivery.address.data;

import com.aliexpress.aer.aernetwork.core.AERNetworkClient;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.aer.delivery.address.data.model.UpdateAddressResponse;
import com.aliexpress.aer.delivery.address.data.request.UpdateAddressRequest;
import com.aliexpress.aer.delivery.address.domain.C5388h;
import com.aliexpress.aer.delivery.address.domain.InterfaceC5391k;
import com.aliexpress.aer.delivery.address.domain.model.Address;
import com.aliexpress.aer.delivery.address.domain.model.AddressUpdateStatus;
import com.aliexpress.aer.delivery.address.domain.model.Location;
import java.util.Iterator;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class UpdateAddressRepositoryImpl implements InterfaceC5391k {

    /* renamed from: a */
    public final AERNetworkClient f18465a;

    /* renamed from: b */
    public final C5388h f18466b;

    public UpdateAddressRepositoryImpl(AERNetworkClient networkClient, C5388h jvCountryManager) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        Intrinsics.checkNotNullParameter(jvCountryManager, "jvCountryManager");
        this.f18465a = networkClient;
        this.f18466b = jvCountryManager;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
    
        if (r9 == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.delivery.address.domain.InterfaceC5391k
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo21746a(long r6, com.aliexpress.aer.delivery.address.domain.model.Address r8, kotlin.coroutines.Continuation r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.aliexpress.aer.delivery.address.data.UpdateAddressRepositoryImpl$update$1
            if (r0 == 0) goto L13
            r0 = r9
            com.aliexpress.aer.delivery.address.data.UpdateAddressRepositoryImpl$update$1 r0 = (com.aliexpress.aer.delivery.address.data.UpdateAddressRepositoryImpl$update$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.delivery.address.data.UpdateAddressRepositoryImpl$update$1 r0 = new com.aliexpress.aer.delivery.address.data.UpdateAddressRepositoryImpl$update$1
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r6 = r0.L$1
            com.aliexpress.aer.delivery.address.data.UpdateAddressRepositoryImpl r6 = (com.aliexpress.aer.delivery.address.data.UpdateAddressRepositoryImpl) r6
            java.lang.Object r7 = r0.L$0
            com.aliexpress.aer.delivery.address.data.UpdateAddressRepositoryImpl r7 = (com.aliexpress.aer.delivery.address.data.UpdateAddressRepositoryImpl) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L90
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L66
        L40:
            kotlin.ResultKt.throwOnFailure(r9)
            com.aliexpress.aer.delivery.address.data.request.UpdateAddressRequest$Body r6 = r5.m21749d(r8, r6)
            com.aliexpress.aer.delivery.address.data.request.f r7 = new com.aliexpress.aer.delivery.address.data.request.f
            r7.<init>(r6)
            com.aliexpress.aer.delivery.address.data.request.UpdateAddressRequest r8 = new com.aliexpress.aer.delivery.address.data.request.UpdateAddressRequest
            r8.<init>(r6)
            com.aliexpress.aer.aernetwork.core.AERNetworkClient r6 = r5.f18465a
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r6 = com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a.m19235a(r6)
            boolean r9 = p364kf.C17759a.m57857o()
            if (r9 == 0) goto L81
            r0.label = r4
            java.lang.Object r9 = r6.m19228g(r8, r0)
            if (r9 != r1) goto L66
            goto L8d
        L66:
            com.aliexpress.aer.core.network.pojo.Response r9 = (com.aliexpress.aer.core.network.pojo.Response) r9
            com.aliexpress.aer.core.network.pojo.Result r6 = r9.getResult()
            java.lang.String r7 = "null cannot be cast to non-null type com.aliexpress.aer.core.network.pojo.Result.Success<com.aliexpress.aer.delivery.address.data.model.UpdateAddressResponse>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r7)
            com.aliexpress.aer.core.network.pojo.Result$Success r6 = (com.aliexpress.aer.core.network.pojo.Result.Success) r6
            java.lang.Object r6 = r6.getData()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            com.aliexpress.aer.delivery.address.data.model.UpdateAddressResponse r6 = (com.aliexpress.aer.delivery.address.data.model.UpdateAddressResponse) r6
            com.aliexpress.aer.delivery.address.domain.model.AddressUpdateStatus r6 = r5.m21751f(r6)
            return r6
        L81:
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r9 = r6.m19231j(r7, r0)
            if (r9 != r1) goto L8e
        L8d:
            return r1
        L8e:
            r6 = r5
            r7 = r6
        L90:
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r9 = (com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult) r9
            java.lang.Object r8 = r9.getData()
            java.lang.String r9 = "getData(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r9)
            com.aliexpress.aer.delivery.address.data.model.UpdateAddressResponse r6 = r6.m21750e(r8)
            com.aliexpress.aer.delivery.address.domain.model.AddressUpdateStatus r6 = r7.m21751f(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.delivery.address.data.UpdateAddressRepositoryImpl.mo21746a(long, com.aliexpress.aer.delivery.address.domain.model.Address, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public final Locale m21747b(Locale locale) {
        return Intrinsics.areEqual(locale.getLanguage(), new Locale("ru").getLanguage()) ? locale : Locale.US;
    }

    /* renamed from: c */
    public final String m21748c() {
        String string = m21747b(C4886a.m20336i(C4886a.m20334a())).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: d */
    public final UpdateAddressRequest.Body m21749d(Address address, long j11) {
        Object next;
        String strM21748c = m21748c();
        C5388h c5388h = this.f18466b;
        String country = address.getGeoAddress().getCountry();
        Intrinsics.checkNotNull(country);
        String strM21806a = c5388h.m21806a(country);
        Intrinsics.checkNotNull(strM21806a);
        String zipCode = address.getGeoAddress().getZipCode();
        Intrinsics.checkNotNull(zipCode);
        Iterator it = CollectionsKt.listOf((Object[]) new String[]{address.getGeoAddress().getRegion(), address.getGeoAddress().getProvince(), address.getGeoAddress().getState()}).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String str = (String) next;
            if (!(str == null || StringsKt.isBlank(str))) {
                break;
            }
        }
        String city = address.getGeoAddress().getCity();
        String street = address.getGeoAddress().getStreet();
        String house = address.getGeoAddress().getHouse();
        String apartment = address.getApartment();
        Location location = address.getGeoAddress().getLocation();
        return new UpdateAddressRequest.Body(j11, strM21748c, strM21806a, zipCode, (String) next, city, street, house, apartment, new UpdateAddressRequest.Body.GeoPoint(location.getLatitude(), location.getLongitude()));
    }

    /* renamed from: e */
    public final UpdateAddressResponse m21750e(Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.aliexpress.aer.delivery.address.data.model.UpdateAddressResponse");
        return (UpdateAddressResponse) obj;
    }

    /* renamed from: f */
    public final AddressUpdateStatus m21751f(UpdateAddressResponse updateAddressResponse) {
        Long addressId = updateAddressResponse.getResult().getAddressId();
        Intrinsics.checkNotNull(addressId);
        long jLongValue = addressId.longValue();
        Long provinceCode = updateAddressResponse.getResult().getProvinceCode();
        Intrinsics.checkNotNull(provinceCode);
        long jLongValue2 = provinceCode.longValue();
        Long cityCode = updateAddressResponse.getResult().getCityCode();
        Intrinsics.checkNotNull(cityCode);
        return new AddressUpdateStatus(jLongValue, jLongValue2, cityCode.longValue());
    }
}

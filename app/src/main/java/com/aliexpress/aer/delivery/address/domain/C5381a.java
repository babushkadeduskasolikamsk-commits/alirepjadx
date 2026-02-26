package com.aliexpress.aer.delivery.address.domain;

import com.aliexpress.aer.delivery.address.domain.model.Address;
import com.aliexpress.aer.delivery.address.domain.model.GeoAddress;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.delivery.address.domain.a */
/* loaded from: classes4.dex */
public final class C5381a {

    /* renamed from: b */
    public static final a f18559b = new a(null);

    /* renamed from: a */
    public final Address f18560a;

    /* renamed from: com.aliexpress.aer.delivery.address.domain.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C5381a(Address address) {
        this.f18560a = address;
    }

    /* renamed from: a */
    public final Address m21798a(Address address) {
        String apartment;
        Intrinsics.checkNotNullParameter(address, "address");
        Address address2 = this.f18560a;
        if (address2 == null) {
            return address;
        }
        GeoAddress geoAddress = address2.getGeoAddress();
        GeoAddress geoAddress2 = address.getGeoAddress();
        if (geoAddress2.getHouse() == null) {
            return address;
        }
        if (geoAddress.getZipCode() == null && this.f18560a.getApartment() == null) {
            return address;
        }
        double dDistanceInMetersTo = geoAddress2.getLocation().distanceInMetersTo(geoAddress.getLocation());
        if (dDistanceInMetersTo >= 150.0d) {
            return address;
        }
        String zipCode = geoAddress2.getZipCode();
        if (zipCode == null) {
            zipCode = geoAddress.getZipCode();
        }
        if (dDistanceInMetersTo < 30.0d) {
            zipCode = geoAddress.getZipCode();
            apartment = this.f18560a.getApartment();
        } else {
            apartment = null;
        }
        return new Address(GeoAddress.copy$default(geoAddress2, null, null, null, null, null, zipCode, null, null, null, null, 991, null), apartment);
    }
}

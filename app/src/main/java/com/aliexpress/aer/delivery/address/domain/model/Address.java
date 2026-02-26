package com.aliexpress.aer.delivery.address.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/domain/model/Address;", "Lcom/aliexpress/aer/delivery/address/domain/model/InputAddress;", "geoAddress", "Lcom/aliexpress/aer/delivery/address/domain/model/GeoAddress;", AddressConverterKt.EXTRA_APARTMENT, "", "<init>", "(Lcom/aliexpress/aer/delivery/address/domain/model/GeoAddress;Ljava/lang/String;)V", "getGeoAddress", "()Lcom/aliexpress/aer/delivery/address/domain/model/GeoAddress;", "getApartment", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Address implements InputAddress {

    @Nullable
    private final String apartment;

    @NotNull
    private final GeoAddress geoAddress;

    public Address(@NotNull GeoAddress geoAddress, @Nullable String str) {
        Intrinsics.checkNotNullParameter(geoAddress, "geoAddress");
        this.geoAddress = geoAddress;
        this.apartment = str;
    }

    public static /* synthetic */ Address copy$default(Address address, GeoAddress geoAddress, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            geoAddress = address.geoAddress;
        }
        if ((i11 & 2) != 0) {
            str = address.apartment;
        }
        return address.copy(geoAddress, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final GeoAddress getGeoAddress() {
        return this.geoAddress;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getApartment() {
        return this.apartment;
    }

    @NotNull
    public final Address copy(@NotNull GeoAddress geoAddress, @Nullable String apartment) {
        Intrinsics.checkNotNullParameter(geoAddress, "geoAddress");
        return new Address(geoAddress, apartment);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Address)) {
            return false;
        }
        Address address = (Address) other;
        return Intrinsics.areEqual(this.geoAddress, address.geoAddress) && Intrinsics.areEqual(this.apartment, address.apartment);
    }

    @Nullable
    public final String getApartment() {
        return this.apartment;
    }

    @NotNull
    public final GeoAddress getGeoAddress() {
        return this.geoAddress;
    }

    public int hashCode() {
        int iHashCode = this.geoAddress.hashCode() * 31;
        String str = this.apartment;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "Address(geoAddress=" + this.geoAddress + ", apartment=" + this.apartment + ")";
    }
}

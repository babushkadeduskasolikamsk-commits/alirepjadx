package com.aliexpress.aer.delivery.address.domain.model;

import com.aliexpress.framework.pojo.MailingAddress;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/domain/model/PartialAddress;", "", "addressId", "", "countryCode", "region", "Lcom/aliexpress/aer/delivery/address/domain/model/Region;", MailingAddress.NEED_UPDATE_CITY, "Lcom/aliexpress/aer/delivery/address/domain/model/City;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/delivery/address/domain/model/Region;Lcom/aliexpress/aer/delivery/address/domain/model/City;)V", "getAddressId", "()Ljava/lang/String;", "getCountryCode", "getRegion", "()Lcom/aliexpress/aer/delivery/address/domain/model/Region;", "getCity", "()Lcom/aliexpress/aer/delivery/address/domain/model/City;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PartialAddress {

    @NotNull
    private final String addressId;

    @Nullable
    private final City city;

    @NotNull
    private final String countryCode;

    @Nullable
    private final Region region;

    public PartialAddress(@NotNull String addressId, @NotNull String countryCode, @Nullable Region region, @Nullable City city) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        this.addressId = addressId;
        this.countryCode = countryCode;
        this.region = region;
        this.city = city;
    }

    public static /* synthetic */ PartialAddress copy$default(PartialAddress partialAddress, String str, String str2, Region region, City city, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = partialAddress.addressId;
        }
        if ((i11 & 2) != 0) {
            str2 = partialAddress.countryCode;
        }
        if ((i11 & 4) != 0) {
            region = partialAddress.region;
        }
        if ((i11 & 8) != 0) {
            city = partialAddress.city;
        }
        return partialAddress.copy(str, str2, region, city);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Region getRegion() {
        return this.region;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final City getCity() {
        return this.city;
    }

    @NotNull
    public final PartialAddress copy(@NotNull String addressId, @NotNull String countryCode, @Nullable Region region, @Nullable City city) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        return new PartialAddress(addressId, countryCode, region, city);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartialAddress)) {
            return false;
        }
        PartialAddress partialAddress = (PartialAddress) other;
        return Intrinsics.areEqual(this.addressId, partialAddress.addressId) && Intrinsics.areEqual(this.countryCode, partialAddress.countryCode) && Intrinsics.areEqual(this.region, partialAddress.region) && Intrinsics.areEqual(this.city, partialAddress.city);
    }

    @NotNull
    public final String getAddressId() {
        return this.addressId;
    }

    @Nullable
    public final City getCity() {
        return this.city;
    }

    @NotNull
    public final String getCountryCode() {
        return this.countryCode;
    }

    @Nullable
    public final Region getRegion() {
        return this.region;
    }

    public int hashCode() {
        int iHashCode = ((this.addressId.hashCode() * 31) + this.countryCode.hashCode()) * 31;
        Region region = this.region;
        int iHashCode2 = (iHashCode + (region == null ? 0 : region.hashCode())) * 31;
        City city = this.city;
        return iHashCode2 + (city != null ? city.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PartialAddress(addressId=" + this.addressId + ", countryCode=" + this.countryCode + ", region=" + this.region + ", city=" + this.city + ")";
    }
}

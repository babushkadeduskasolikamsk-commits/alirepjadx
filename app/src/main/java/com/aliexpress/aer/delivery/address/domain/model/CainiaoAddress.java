package com.aliexpress.aer.delivery.address.domain.model;

import com.aliexpress.framework.pojo.MailingAddress;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/domain/model/CainiaoAddress;", "", "region", "Lcom/aliexpress/aer/delivery/address/domain/model/Region;", MailingAddress.NEED_UPDATE_CITY, "Lcom/aliexpress/aer/delivery/address/domain/model/City;", "postalCode", "", "<init>", "(Lcom/aliexpress/aer/delivery/address/domain/model/Region;Lcom/aliexpress/aer/delivery/address/domain/model/City;Ljava/lang/String;)V", "getRegion", "()Lcom/aliexpress/aer/delivery/address/domain/model/Region;", "getCity", "()Lcom/aliexpress/aer/delivery/address/domain/model/City;", "getPostalCode", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CainiaoAddress {

    @NotNull
    private final City city;

    @Nullable
    private final String postalCode;

    @NotNull
    private final Region region;

    public CainiaoAddress(@NotNull Region region, @NotNull City city, @Nullable String str) {
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(city, "city");
        this.region = region;
        this.city = city;
        this.postalCode = str;
    }

    public static /* synthetic */ CainiaoAddress copy$default(CainiaoAddress cainiaoAddress, Region region, City city, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            region = cainiaoAddress.region;
        }
        if ((i11 & 2) != 0) {
            city = cainiaoAddress.city;
        }
        if ((i11 & 4) != 0) {
            str = cainiaoAddress.postalCode;
        }
        return cainiaoAddress.copy(region, city, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Region getRegion() {
        return this.region;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final City getCity() {
        return this.city;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getPostalCode() {
        return this.postalCode;
    }

    @NotNull
    public final CainiaoAddress copy(@NotNull Region region, @NotNull City city, @Nullable String postalCode) {
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(city, "city");
        return new CainiaoAddress(region, city, postalCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CainiaoAddress)) {
            return false;
        }
        CainiaoAddress cainiaoAddress = (CainiaoAddress) other;
        return Intrinsics.areEqual(this.region, cainiaoAddress.region) && Intrinsics.areEqual(this.city, cainiaoAddress.city) && Intrinsics.areEqual(this.postalCode, cainiaoAddress.postalCode);
    }

    @NotNull
    public final City getCity() {
        return this.city;
    }

    @Nullable
    public final String getPostalCode() {
        return this.postalCode;
    }

    @NotNull
    public final Region getRegion() {
        return this.region;
    }

    public int hashCode() {
        int iHashCode = ((this.region.hashCode() * 31) + this.city.hashCode()) * 31;
        String str = this.postalCode;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "CainiaoAddress(region=" + this.region + ", city=" + this.city + ", postalCode=" + this.postalCode + ")";
    }
}

package com.aliexpress.aer.delivery.address.domain.model;

import com.aliexpress.framework.pojo.MailingAddress;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B{\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\u007f\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006-"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/domain/model/GeoAddress;", "", "country", "", "state", "region", MailingAddress.NEED_UPDATE_PROVINCE, MailingAddress.NEED_UPDATE_CITY, "zipCode", "settlement", "street", "house", "location", "Lcom/aliexpress/aer/delivery/address/domain/model/Location;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/delivery/address/domain/model/Location;)V", "getCountry", "()Ljava/lang/String;", "getState", "getRegion", "getProvince", "getCity", "getZipCode", "getSettlement", "getStreet", "getHouse", "getLocation", "()Lcom/aliexpress/aer/delivery/address/domain/model/Location;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class GeoAddress {

    @Nullable
    private final String city;

    @Nullable
    private final String country;

    @Nullable
    private final String house;

    @NotNull
    private final Location location;

    @Nullable
    private final String province;

    @Nullable
    private final String region;

    @Nullable
    private final String settlement;

    @Nullable
    private final String state;

    @Nullable
    private final String street;

    @Nullable
    private final String zipCode;

    public GeoAddress(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @NotNull Location location) {
        Intrinsics.checkNotNullParameter(location, "location");
        this.country = str;
        this.state = str2;
        this.region = str3;
        this.province = str4;
        this.city = str5;
        this.zipCode = str6;
        this.settlement = str7;
        this.street = str8;
        this.house = str9;
        this.location = location;
    }

    public static /* synthetic */ GeoAddress copy$default(GeoAddress geoAddress, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Location location, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = geoAddress.country;
        }
        if ((i11 & 2) != 0) {
            str2 = geoAddress.state;
        }
        if ((i11 & 4) != 0) {
            str3 = geoAddress.region;
        }
        if ((i11 & 8) != 0) {
            str4 = geoAddress.province;
        }
        if ((i11 & 16) != 0) {
            str5 = geoAddress.city;
        }
        if ((i11 & 32) != 0) {
            str6 = geoAddress.zipCode;
        }
        if ((i11 & 64) != 0) {
            str7 = geoAddress.settlement;
        }
        if ((i11 & 128) != 0) {
            str8 = geoAddress.street;
        }
        if ((i11 & 256) != 0) {
            str9 = geoAddress.house;
        }
        if ((i11 & 512) != 0) {
            location = geoAddress.location;
        }
        String str10 = str9;
        Location location2 = location;
        String str11 = str7;
        String str12 = str8;
        String str13 = str5;
        String str14 = str6;
        return geoAddress.copy(str, str2, str3, str4, str13, str14, str11, str12, str10, location2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final Location getLocation() {
        return this.location;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getState() {
        return this.state;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getProvince() {
        return this.province;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getZipCode() {
        return this.zipCode;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getSettlement() {
        return this.settlement;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getStreet() {
        return this.street;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getHouse() {
        return this.house;
    }

    @NotNull
    public final GeoAddress copy(@Nullable String country, @Nullable String state, @Nullable String region, @Nullable String province, @Nullable String city, @Nullable String zipCode, @Nullable String settlement, @Nullable String street, @Nullable String house, @NotNull Location location) {
        Intrinsics.checkNotNullParameter(location, "location");
        return new GeoAddress(country, state, region, province, city, zipCode, settlement, street, house, location);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeoAddress)) {
            return false;
        }
        GeoAddress geoAddress = (GeoAddress) other;
        return Intrinsics.areEqual(this.country, geoAddress.country) && Intrinsics.areEqual(this.state, geoAddress.state) && Intrinsics.areEqual(this.region, geoAddress.region) && Intrinsics.areEqual(this.province, geoAddress.province) && Intrinsics.areEqual(this.city, geoAddress.city) && Intrinsics.areEqual(this.zipCode, geoAddress.zipCode) && Intrinsics.areEqual(this.settlement, geoAddress.settlement) && Intrinsics.areEqual(this.street, geoAddress.street) && Intrinsics.areEqual(this.house, geoAddress.house) && Intrinsics.areEqual(this.location, geoAddress.location);
    }

    @Nullable
    public final String getCity() {
        return this.city;
    }

    @Nullable
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    public final String getHouse() {
        return this.house;
    }

    @NotNull
    public final Location getLocation() {
        return this.location;
    }

    @Nullable
    public final String getProvince() {
        return this.province;
    }

    @Nullable
    public final String getRegion() {
        return this.region;
    }

    @Nullable
    public final String getSettlement() {
        return this.settlement;
    }

    @Nullable
    public final String getState() {
        return this.state;
    }

    @Nullable
    public final String getStreet() {
        return this.street;
    }

    @Nullable
    public final String getZipCode() {
        return this.zipCode;
    }

    public int hashCode() {
        String str = this.country;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.state;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.region;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.province;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.city;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.zipCode;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.settlement;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.street;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.house;
        return ((iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31) + this.location.hashCode();
    }

    @NotNull
    public String toString() {
        return "GeoAddress(country=" + this.country + ", state=" + this.state + ", region=" + this.region + ", province=" + this.province + ", city=" + this.city + ", zipCode=" + this.zipCode + ", settlement=" + this.settlement + ", street=" + this.street + ", house=" + this.house + ", location=" + this.location + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ GeoAddress(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Location location, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        Location location2;
        String str10;
        str = (i11 & 1) != 0 ? null : str;
        str2 = (i11 & 2) != 0 ? null : str2;
        str3 = (i11 & 4) != 0 ? null : str3;
        str4 = (i11 & 8) != 0 ? null : str4;
        str5 = (i11 & 16) != 0 ? null : str5;
        str6 = (i11 & 32) != 0 ? null : str6;
        str7 = (i11 & 64) != 0 ? null : str7;
        str8 = (i11 & 128) != 0 ? null : str8;
        if ((i11 & 256) != 0) {
            location2 = location;
            str10 = null;
        } else {
            location2 = location;
            str10 = str9;
        }
        this(str, str2, str3, str4, str5, str6, str7, str8, str10, location2);
    }
}

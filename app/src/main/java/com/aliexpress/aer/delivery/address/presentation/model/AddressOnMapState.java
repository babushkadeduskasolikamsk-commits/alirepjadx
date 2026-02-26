package com.aliexpress.aer.delivery.address.presentation.model;

import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import com.aliexpress.framework.pojo.MailingAddress;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p780yg.AbstractC23211a;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\b\u0018\u00002\u00020\u0001:\u00010B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u000eHÆ\u0003Jw\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00061"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/presentation/model/AddressOnMapState;", "", "country", "", "state", "region", MailingAddress.NEED_UPDATE_PROVINCE, MailingAddress.NEED_UPDATE_CITY, "postalCode", "settlement", "street", "house", AddressConverterKt.EXTRA_APARTMENT, "geoPoint", "Lcom/aliexpress/aer/delivery/address/presentation/model/AddressOnMapState$GeoPoint;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/delivery/address/presentation/model/AddressOnMapState$GeoPoint;)V", "getCountry", "()Ljava/lang/String;", "getState", "getRegion", "getProvince", "getCity", "getPostalCode", "getSettlement", "getStreet", "getHouse", "getApartment", "getGeoPoint", "()Lcom/aliexpress/aer/delivery/address/presentation/model/AddressOnMapState$GeoPoint;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "GeoPoint", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AddressOnMapState {

    @SerializedName(AddressConverterKt.EXTRA_APARTMENT)
    @NotNull
    private final String apartment;

    @SerializedName(MailingAddress.NEED_UPDATE_CITY)
    @NotNull
    private final String city;

    @SerializedName("country")
    @NotNull
    private final String country;

    @SerializedName("geoPoint")
    @NotNull
    private final GeoPoint geoPoint;

    @SerializedName("house")
    @NotNull
    private final String house;

    @SerializedName("postalCode")
    @NotNull
    private final String postalCode;

    @SerializedName(MailingAddress.NEED_UPDATE_PROVINCE)
    @NotNull
    private final String province;

    @SerializedName("region")
    @NotNull
    private final String region;

    @SerializedName("settlement")
    @NotNull
    private final String settlement;

    @SerializedName("state")
    @NotNull
    private final String state;

    @SerializedName("street")
    @NotNull
    private final String street;

    @Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/presentation/model/AddressOnMapState$GeoPoint;", "", AddressConverterKt.EXTRA_LATITUDE, "", "lng", "<init>", "(DD)V", "getLat", "()D", "getLng", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class GeoPoint {

        @SerializedName(AddressConverterKt.EXTRA_LATITUDE)
        private final double lat;

        @SerializedName("lng")
        private final double lng;

        public GeoPoint(double d11, double d12) {
            this.lat = d11;
            this.lng = d12;
        }

        public static /* synthetic */ GeoPoint copy$default(GeoPoint geoPoint, double d11, double d12, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                d11 = geoPoint.lat;
            }
            if ((i11 & 2) != 0) {
                d12 = geoPoint.lng;
            }
            return geoPoint.copy(d11, d12);
        }

        /* renamed from: component1, reason: from getter */
        public final double getLat() {
            return this.lat;
        }

        /* renamed from: component2, reason: from getter */
        public final double getLng() {
            return this.lng;
        }

        @NotNull
        public final GeoPoint copy(double lat, double lng) {
            return new GeoPoint(lat, lng);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GeoPoint)) {
                return false;
            }
            GeoPoint geoPoint = (GeoPoint) other;
            return Double.compare(this.lat, geoPoint.lat) == 0 && Double.compare(this.lng, geoPoint.lng) == 0;
        }

        public final double getLat() {
            return this.lat;
        }

        public final double getLng() {
            return this.lng;
        }

        public int hashCode() {
            return (AbstractC23211a.m73543a(this.lat) * 31) + AbstractC23211a.m73543a(this.lng);
        }

        @NotNull
        public String toString() {
            return "GeoPoint(lat=" + this.lat + ", lng=" + this.lng + ")";
        }
    }

    public AddressOnMapState(@NotNull String country, @NotNull String state, @NotNull String region, @NotNull String province, @NotNull String city, @NotNull String postalCode, @NotNull String settlement, @NotNull String street, @NotNull String house, @NotNull String apartment, @NotNull GeoPoint geoPoint) {
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(province, "province");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(postalCode, "postalCode");
        Intrinsics.checkNotNullParameter(settlement, "settlement");
        Intrinsics.checkNotNullParameter(street, "street");
        Intrinsics.checkNotNullParameter(house, "house");
        Intrinsics.checkNotNullParameter(apartment, "apartment");
        Intrinsics.checkNotNullParameter(geoPoint, "geoPoint");
        this.country = country;
        this.state = state;
        this.region = region;
        this.province = province;
        this.city = city;
        this.postalCode = postalCode;
        this.settlement = settlement;
        this.street = street;
        this.house = house;
        this.apartment = apartment;
        this.geoPoint = geoPoint;
    }

    public static /* synthetic */ AddressOnMapState copy$default(AddressOnMapState addressOnMapState, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, GeoPoint geoPoint, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = addressOnMapState.country;
        }
        if ((i11 & 2) != 0) {
            str2 = addressOnMapState.state;
        }
        if ((i11 & 4) != 0) {
            str3 = addressOnMapState.region;
        }
        if ((i11 & 8) != 0) {
            str4 = addressOnMapState.province;
        }
        if ((i11 & 16) != 0) {
            str5 = addressOnMapState.city;
        }
        if ((i11 & 32) != 0) {
            str6 = addressOnMapState.postalCode;
        }
        if ((i11 & 64) != 0) {
            str7 = addressOnMapState.settlement;
        }
        if ((i11 & 128) != 0) {
            str8 = addressOnMapState.street;
        }
        if ((i11 & 256) != 0) {
            str9 = addressOnMapState.house;
        }
        if ((i11 & 512) != 0) {
            str10 = addressOnMapState.apartment;
        }
        if ((i11 & 1024) != 0) {
            geoPoint = addressOnMapState.geoPoint;
        }
        String str11 = str10;
        GeoPoint geoPoint2 = geoPoint;
        String str12 = str8;
        String str13 = str9;
        String str14 = str6;
        String str15 = str7;
        String str16 = str5;
        String str17 = str3;
        return addressOnMapState.copy(str, str2, str17, str4, str16, str14, str15, str12, str13, str11, geoPoint2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getApartment() {
        return this.apartment;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final GeoPoint getGeoPoint() {
        return this.geoPoint;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getState() {
        return this.state;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getProvince() {
        return this.province;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getPostalCode() {
        return this.postalCode;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getSettlement() {
        return this.settlement;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getStreet() {
        return this.street;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getHouse() {
        return this.house;
    }

    @NotNull
    public final AddressOnMapState copy(@NotNull String country, @NotNull String state, @NotNull String region, @NotNull String province, @NotNull String city, @NotNull String postalCode, @NotNull String settlement, @NotNull String street, @NotNull String house, @NotNull String apartment, @NotNull GeoPoint geoPoint) {
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(province, "province");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(postalCode, "postalCode");
        Intrinsics.checkNotNullParameter(settlement, "settlement");
        Intrinsics.checkNotNullParameter(street, "street");
        Intrinsics.checkNotNullParameter(house, "house");
        Intrinsics.checkNotNullParameter(apartment, "apartment");
        Intrinsics.checkNotNullParameter(geoPoint, "geoPoint");
        return new AddressOnMapState(country, state, region, province, city, postalCode, settlement, street, house, apartment, geoPoint);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressOnMapState)) {
            return false;
        }
        AddressOnMapState addressOnMapState = (AddressOnMapState) other;
        return Intrinsics.areEqual(this.country, addressOnMapState.country) && Intrinsics.areEqual(this.state, addressOnMapState.state) && Intrinsics.areEqual(this.region, addressOnMapState.region) && Intrinsics.areEqual(this.province, addressOnMapState.province) && Intrinsics.areEqual(this.city, addressOnMapState.city) && Intrinsics.areEqual(this.postalCode, addressOnMapState.postalCode) && Intrinsics.areEqual(this.settlement, addressOnMapState.settlement) && Intrinsics.areEqual(this.street, addressOnMapState.street) && Intrinsics.areEqual(this.house, addressOnMapState.house) && Intrinsics.areEqual(this.apartment, addressOnMapState.apartment) && Intrinsics.areEqual(this.geoPoint, addressOnMapState.geoPoint);
    }

    @NotNull
    public final String getApartment() {
        return this.apartment;
    }

    @NotNull
    public final String getCity() {
        return this.city;
    }

    @NotNull
    public final String getCountry() {
        return this.country;
    }

    @NotNull
    public final GeoPoint getGeoPoint() {
        return this.geoPoint;
    }

    @NotNull
    public final String getHouse() {
        return this.house;
    }

    @NotNull
    public final String getPostalCode() {
        return this.postalCode;
    }

    @NotNull
    public final String getProvince() {
        return this.province;
    }

    @NotNull
    public final String getRegion() {
        return this.region;
    }

    @NotNull
    public final String getSettlement() {
        return this.settlement;
    }

    @NotNull
    public final String getState() {
        return this.state;
    }

    @NotNull
    public final String getStreet() {
        return this.street;
    }

    public int hashCode() {
        return (((((((((((((((((((this.country.hashCode() * 31) + this.state.hashCode()) * 31) + this.region.hashCode()) * 31) + this.province.hashCode()) * 31) + this.city.hashCode()) * 31) + this.postalCode.hashCode()) * 31) + this.settlement.hashCode()) * 31) + this.street.hashCode()) * 31) + this.house.hashCode()) * 31) + this.apartment.hashCode()) * 31) + this.geoPoint.hashCode();
    }

    @NotNull
    public String toString() {
        return "AddressOnMapState(country=" + this.country + ", state=" + this.state + ", region=" + this.region + ", province=" + this.province + ", city=" + this.city + ", postalCode=" + this.postalCode + ", settlement=" + this.settlement + ", street=" + this.street + ", house=" + this.house + ", apartment=" + this.apartment + ", geoPoint=" + this.geoPoint + ")";
    }
}

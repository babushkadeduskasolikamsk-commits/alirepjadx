package com.aliexpress.aer.delivery.address.data.request;

import androidx.annotation.Keep;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.delivery.address.data.model.UpdateAddressResponse;
import gh.AbstractC14850c;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;
import p780yg.AbstractC23211a;
import ph.AbstractC20196j;

/* loaded from: classes4.dex */
public final class UpdateAddressRequest extends AbstractC14850c {

    /* renamed from: d */
    public final Class f18481d;

    /* renamed from: e */
    public final Task.Post f18482e;

    @Keep
    @Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001/Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u000eHÆ\u0003Jw\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00060"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/data/request/UpdateAddressRequest$Body;", "", "addressId", "", CommonUrlParts.LOCALE, "", "countryCode", "postalCode", "regionName", "cityName", "street", "house", "houseroom", "geoPoint", "Lcom/aliexpress/aer/delivery/address/data/request/UpdateAddressRequest$Body$GeoPoint;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/delivery/address/data/request/UpdateAddressRequest$Body$GeoPoint;)V", "getAddressId", "()J", "getLocale", "()Ljava/lang/String;", "getCountryCode", "getPostalCode", "getRegionName", "getCityName", "getStreet", "getHouse", "getHouseroom", "getGeoPoint", "()Lcom/aliexpress/aer/delivery/address/data/request/UpdateAddressRequest$Body$GeoPoint;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "GeoPoint", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Body {
        private final long addressId;

        @Nullable
        private final String cityName;

        @NotNull
        private final String countryCode;

        @NotNull
        private final GeoPoint geoPoint;

        @Nullable
        private final String house;

        @Nullable
        private final String houseroom;

        @NotNull
        private final String locale;

        @NotNull
        private final String postalCode;

        @Nullable
        private final String regionName;

        @Nullable
        private final String street;

        @Keep
        @Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/data/request/UpdateAddressRequest$Body$GeoPoint;", "", "latitude", "", "longitude", "<init>", "(DD)V", "getLatitude", "()D", "getLongitude", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class GeoPoint {
            private final double latitude;
            private final double longitude;

            public GeoPoint(double d11, double d12) {
                this.latitude = d11;
                this.longitude = d12;
            }

            public static /* synthetic */ GeoPoint copy$default(GeoPoint geoPoint, double d11, double d12, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    d11 = geoPoint.latitude;
                }
                if ((i11 & 2) != 0) {
                    d12 = geoPoint.longitude;
                }
                return geoPoint.copy(d11, d12);
            }

            /* renamed from: component1, reason: from getter */
            public final double getLatitude() {
                return this.latitude;
            }

            /* renamed from: component2, reason: from getter */
            public final double getLongitude() {
                return this.longitude;
            }

            @NotNull
            public final GeoPoint copy(double latitude, double longitude) {
                return new GeoPoint(latitude, longitude);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GeoPoint)) {
                    return false;
                }
                GeoPoint geoPoint = (GeoPoint) other;
                return Double.compare(this.latitude, geoPoint.latitude) == 0 && Double.compare(this.longitude, geoPoint.longitude) == 0;
            }

            public final double getLatitude() {
                return this.latitude;
            }

            public final double getLongitude() {
                return this.longitude;
            }

            public int hashCode() {
                return (AbstractC23211a.m73543a(this.latitude) * 31) + AbstractC23211a.m73543a(this.longitude);
            }

            @NotNull
            public String toString() {
                return "GeoPoint(latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
            }
        }

        public Body(long j11, @NotNull String locale, @NotNull String countryCode, @NotNull String postalCode, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @NotNull GeoPoint geoPoint) {
            Intrinsics.checkNotNullParameter(locale, "locale");
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(postalCode, "postalCode");
            Intrinsics.checkNotNullParameter(geoPoint, "geoPoint");
            this.addressId = j11;
            this.locale = locale;
            this.countryCode = countryCode;
            this.postalCode = postalCode;
            this.regionName = str;
            this.cityName = str2;
            this.street = str3;
            this.house = str4;
            this.houseroom = str5;
            this.geoPoint = geoPoint;
        }

        public static /* synthetic */ Body copy$default(Body body, long j11, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, GeoPoint geoPoint, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                j11 = body.addressId;
            }
            long j12 = j11;
            if ((i11 & 2) != 0) {
                str = body.locale;
            }
            return body.copy(j12, str, (i11 & 4) != 0 ? body.countryCode : str2, (i11 & 8) != 0 ? body.postalCode : str3, (i11 & 16) != 0 ? body.regionName : str4, (i11 & 32) != 0 ? body.cityName : str5, (i11 & 64) != 0 ? body.street : str6, (i11 & 128) != 0 ? body.house : str7, (i11 & 256) != 0 ? body.houseroom : str8, (i11 & 512) != 0 ? body.geoPoint : geoPoint);
        }

        /* renamed from: component1, reason: from getter */
        public final long getAddressId() {
            return this.addressId;
        }

        @NotNull
        /* renamed from: component10, reason: from getter */
        public final GeoPoint getGeoPoint() {
            return this.geoPoint;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getLocale() {
            return this.locale;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getCountryCode() {
            return this.countryCode;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final String getPostalCode() {
            return this.postalCode;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final String getRegionName() {
            return this.regionName;
        }

        @Nullable
        /* renamed from: component6, reason: from getter */
        public final String getCityName() {
            return this.cityName;
        }

        @Nullable
        /* renamed from: component7, reason: from getter */
        public final String getStreet() {
            return this.street;
        }

        @Nullable
        /* renamed from: component8, reason: from getter */
        public final String getHouse() {
            return this.house;
        }

        @Nullable
        /* renamed from: component9, reason: from getter */
        public final String getHouseroom() {
            return this.houseroom;
        }

        @NotNull
        public final Body copy(long addressId, @NotNull String locale, @NotNull String countryCode, @NotNull String postalCode, @Nullable String regionName, @Nullable String cityName, @Nullable String street, @Nullable String house, @Nullable String houseroom, @NotNull GeoPoint geoPoint) {
            Intrinsics.checkNotNullParameter(locale, "locale");
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(postalCode, "postalCode");
            Intrinsics.checkNotNullParameter(geoPoint, "geoPoint");
            return new Body(addressId, locale, countryCode, postalCode, regionName, cityName, street, house, houseroom, geoPoint);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Body)) {
                return false;
            }
            Body body = (Body) other;
            return this.addressId == body.addressId && Intrinsics.areEqual(this.locale, body.locale) && Intrinsics.areEqual(this.countryCode, body.countryCode) && Intrinsics.areEqual(this.postalCode, body.postalCode) && Intrinsics.areEqual(this.regionName, body.regionName) && Intrinsics.areEqual(this.cityName, body.cityName) && Intrinsics.areEqual(this.street, body.street) && Intrinsics.areEqual(this.house, body.house) && Intrinsics.areEqual(this.houseroom, body.houseroom) && Intrinsics.areEqual(this.geoPoint, body.geoPoint);
        }

        public final long getAddressId() {
            return this.addressId;
        }

        @Nullable
        public final String getCityName() {
            return this.cityName;
        }

        @NotNull
        public final String getCountryCode() {
            return this.countryCode;
        }

        @NotNull
        public final GeoPoint getGeoPoint() {
            return this.geoPoint;
        }

        @Nullable
        public final String getHouse() {
            return this.house;
        }

        @Nullable
        public final String getHouseroom() {
            return this.houseroom;
        }

        @NotNull
        public final String getLocale() {
            return this.locale;
        }

        @NotNull
        public final String getPostalCode() {
            return this.postalCode;
        }

        @Nullable
        public final String getRegionName() {
            return this.regionName;
        }

        @Nullable
        public final String getStreet() {
            return this.street;
        }

        public int hashCode() {
            int iM126a = ((((((AbstractC0051k.m126a(this.addressId) * 31) + this.locale.hashCode()) * 31) + this.countryCode.hashCode()) * 31) + this.postalCode.hashCode()) * 31;
            String str = this.regionName;
            int iHashCode = (iM126a + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.cityName;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.street;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.house;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.houseroom;
            return ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.geoPoint.hashCode();
        }

        @NotNull
        public String toString() {
            return "Body(addressId=" + this.addressId + ", locale=" + this.locale + ", countryCode=" + this.countryCode + ", postalCode=" + this.postalCode + ", regionName=" + this.regionName + ", cityName=" + this.cityName + ", street=" + this.street + ", house=" + this.house + ", houseroom=" + this.houseroom + ", geoPoint=" + this.geoPoint + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.delivery.address.data.request.UpdateAddressRequest$a */
    public static final class C5366a implements Function1 {

        /* renamed from: com.aliexpress.aer.delivery.address.data.request.UpdateAddressRequest$a$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-jsonapi/bl/maps/v1/address/app/update-address";
            }
        }

        /* renamed from: a */
        public final void m21768a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m21768a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public UpdateAddressRequest(Body body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f18481d = UpdateAddressResponse.class;
        this.f18482e = AbstractC20196j.m64681f(this, body);
        m52098a(new C5366a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f18482e;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f18481d;
    }
}

package com.aliexpress.aer.delivery.address.data.request;

import androidx.annotation.Keep;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.delivery.address.data.model.CreatePartialAddressLightResponse;
import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import gh.AbstractC14850c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p780yg.AbstractC23211a;
import ph.AbstractC20196j;

/* loaded from: classes4.dex */
public final class CreatePartialAddressLightRequest extends AbstractC14850c {

    /* renamed from: d */
    public final Class f18471d;

    /* renamed from: e */
    public final Task.Post f18472e;

    @Keep
    @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001bB+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/data/request/CreatePartialAddressLightRequest$Body;", "", "postalCode", "", AddressConverterKt.EXTRA_APARTMENT, "countryCode", "gps", "Lcom/aliexpress/aer/delivery/address/data/request/CreatePartialAddressLightRequest$Body$Gps;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/delivery/address/data/request/CreatePartialAddressLightRequest$Body$Gps;)V", "getPostalCode", "()Ljava/lang/String;", "getApartment", "getCountryCode", "getGps", "()Lcom/aliexpress/aer/delivery/address/data/request/CreatePartialAddressLightRequest$Body$Gps;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Gps", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Body {

        @Nullable
        private final String apartment;

        @NotNull
        private final String countryCode;

        @NotNull
        private final Gps gps;

        @Nullable
        private final String postalCode;

        @Keep
        @Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/data/request/CreatePartialAddressLightRequest$Body$Gps;", "", "latitude", "", "longitude", "<init>", "(DD)V", "getLatitude", "()D", "getLongitude", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class Gps {
            private final double latitude;
            private final double longitude;

            public Gps(double d11, double d12) {
                this.latitude = d11;
                this.longitude = d12;
            }

            public static /* synthetic */ Gps copy$default(Gps gps, double d11, double d12, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    d11 = gps.latitude;
                }
                if ((i11 & 2) != 0) {
                    d12 = gps.longitude;
                }
                return gps.copy(d11, d12);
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
            public final Gps copy(double latitude, double longitude) {
                return new Gps(latitude, longitude);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Gps)) {
                    return false;
                }
                Gps gps = (Gps) other;
                return Double.compare(this.latitude, gps.latitude) == 0 && Double.compare(this.longitude, gps.longitude) == 0;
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
                return "Gps(latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
            }
        }

        public Body(@Nullable String str, @Nullable String str2, @NotNull String countryCode, @NotNull Gps gps) {
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(gps, "gps");
            this.postalCode = str;
            this.apartment = str2;
            this.countryCode = countryCode;
            this.gps = gps;
        }

        public static /* synthetic */ Body copy$default(Body body, String str, String str2, String str3, Gps gps, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = body.postalCode;
            }
            if ((i11 & 2) != 0) {
                str2 = body.apartment;
            }
            if ((i11 & 4) != 0) {
                str3 = body.countryCode;
            }
            if ((i11 & 8) != 0) {
                gps = body.gps;
            }
            return body.copy(str, str2, str3, gps);
        }

        @Nullable
        /* renamed from: component1, reason: from getter */
        public final String getPostalCode() {
            return this.postalCode;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final String getApartment() {
            return this.apartment;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getCountryCode() {
            return this.countryCode;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final Gps getGps() {
            return this.gps;
        }

        @NotNull
        public final Body copy(@Nullable String postalCode, @Nullable String apartment, @NotNull String countryCode, @NotNull Gps gps) {
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(gps, "gps");
            return new Body(postalCode, apartment, countryCode, gps);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Body)) {
                return false;
            }
            Body body = (Body) other;
            return Intrinsics.areEqual(this.postalCode, body.postalCode) && Intrinsics.areEqual(this.apartment, body.apartment) && Intrinsics.areEqual(this.countryCode, body.countryCode) && Intrinsics.areEqual(this.gps, body.gps);
        }

        @Nullable
        public final String getApartment() {
            return this.apartment;
        }

        @NotNull
        public final String getCountryCode() {
            return this.countryCode;
        }

        @NotNull
        public final Gps getGps() {
            return this.gps;
        }

        @Nullable
        public final String getPostalCode() {
            return this.postalCode;
        }

        public int hashCode() {
            String str = this.postalCode;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.apartment;
            return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.countryCode.hashCode()) * 31) + this.gps.hashCode();
        }

        @NotNull
        public String toString() {
            return "Body(postalCode=" + this.postalCode + ", apartment=" + this.apartment + ", countryCode=" + this.countryCode + ", gps=" + this.gps + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.delivery.address.data.request.CreatePartialAddressLightRequest$a */
    public static final class C5361a implements Function1 {

        /* renamed from: com.aliexpress.aer.delivery.address.data.request.CreatePartialAddressLightRequest$a$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-jsonapi/bl/maps/v1/address/create-address-light";
            }
        }

        /* renamed from: a */
        public final void m21753a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m21753a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public CreatePartialAddressLightRequest(Body body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f18471d = CreatePartialAddressLightResponse.class;
        this.f18472e = AbstractC20196j.m64681f(this, body);
        m52098a(new C5361a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f18472e;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f18471d;
    }
}

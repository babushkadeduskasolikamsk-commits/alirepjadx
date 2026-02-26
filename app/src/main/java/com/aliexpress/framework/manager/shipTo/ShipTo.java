package com.aliexpress.framework.manager.shipTo;

import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import com.aliexpress.framework.manager.shipTo.City;
import com.aliexpress.framework.manager.shipTo.Coordinates;
import com.aliexpress.framework.manager.shipTo.Country;
import com.aliexpress.framework.manager.shipTo.Region;
import com.aliexpress.framework.pojo.MailingAddress;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22109g2;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0007\u0018\u0000 <2\u00020\u0001:\u0003)%<BM\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fBa\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0014J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0010H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b)\u0010/R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u00100\u001a\u0004\b-\u00101R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b2\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b+\u00103\u001a\u0004\b4\u0010$R\u0019\u0010\r\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b4\u00103\u001a\u0004\b%\u0010$R\u0011\u00107\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b5\u00106R\u0011\u00109\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b8\u00106R\u0011\u0010;\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b:\u00106¨\u0006="}, m57991d2 = {"Lcom/aliexpress/framework/manager/shipTo/ShipTo;", "", "Lcom/aliexpress/framework/manager/shipTo/Country;", "country", "Lcom/aliexpress/framework/manager/shipTo/Region;", "region", "Lcom/aliexpress/framework/manager/shipTo/City;", MailingAddress.NEED_UPDATE_CITY, "Lcom/aliexpress/framework/manager/shipTo/Coordinates;", "coordinates", "", "postalCode", "street", AddressConverterKt.EXTRA_APARTMENT, "<init>", "(Lcom/aliexpress/framework/manager/shipTo/Country;Lcom/aliexpress/framework/manager/shipTo/Region;Lcom/aliexpress/framework/manager/shipTo/City;Lcom/aliexpress/framework/manager/shipTo/Coordinates;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lua0/q2;", "serializationConstructorMarker", "(ILcom/aliexpress/framework/manager/shipTo/Country;Lcom/aliexpress/framework/manager/shipTo/Region;Lcom/aliexpress/framework/manager/shipTo/City;Lcom/aliexpress/framework/manager/shipTo/Coordinates;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "k", "(Lcom/aliexpress/framework/manager/shipTo/ShipTo;Lta0/d;Lsa0/f;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Lcom/aliexpress/framework/manager/shipTo/Country;", "d", "()Lcom/aliexpress/framework/manager/shipTo/Country;", "b", "Lcom/aliexpress/framework/manager/shipTo/Region;", "f", "()Lcom/aliexpress/framework/manager/shipTo/Region;", "c", "Lcom/aliexpress/framework/manager/shipTo/City;", "()Lcom/aliexpress/framework/manager/shipTo/City;", "Lcom/aliexpress/framework/manager/shipTo/Coordinates;", "()Lcom/aliexpress/framework/manager/shipTo/Coordinates;", "e", "Ljava/lang/String;", "g", "i", "()Z", "isRu", "j", "isUz", "h", "isBy", "Companion", "shipto_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes.dex */
public final class ShipTo {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Country country;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Region region;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final City city;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Coordinates coordinates;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String postalCode;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String street;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String apartment;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/framework/manager/shipTo/ShipTo$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/aliexpress/framework/manager/shipTo/ShipTo;", "serializer", "()Lqa0/b;", "shipto_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C7938a.f24485a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.aliexpress.framework.manager.shipTo.ShipTo$a */
    public /* synthetic */ class C7938a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C7938a f24485a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C7938a c7938a = new C7938a();
            f24485a = c7938a;
            C22109g2 c22109g2 = new C22109g2("com.aliexpress.framework.manager.shipTo.ShipTo", c7938a, 7);
            c22109g2.m70506o("country", false);
            c22109g2.m70506o("region", false);
            c22109g2.m70506o(MailingAddress.NEED_UPDATE_CITY, false);
            c22109g2.m70506o("coordinates", false);
            c22109g2.m70506o("postalCode", false);
            c22109g2.m70506o("street", false);
            c22109g2.m70506o(AddressConverterKt.EXTRA_APARTMENT, false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ShipTo deserialize(InterfaceC21831e decoder) {
            int i11;
            String str;
            Country country;
            Region region;
            City city;
            Coordinates coordinates;
            String str2;
            String str3;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            int i12 = 6;
            Country country2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                Country country3 = (Country) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, Country.C7935a.f24474a, null);
                Region region2 = (Region) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, Region.C7937a.f24477a, null);
                City city2 = (City) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, City.C7933a.f24468a, null);
                Coordinates coordinates2 = (Coordinates) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, Coordinates.C7934a.f24471a, null);
                C22180v2 c22180v2 = C22180v2.f65818a;
                String str4 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, c22180v2, null);
                String str5 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 5, c22180v2, null);
                country = country3;
                str = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 6, c22180v2, null);
                str3 = str5;
                coordinates = coordinates2;
                str2 = str4;
                city = city2;
                region = region2;
                i11 = 127;
            } else {
                String str6 = null;
                Region region3 = null;
                City city3 = null;
                Coordinates coordinates3 = null;
                String str7 = null;
                String str8 = null;
                int i13 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    switch (iMo60093w) {
                        case -1:
                            i12 = 6;
                            z11 = false;
                        case 0:
                            country2 = (Country) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, Country.C7935a.f24474a, country2);
                            i13 |= 1;
                            i12 = 6;
                        case 1:
                            region3 = (Region) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, Region.C7937a.f24477a, region3);
                            i13 |= 2;
                            i12 = 6;
                        case 2:
                            city3 = (City) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, City.C7933a.f24468a, city3);
                            i13 |= 4;
                        case 3:
                            coordinates3 = (Coordinates) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, Coordinates.C7934a.f24471a, coordinates3);
                            i13 |= 8;
                        case 4:
                            str7 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, C22180v2.f65818a, str7);
                            i13 |= 16;
                        case 5:
                            str8 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 5, C22180v2.f65818a, str8);
                            i13 |= 32;
                        case 6:
                            str6 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, i12, C22180v2.f65818a, str6);
                            i13 |= 64;
                        default:
                            throw new UnknownFieldException(iMo60093w);
                    }
                }
                i11 = i13;
                str = str6;
                country = country2;
                region = region3;
                city = city3;
                coordinates = coordinates3;
                str2 = str7;
                str3 = str8;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new ShipTo(i11, country, region, city, coordinates, str2, str3, str, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, ShipTo value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            ShipTo.m29905k(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b interfaceC20417bM66310u = AbstractC20722a.m66310u(Region.C7937a.f24477a);
            InterfaceC20417b interfaceC20417bM66310u2 = AbstractC20722a.m66310u(City.C7933a.f24468a);
            InterfaceC20417b interfaceC20417bM66310u3 = AbstractC20722a.m66310u(Coordinates.C7934a.f24471a);
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{Country.C7935a.f24474a, interfaceC20417bM66310u, interfaceC20417bM66310u2, interfaceC20417bM66310u3, AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2)};
        }

        @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
        public final InterfaceC21492f getDescriptor() {
            return descriptor;
        }

        @Override // ua0.InterfaceC22137m0
        public InterfaceC20417b[] typeParametersSerializers() {
            return InterfaceC22137m0.a.m70582a(this);
        }
    }

    /* renamed from: com.aliexpress.framework.manager.shipTo.ShipTo$b */
    public static final class C7939b {

        /* renamed from: a */
        public Country f24486a;

        /* renamed from: b */
        public Region f24487b;

        /* renamed from: c */
        public City f24488c;

        /* renamed from: d */
        public Coordinates f24489d;

        /* renamed from: e */
        public String f24490e;

        /* renamed from: f */
        public String f24491f;

        /* renamed from: g */
        public String f24492g;

        /* renamed from: a */
        public final ShipTo m29918a() {
            if (this.f24486a == null) {
                throw new IllegalStateException("Country can not be null");
            }
            if (this.f24487b == null && this.f24488c != null) {
                this.f24488c = null;
            }
            Country country = this.f24486a;
            Intrinsics.checkNotNull(country);
            return new ShipTo(country, this.f24487b, this.f24488c, this.f24489d, this.f24490e, this.f24491f, this.f24492g, null);
        }

        /* renamed from: b */
        public final C7939b m29919b(String str) {
            this.f24492g = str;
            return this;
        }

        /* renamed from: c */
        public final C7939b m29920c(City city) {
            this.f24488c = city;
            return this;
        }

        /* renamed from: d */
        public final C7939b m29921d(String str, String str2) {
            m29920c(str != null ? new City(str, str2) : null);
            return this;
        }

        /* renamed from: e */
        public final C7939b m29922e(Coordinates coordinates) {
            this.f24489d = coordinates;
            return this;
        }

        /* renamed from: f */
        public final C7939b m29923f(Double d11, Double d12) {
            m29922e((d11 == null || d12 == null) ? null : new Coordinates(d11.doubleValue(), d12.doubleValue()));
            return this;
        }

        /* renamed from: g */
        public final C7939b m29924g(Country country) {
            Intrinsics.checkNotNullParameter(country, "country");
            this.f24486a = country;
            return this;
        }

        /* renamed from: h */
        public final C7939b m29925h(String countryCode, String str) {
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            return m29924g(new Country(countryCode, str));
        }

        /* renamed from: i */
        public final C7939b m29926i(String str) {
            this.f24490e = str;
            return this;
        }

        /* renamed from: j */
        public final C7939b m29927j(Region region) {
            this.f24487b = region;
            return this;
        }

        /* renamed from: k */
        public final C7939b m29928k(String str, String str2) {
            m29927j(str != null ? new Region(str, str2) : null);
            return this;
        }

        /* renamed from: l */
        public final C7939b m29929l(String str) {
            this.f24491f = str;
            return this;
        }
    }

    public /* synthetic */ ShipTo(Country country, Region region, City city, Coordinates coordinates, String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(country, region, city, coordinates, str, str2, str3);
    }

    /* renamed from: k */
    public static final /* synthetic */ void m29905k(ShipTo self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69755k(serialDesc, 0, Country.C7935a.f24474a, self.country);
        output.mo60156D(serialDesc, 1, Region.C7937a.f24477a, self.region);
        output.mo60156D(serialDesc, 2, City.C7933a.f24468a, self.city);
        output.mo60156D(serialDesc, 3, Coordinates.C7934a.f24471a, self.coordinates);
        C22180v2 c22180v2 = C22180v2.f65818a;
        output.mo60156D(serialDesc, 4, c22180v2, self.postalCode);
        output.mo60156D(serialDesc, 5, c22180v2, self.street);
        output.mo60156D(serialDesc, 6, c22180v2, self.apartment);
    }

    /* renamed from: a, reason: from getter */
    public final String getApartment() {
        return this.apartment;
    }

    /* renamed from: b, reason: from getter */
    public final City getCity() {
        return this.city;
    }

    /* renamed from: c, reason: from getter */
    public final Coordinates getCoordinates() {
        return this.coordinates;
    }

    /* renamed from: d, reason: from getter */
    public final Country getCountry() {
        return this.country;
    }

    /* renamed from: e, reason: from getter */
    public final String getPostalCode() {
        return this.postalCode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShipTo)) {
            return false;
        }
        ShipTo shipTo = (ShipTo) other;
        if (!Intrinsics.areEqual(this.country.getIsoCode(), shipTo.country.getIsoCode())) {
            return false;
        }
        Region region = this.region;
        String strM29901a = region != null ? region.getCode() : null;
        Region region2 = shipTo.region;
        if (!Intrinsics.areEqual(strM29901a, region2 != null ? region2.getCode() : null)) {
            return false;
        }
        City city = this.city;
        String strM29885a = city != null ? city.getCode() : null;
        City city2 = shipTo.city;
        return Intrinsics.areEqual(strM29885a, city2 != null ? city2.getCode() : null) && Intrinsics.areEqual(this.coordinates, shipTo.coordinates) && Intrinsics.areEqual(this.postalCode, shipTo.postalCode) && Intrinsics.areEqual(this.street, shipTo.street) && Intrinsics.areEqual(this.apartment, shipTo.apartment);
    }

    /* renamed from: f, reason: from getter */
    public final Region getRegion() {
        return this.region;
    }

    /* renamed from: g, reason: from getter */
    public final String getStreet() {
        return this.street;
    }

    /* renamed from: h */
    public final boolean m29913h() {
        return Intrinsics.areEqual(this.country.getIsoCode(), JvCountry.BELARUS.getIsoCode());
    }

    public int hashCode() {
        String strM29885a;
        String strM29901a;
        int iHashCode = this.country.getIsoCode().hashCode() * 31;
        Region region = this.region;
        int iHashCode2 = (iHashCode + ((region == null || (strM29901a = region.getCode()) == null) ? 0 : strM29901a.hashCode())) * 31;
        City city = this.city;
        int iHashCode3 = (iHashCode2 + ((city == null || (strM29885a = city.getCode()) == null) ? 0 : strM29885a.hashCode())) * 31;
        Coordinates coordinates = this.coordinates;
        int iHashCode4 = (iHashCode3 + (coordinates != null ? coordinates.hashCode() : 0)) * 31;
        String str = this.postalCode;
        int iHashCode5 = (iHashCode4 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.street;
        int iHashCode6 = (iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.apartment;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    /* renamed from: i */
    public final boolean m29914i() {
        return Intrinsics.areEqual(this.country.getIsoCode(), JvCountry.RUSSIA.getIsoCode());
    }

    /* renamed from: j */
    public final boolean m29915j() {
        return Intrinsics.areEqual(this.country.getIsoCode(), JvCountry.UZBEKISTAN.getIsoCode());
    }

    public String toString() {
        return "ShipTo(country=" + this.country + ", region=" + this.region + ", city=" + this.city + ", coordinates=" + this.coordinates + ", postalCode=" + this.postalCode + ", street=" + this.street + ", apartment=" + this.apartment + ")";
    }

    public /* synthetic */ ShipTo(int i11, Country country, Region region, City city, Coordinates coordinates, String str, String str2, String str3, AbstractC22159q2 abstractC22159q2) {
        if (127 != (i11 & 127)) {
            AbstractC22084b2.m70440a(i11, 127, C7938a.f24485a.getDescriptor());
        }
        this.country = country;
        this.region = region;
        this.city = city;
        this.coordinates = coordinates;
        this.postalCode = str;
        this.street = str2;
        this.apartment = str3;
    }

    public ShipTo(Country country, Region region, City city, Coordinates coordinates, String str, String str2, String str3) {
        this.country = country;
        this.region = region;
        this.city = city;
        this.coordinates = coordinates;
        this.postalCode = str;
        this.street = str2;
        this.apartment = str3;
    }
}

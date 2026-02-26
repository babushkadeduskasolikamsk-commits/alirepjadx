package com.aliexpress.aer.delivery.address.presentation.model;

import android.content.res.Resources;
import com.aliexpress.aer.delivery.address.domain.C5388h;
import com.aliexpress.aer.delivery.address.domain.model.Address;
import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import com.aliexpress.aer.delivery.address.presentation.model.AddressOnMapState;
import com.aliexpress.aer.delivery.address.presentation.model.NotificationType;
import com.yandex.mapkit.map.CameraUpdateReason;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p624ti.AbstractC21879f;

@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a5\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a-\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m57991d2 = {"Lcom/yandex/mapkit/map/CameraUpdateReason;", "Lcom/aliexpress/aer/delivery/address/presentation/model/LocationChangeReason;", "toLocationChangeReason", "(Lcom/yandex/mapkit/map/CameraUpdateReason;)Lcom/aliexpress/aer/delivery/address/presentation/model/LocationChangeReason;", "Lcom/aliexpress/aer/delivery/address/presentation/model/NotificationType;", "Landroid/content/res/Resources;", "resources", "Lcom/aliexpress/aer/delivery/address/presentation/model/NotificationVo;", "toVo", "(Lcom/aliexpress/aer/delivery/address/presentation/model/NotificationType;Landroid/content/res/Resources;)Lcom/aliexpress/aer/delivery/address/presentation/model/NotificationVo;", "", "addressId", "", "", "", "createManualAddressFormScreenParams", "(Ljava/lang/Long;)Ljava/util/Map;", "Lcom/aliexpress/aer/delivery/address/domain/h;", "jvCountryManager", "Lcom/aliexpress/aer/delivery/address/domain/model/Address;", "address", "createInternationalAddressScreenParams", "(Lcom/aliexpress/aer/delivery/address/domain/h;Ljava/lang/Long;Lcom/aliexpress/aer/delivery/address/domain/model/Address;)Ljava/util/Map;", "createSuggestScreenParams", "(Ljava/lang/Long;Lcom/aliexpress/aer/delivery/address/domain/model/Address;)Ljava/util/Map;", "module-delivery-address_release"}, m57992k = 2, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nConverters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Converters.kt\ncom/aliexpress/aer/delivery/address/presentation/model/ConvertersKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n"})
/* loaded from: classes4.dex */
public final class ConvertersKt {

    @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CameraUpdateReason.values().length];
            try {
                iArr[CameraUpdateReason.GESTURES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraUpdateReason.APPLICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final Map<String, Object> createInternationalAddressScreenParams(@NotNull C5388h jvCountryManager, @Nullable Long l11, @NotNull Address address) {
        String strM21806a;
        Intrinsics.checkNotNullParameter(jvCountryManager, "jvCountryManager");
        Intrinsics.checkNotNullParameter(address, "address");
        Map<String, Object> mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.m57998to(AddressConverterKt.EXTRA_LATITUDE, Double.valueOf(address.getGeoAddress().getLocation().getLatitude())), TuplesKt.m57998to(AddressConverterKt.EXTRA_LONGITUDE, Double.valueOf(address.getGeoAddress().getLocation().getLongitude())));
        String country = address.getGeoAddress().getCountry();
        if (country != null && (strM21806a = jvCountryManager.m21806a(country)) != null) {
            mapMutableMapOf.put("country", strM21806a);
        }
        String zipCode = address.getGeoAddress().getZipCode();
        if (zipCode != null) {
            mapMutableMapOf.put("postal_code", zipCode);
        }
        String apartment = address.getApartment();
        if (apartment != null) {
            mapMutableMapOf.put(AddressConverterKt.EXTRA_APARTMENT, apartment);
        }
        if (l11 != null) {
            mapMutableMapOf.put("addressId", Long.valueOf(l11.longValue()));
        }
        return mapMutableMapOf;
    }

    @NotNull
    public static final Map<String, Object> createManualAddressFormScreenParams(@Nullable Long l11) {
        Map<String, Object> mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.m57998to("isAddressForm", Boolean.TRUE));
        if (l11 != null) {
            mapMutableMapOf.put("addressId", Long.valueOf(l11.longValue()));
        }
        return mapMutableMapOf;
    }

    @NotNull
    public static final Map<String, Object> createSuggestScreenParams(@Nullable Long l11, @NotNull Address address) {
        Intrinsics.checkNotNullParameter(address, "address");
        String country = address.getGeoAddress().getCountry();
        if (country == null) {
            country = "";
        }
        String state = address.getGeoAddress().getState();
        if (state == null) {
            state = "";
        }
        String region = address.getGeoAddress().getRegion();
        if (region == null) {
            region = "";
        }
        String province = address.getGeoAddress().getProvince();
        if (province == null) {
            province = "";
        }
        String city = address.getGeoAddress().getCity();
        if (city == null) {
            city = "";
        }
        String zipCode = address.getGeoAddress().getZipCode();
        if (zipCode == null) {
            zipCode = "";
        }
        String settlement = address.getGeoAddress().getSettlement();
        if (settlement == null) {
            settlement = "";
        }
        String street = address.getGeoAddress().getStreet();
        if (street == null) {
            street = "";
        }
        String house = address.getGeoAddress().getHouse();
        if (house == null) {
            house = "";
        }
        String apartment = address.getApartment();
        if (apartment == null) {
            apartment = "";
        }
        Map<String, Object> mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.m57998to("addressOnMapState", new AddressOnMapState(country, state, region, province, city, zipCode, settlement, street, house, apartment, new AddressOnMapState.GeoPoint(address.getGeoAddress().getLocation().getLatitude(), address.getGeoAddress().getLocation().getLongitude()))));
        if (l11 != null) {
            mapMutableMapOf.put("addressId", Long.valueOf(l11.longValue()));
        }
        return mapMutableMapOf;
    }

    @NotNull
    public static final LocationChangeReason toLocationChangeReason(@NotNull CameraUpdateReason cameraUpdateReason) {
        Intrinsics.checkNotNullParameter(cameraUpdateReason, "<this>");
        int i11 = WhenMappings.$EnumSwitchMapping$0[cameraUpdateReason.ordinal()];
        if (i11 == 1) {
            return LocationChangeReason.GESTURES;
        }
        if (i11 == 2) {
            return LocationChangeReason.APPLICATION;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final NotificationVo toVo(@NotNull NotificationType notificationType, @NotNull Resources resources) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(notificationType, "<this>");
        Intrinsics.checkNotNullParameter(resources, "resources");
        if (notificationType instanceof NotificationType.GeocodingError) {
            String string = resources.getString(AbstractC21879f.f65031m);
            String string2 = resources.getString(AbstractC21879f.f65030l);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return new NotificationVo(string, string2);
        }
        if (!(notificationType instanceof NotificationType.SavingError)) {
            if (notificationType instanceof NotificationType.CustomError) {
                return new NotificationVo(null, ((NotificationType.CustomError) notificationType).getMessage());
            }
            throw new NoWhenBranchMatchedException();
        }
        String string3 = resources.getString(AbstractC21879f.f65020b);
        String string4 = resources.getString(AbstractC21879f.f65019a);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return new NotificationVo(string3, string4);
    }
}

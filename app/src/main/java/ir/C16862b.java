package ir;

import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import com.aliexpress.framework.manager.shipTo.City;
import com.aliexpress.framework.manager.shipTo.Coordinates;
import com.aliexpress.framework.manager.shipTo.Region;
import com.aliexpress.framework.manager.shipTo.ShipTo;
import com.fusion.functions.InterfaceC8684c;
import hr.InterfaceC15195a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kw.C18795e;
import kw.C18798h;
import kw.C18800j;
import kw.InterfaceC18801k;

/* renamed from: ir.b */
/* loaded from: classes.dex */
public final class C16862b implements InterfaceC8684c {

    /* renamed from: a */
    public final InterfaceC15195a f49265a;

    /* renamed from: b */
    public final String f49266b;

    public C16862b(InterfaceC15195a shipToManager) {
        Intrinsics.checkNotNullParameter(shipToManager, "shipToManager");
        this.f49265a = shipToManager;
        this.f49266b = "getShipTo";
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        ShipTo shipToMo29931b = this.f49265a.mo29931b();
        String isoCode = shipToMo29931b.getCountry().getIsoCode();
        String name = shipToMo29931b.getCountry().getName();
        Region region = shipToMo29931b.getRegion();
        String code = region != null ? region.getCode() : null;
        Region region2 = shipToMo29931b.getRegion();
        String name2 = region2 != null ? region2.getName() : null;
        City city = shipToMo29931b.getCity();
        String code2 = city != null ? city.getCode() : null;
        City city2 = shipToMo29931b.getCity();
        String name3 = city2 != null ? city2.getName() : null;
        Coordinates coordinates = shipToMo29931b.getCoordinates();
        Double dValueOf = coordinates != null ? Double.valueOf(coordinates.getLatitude()) : null;
        Coordinates coordinates2 = shipToMo29931b.getCoordinates();
        args.m32885d(0, m55807b(isoCode, name, code, name2, code2, name3, dValueOf, coordinates2 != null ? Double.valueOf(coordinates2.getLongitude()) : null, shipToMo29931b.getPostalCode(), shipToMo29931b.getStreet(), shipToMo29931b.getApartment()));
        return null;
    }

    /* renamed from: b */
    public final C18798h m55807b(String str, String str2, String str3, String str4, String str5, String str6, Double d11, Double d12, String str7, String str8, String str9) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        m55809d(linkedHashMap, "countryCode", str);
        m55809d(linkedHashMap, "countryName", str2);
        m55809d(linkedHashMap, "stateCode", str3);
        m55809d(linkedHashMap, "stateName", str4);
        m55809d(linkedHashMap, "cityCode", str5);
        m55809d(linkedHashMap, "cityName", str6);
        m55808c(linkedHashMap, "coordinatesLatitude", d11);
        m55808c(linkedHashMap, "coordinatesLongitude", d12);
        m55809d(linkedHashMap, "postalCode", str7);
        m55809d(linkedHashMap, "street", str8);
        m55809d(linkedHashMap, AddressConverterKt.EXTRA_APARTMENT, str9);
        return new C18798h(MapsKt.toMap(linkedHashMap));
    }

    /* renamed from: c */
    public final void m55808c(Map map, String str, Double d11) {
        if (d11 != null) {
            map.put(str, new C18795e(d11.doubleValue()));
        }
    }

    /* renamed from: d */
    public final void m55809d(Map map, String str, String str2) {
        if (str2 != null) {
            map.put(str, new C18800j(str2));
        }
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f49266b;
    }
}

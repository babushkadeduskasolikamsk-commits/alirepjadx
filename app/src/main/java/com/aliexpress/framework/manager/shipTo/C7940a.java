package com.aliexpress.framework.manager.shipTo;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.framework.manager.shipTo.ShipTo;
import com.aliexpress.service.app.AbstractC8160a;
import hr.C15196b;
import hr.InterfaceC15195a;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.framework.manager.shipTo.a */
/* loaded from: classes.dex */
public final class C7940a implements InterfaceC15195a {

    /* renamed from: a */
    public static final C7940a f24493a = new C7940a();

    /* renamed from: b */
    public static final C15196b f24494b;

    /* renamed from: c */
    public static final SharedPreferences f24495c;

    static {
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        f24494b = new C15196b(contextM30717b);
        f24495c = AbstractC8160a.m30717b().getSharedPreferences("com.alibaba.aliexpresshd", 0);
    }

    @Override // hr.InterfaceC15195a
    /* renamed from: a */
    public void mo29930a(ShipTo shipTo) {
        Intrinsics.checkNotNullParameter(shipTo, "shipTo");
        f24494b.m52997b(shipTo);
    }

    @Override // hr.InterfaceC15195a
    /* renamed from: b */
    public ShipTo mo29931b() {
        C15196b c15196b = f24494b;
        ShipTo shipToM52996a = c15196b.m52996a();
        if (shipToM52996a != null) {
            JvCountry jvCountryM29899a = JvCountry.INSTANCE.m29899a(shipToM52996a.getCountry().getIsoCode());
            return new ShipTo.C7939b().m29925h(shipToM52996a.getCountry().getIsoCode(), jvCountryM29899a != null ? jvCountryM29899a.getNameForLocale(C4886a.m20336i(C4886a.m20334a())) : null).m29927j(shipToM52996a.getRegion()).m29920c(shipToM52996a.getCity()).m29922e(shipToM52996a.getCoordinates()).m29926i(shipToM52996a.getPostalCode()).m29929l(shipToM52996a.getStreet()).m29919b(shipToM52996a.getApartment()).m29918a();
        }
        ShipTo shipToM29936g = m29936g();
        c15196b.m52997b(shipToM29936g);
        return shipToM29936g;
    }

    @Override // hr.InterfaceC15195a
    /* renamed from: c */
    public void mo29932c(Country country, Region region, City city, Coordinates coordinates, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(country, "country");
        mo29930a(new ShipTo.C7939b().m29924g(country).m29927j(region).m29920c(city).m29922e(coordinates).m29926i(str).m29929l(str2).m29919b(str3).m29918a());
    }

    /* renamed from: d */
    public final City m29933d() {
        SharedPreferences sharedPreferences = f24495c;
        String string = sharedPreferences.getString("global_city_code", null);
        String string2 = sharedPreferences.getString("global_city_name", null);
        if (string != null) {
            return new City(string, string2);
        }
        return null;
    }

    /* renamed from: e */
    public final String m29934e() {
        return f24495c.getString("country", null);
    }

    /* renamed from: f */
    public final Region m29935f() {
        SharedPreferences sharedPreferences = f24495c;
        String string = sharedPreferences.getString("global_province_code", null);
        String string2 = sharedPreferences.getString("global_province_name", null);
        if (string != null) {
            return new Region(string, string2);
        }
        return null;
    }

    /* renamed from: g */
    public final ShipTo m29936g() {
        String strM29934e = m29934e();
        JvCountry jvCountryM29899a = strM29934e != null ? JvCountry.INSTANCE.m29899a(strM29934e) : m29937h();
        if (jvCountryM29899a == null) {
            jvCountryM29899a = JvCountry.RUSSIA;
        }
        Country country = new Country(jvCountryM29899a.getIsoCode(), jvCountryM29899a.getNameForLocale(C4886a.m20336i(C4886a.m20334a())));
        return new ShipTo.C7939b().m29924g(country).m29927j(m29935f()).m29920c(m29933d()).m29918a();
    }

    /* renamed from: h */
    public final JvCountry m29937h() {
        Configuration configuration = AbstractC8160a.m30717b().getResources().getConfiguration();
        ArrayList<String> arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 24) {
            int size = configuration.getLocales().size();
            for (int i11 = 0; i11 < size; i11++) {
                String country = configuration.getLocales().get(i11).getCountry();
                Intrinsics.checkNotNullExpressionValue(country, "getCountry(...)");
                arrayList.add(country);
            }
        } else {
            String country2 = configuration.locale.getCountry();
            Intrinsics.checkNotNullExpressionValue(country2, "getCountry(...)");
            arrayList.add(country2);
        }
        for (String str : arrayList) {
            for (JvCountry jvCountry : JvCountry.getEntries()) {
                if (Intrinsics.areEqual(jvCountry.getIsoCode(), str)) {
                    return jvCountry;
                }
            }
        }
        return null;
    }
}

package com.aliexpress.aer.core.network.shared.interceptors.common;

import android.os.Build;
import com.aliexpress.aer.core.analytics.aer.page.AbstractC4750c;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.framework.manager.shipTo.City;
import com.aliexpress.framework.manager.shipTo.Region;
import com.aliexpress.framework.manager.shipTo.ShipTo;
import com.aliexpress.service.app.AbstractC8160a;
import hr.InterfaceC15195a;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import mh.AbstractC19174e;
import mh.AbstractC19175f;
import mh.C19173d;
import p460og.C19661b;
import p682vp.C22568b;
import pe.C20167d;
import pg.InterfaceC20182a;

/* renamed from: com.aliexpress.aer.core.network.shared.interceptors.common.e */
/* loaded from: classes.dex */
public final class C5206e {

    /* renamed from: a */
    public static final C5206e f18077a;

    /* renamed from: b */
    public static final Pair f18078b;

    static {
        C5206e c5206e = new C5206e();
        f18077a = c5206e;
        f18078b = c5206e.m21246f();
    }

    /* renamed from: a */
    public final String m21241a(String str) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '\t' || (' ' <= cCharAt && cCharAt < 127)) {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public final InterfaceC20182a m21242b() {
        return C19661b.f57648a.m62785d();
    }

    /* renamed from: c */
    public final InterfaceC15195a m21243c() {
        return C7940a.f24493a;
    }

    /* renamed from: d */
    public final Pair m21244d() {
        return f18078b;
    }

    /* renamed from: e */
    public final Map m21245e() {
        String code;
        String code2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ShipTo shipToMo29931b = m21243c().mo29931b();
        Region region = shipToMo29931b.getRegion();
        if (region == null || (code = region.getCode()) == null) {
            code = "";
        }
        linkedHashMap.put("x-aer-state", code);
        City city = shipToMo29931b.getCity();
        if (city == null || (code2 = city.getCode()) == null) {
            code2 = "";
        }
        linkedHashMap.put("x-aer-city", code2);
        linkedHashMap.put("x-aer-currency", C22568b.f67111a.mo71947b());
        linkedHashMap.put("x-aer-device-id", AbstractC19175f.m61474a(AbstractC8160a.m30717b()));
        linkedHashMap.put("x-aer-locale", C4886a.m20334a());
        linkedHashMap.put("x-aer-ship-to-country", shipToMo29931b.getCountry().getIsoCode());
        linkedHashMap.put("x-aer-time-zone", AbstractC19174e.m61473a());
        linkedHashMap.put("x-aer-client-type", ConstantDeviceInfo.APP_PLATFORM);
        String str = Build.MANUFACTURER;
        linkedHashMap.put("x-aer-device-manufacturer", str != null ? str : "");
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        linkedHashMap.put("x-aer-device-model", m21241a(MODEL));
        Map mapM19817g = AbstractC4750c.m19865a().m19817g();
        String strM75821getPageLoadIdimpl = C20167d.m75821getPageLoadIdimpl(mapM19817g);
        if (strM75821getPageLoadIdimpl != null) {
            linkedHashMap.put("x-aer-current-pvid", strM75821getPageLoadIdimpl);
        }
        String strM75825getPreviousPageLoadIdimpl = C20167d.m75825getPreviousPageLoadIdimpl(mapM19817g);
        if (strM75825getPreviousPageLoadIdimpl != null) {
            linkedHashMap.put("x-aer-previous-pvid", strM75825getPreviousPageLoadIdimpl);
        }
        String strMo64656b = m21242b().mo64656b();
        if (strMo64656b != null) {
            linkedHashMap.put("x-aer-abid", strMo64656b);
        }
        return linkedHashMap;
    }

    /* renamed from: f */
    public final Pair m21246f() {
        String str = Build.VERSION.RELEASE;
        C19173d.a aVar = C19173d.a.f55898a;
        return TuplesKt.m57998to("User-Agent", "ali-android-" + str + "-" + aVar.m61471e() + "-" + aVar.m61472f());
    }
}

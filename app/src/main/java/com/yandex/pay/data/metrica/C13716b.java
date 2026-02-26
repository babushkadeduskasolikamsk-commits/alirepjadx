package com.yandex.pay.data.metrica;

import com.yandex.pay.base.api.MerchantData;
import com.yandex.pay.base.api.MerchantUrl;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.yandex.pay.data.metrica.b */
/* loaded from: classes4.dex */
public final class C13716b {

    /* renamed from: a */
    public static final C13716b f40926a = new C13716b();

    /* renamed from: a */
    public final Map m48777a(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return MapsKt.mapOf(TuplesKt.m57998to("pay_version", "2.11.0"), TuplesKt.m57998to("host_app", packageName));
    }

    /* renamed from: b */
    public final Map m48778b(MerchantData merchantData) {
        Intrinsics.checkNotNullParameter(merchantData, "merchantData");
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.m57998to("merchant_id", merchantData.getId().getValue()), TuplesKt.m57998to("merchant_name", merchantData.getName().getValue()));
        MerchantUrl url = merchantData.getUrl();
        if (url != null) {
            mapMutableMapOf.put("merchant_url", url.getValue());
        }
        return mapMutableMapOf;
    }
}

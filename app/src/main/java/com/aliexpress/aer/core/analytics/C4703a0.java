package com.aliexpress.aer.core.analytics;

import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p745xh.C22991a;
import ua0.C22078a1;
import ua0.C22101f;
import ua0.C22180v2;

/* renamed from: com.aliexpress.aer.core.analytics.a0 */
/* loaded from: classes.dex */
public final class C4703a0 extends AbstractC4828s {

    /* renamed from: c */
    public static final C4703a0 f16986c = new C4703a0();

    /* renamed from: d */
    public static final Map f16987d = MapsKt.mapOf(TuplesKt.m57998to("mobile-layout/pdp-v3", CollectionsKt.listOf((Object[]) new ParameterExtractorConfig[]{new ParameterExtractorConfig("body.productId", "itemId", "(?>\\d*_)?(\\d*)", (String) null, 8, (DefaultConstructorMarker) null), new ParameterExtractorConfig("body.productId", "sourceId", "(\\d+)_\\d+", "0")})), TuplesKt.m57998to("mobile-layout/search/result/app", CollectionsKt.listOf(new ParameterExtractorConfig("params.query", "searchQuery", (String) null, (String) null, 12, (DefaultConstructorMarker) null))));

    @Override // com.aliexpress.aer.core.analytics.AbstractC4828s
    /* renamed from: c */
    public Map mo19670c() {
        Object objM72854m;
        C22991a c22991a = C22991a.f68269m;
        boolean zM72878M = c22991a.m72878M();
        if (zM72878M) {
            c22991a.m72852k().mo65355a();
            objM72854m = c22991a.m72854m("analytics_page_parameters_extractors", Map.class, new C22078a1(C22180v2.f65818a, new C22101f(ParameterExtractorConfig.INSTANCE.serializer())));
        } else {
            if (zM72878M) {
                throw new NoWhenBranchMatchedException();
            }
            objM72854m = f16987d;
        }
        return (Map) objM72854m;
    }
}

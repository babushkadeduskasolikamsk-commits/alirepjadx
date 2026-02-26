package bj;

import cf.C3675a;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import p645ue.AbstractC22210a;

/* renamed from: bj.b */
/* loaded from: classes.dex */
public final class C3410b implements InterfaceC3409a {
    @Override // bj.InterfaceC3409a
    /* renamed from: a */
    public void mo15253a(String str) {
        C3675a.a aVar = C3675a.f12542e;
        Pair pairM57998to = TuplesKt.m57998to("exp_page_area", "technical_geo_exp");
        Pair pairM57998to2 = TuplesKt.m57998to("exp_type", "ui");
        if (str == null) {
            str = "";
        }
        C3675a c3675aM15900e = C3675a.a.m15900e(aVar, "GeoWidget", "technical_geo_exp", null, MapsKt.mapOf(pairM57998to, pairM57998to2, TuplesKt.m57998to("exp_attribute", MapsKt.mapOf(TuplesKt.m57998to("city_id", str)))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
    }
}

package p158dh;

import com.aliexpress.aer.core.network.model.request.parts.Domain;
import com.aliexpress.aer.core.network.shared.environment.data.Environment;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import p016ah.C0234b;

/* renamed from: dh.a */
/* loaded from: classes.dex */
public final class C14049a {

    /* renamed from: a */
    public static final C14049a f41582a = new C14049a();

    /* renamed from: a */
    public static final String m49694a(Environment environment, Domain domain) {
        Map mapMapOf;
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(domain, "domain");
        if (Intrinsics.areEqual(domain, Domain.Mixer.INSTANCE)) {
            mapMapOf = MapsKt.mapOf(TuplesKt.m57998to(Environment.PROD, "wapi.aliexpress.ru"), TuplesKt.m57998to(Environment.STG, "wapi.mixer-stg.aliexpress.ru"), TuplesKt.m57998to(Environment.DEV, "wapi.mixer-dev.aliexpress.ru"));
        } else if (Intrinsics.areEqual(domain, Domain.Tracker.INSTANCE)) {
            mapMapOf = MapsKt.mapOf(TuplesKt.m57998to(Environment.PROD, "aemetrics.aliexpress.ru"), TuplesKt.m57998to(Environment.STG, "bx-tracker-listener.stg.aliexpress.ru"), TuplesKt.m57998to(Environment.DEV, "bx-tracker-listener.dev.aliexpress.ru"));
        } else if (Intrinsics.areEqual(domain, Domain.Wapi.INSTANCE)) {
            mapMapOf = MapsKt.mapOf(TuplesKt.m57998to(Environment.PROD, "wapi.aliexpress.ru"), TuplesKt.m57998to(Environment.STG, "wapi-stg.aliexpress.ru"), TuplesKt.m57998to(Environment.DEV, "wapi-dev.aliexpress.ru"));
        } else if (Intrinsics.areEqual(domain, Domain.Legacy.ApiAliexpressRu.INSTANCE)) {
            mapMapOf = MapsKt.mapOf(TuplesKt.m57998to(Environment.PROD, "api.aliexpress.ru"), TuplesKt.m57998to(Environment.DEV, "api-dev.aliexpress.ru"));
        } else if (Intrinsics.areEqual(domain, Domain.AliexpressRu.INSTANCE)) {
            mapMapOf = MapsKt.mapOf(TuplesKt.m57998to(Environment.PROD, "aliexpress.ru"));
        } else if (Intrinsics.areEqual(domain, Domain.MAliexpressRu.INSTANCE)) {
            mapMapOf = MapsKt.mapOf(TuplesKt.m57998to(Environment.PROD, "m.aliexpress.ru"));
        } else if (Intrinsics.areEqual(domain, Domain.Mtop.INSTANCE)) {
            mapMapOf = MapsKt.mapOf(TuplesKt.m57998to(Environment.PROD, "aer.acs.aliexpress.ru"));
        } else if (Intrinsics.areEqual(domain, Domain.Legacy.AliexpressCom.INSTANCE)) {
            mapMapOf = MapsKt.mapOf(TuplesKt.m57998to(Environment.PROD, "aliexpress.com"));
        } else if (Intrinsics.areEqual(domain, Domain.Legacy.MAliexpressCom.INSTANCE)) {
            mapMapOf = MapsKt.mapOf(TuplesKt.m57998to(Environment.PROD, "m.aliexpress.com"));
        } else {
            if (!(domain instanceof Domain.Unknown)) {
                throw new NoWhenBranchMatchedException();
            }
            mapMapOf = MapsKt.mapOf(TuplesKt.m57998to(Environment.PROD, ((Domain.Unknown) domain).getValue()));
        }
        String str = (String) mapMapOf.get(environment);
        return str == null ? (String) mapMapOf.get(Environment.PROD) : str;
    }

    /* renamed from: b */
    public static /* synthetic */ String m49695b(Environment environment, Domain domain, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            environment = C0234b.f584a.m769b();
        }
        return m49694a(environment, domain);
    }
}

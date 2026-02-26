package com.fusion;

import ea0.C14207g;
import ea0.C14208h;
import java.util.Iterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kw.AbstractC18807q;

/* renamed from: com.fusion.e */
/* loaded from: classes4.dex */
public abstract class AbstractC8592e {
    /* renamed from: a */
    public static final void m32545a(FusionException fusionException, C14207g accumulator) {
        String string;
        Intrinsics.checkNotNullParameter(fusionException, "<this>");
        Intrinsics.checkNotNullParameter(accumulator, "accumulator");
        Iterator<T> it = fusionException.getValues$fusion_engine_release().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            JsonElement jsonElementM60506a = AbstractC18807q.m60506a(entry.getValue());
            if (jsonElementM60506a != null && (string = jsonElementM60506a.toString()) != null) {
                accumulator.m50242c(str, string);
            }
        }
    }

    /* renamed from: b */
    public static final void m32546b(FusionException fusionException, C14208h logger, String str) {
        Intrinsics.checkNotNullParameter(fusionException, "<this>");
        Intrinsics.checkNotNullParameter(logger, "logger");
        fusionException.extendValues(((C14207g) logger.m50251c()).m50240a());
        if (str != null) {
            fusionException.extendValues(MapsKt.mapOf(TuplesKt.m57998to("molecule-url", str)));
        }
    }
}

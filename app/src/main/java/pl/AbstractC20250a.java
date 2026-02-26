package pl;

import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: pl.a */
/* loaded from: classes4.dex */
public abstract class AbstractC20250a {
    /* renamed from: a */
    public static final Map m64810a(Pair... values) {
        Intrinsics.checkNotNullParameter(values, "values");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        for (Pair pair : values) {
            Object objComponent1 = pair.component1();
            Object objComponent2 = pair.component2();
            if (objComponent2 != null) {
                mapCreateMapBuilder.put(objComponent1, objComponent2);
            }
        }
        return MapsKt.build(mapCreateMapBuilder);
    }
}

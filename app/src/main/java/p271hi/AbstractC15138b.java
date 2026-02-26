package p271hi;

import android.os.Bundle;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: hi.b */
/* loaded from: classes4.dex */
public abstract class AbstractC15138b {
    /* renamed from: a */
    public static final Map m52869a(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        Set<String> setKeySet = bundle.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        for (String str : setKeySet) {
            Object obj = bundle.get(str);
            if (obj != null) {
                Intrinsics.checkNotNull(str);
                mapCreateMapBuilder.put(str, obj.toString());
            }
        }
        return MapsKt.build(mapCreateMapBuilder);
    }
}

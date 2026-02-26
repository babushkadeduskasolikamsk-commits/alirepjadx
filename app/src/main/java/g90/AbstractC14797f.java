package g90;

import com.fusion.InterfaceC8554b;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: g90.f */
/* loaded from: classes3.dex */
public abstract class AbstractC14797f {
    /* renamed from: a */
    public static final Map m51971a(Map map, InterfaceC8554b fusionContext) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(fusionContext, "fusionContext");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        InterfaceC14798g interfaceC14798gM51972a = AbstractC14799h.m51972a(fusionContext);
        if (interfaceC14798gM51972a != null) {
        }
        mapCreateMapBuilder.put("frontendName", fusionContext.mo32416g());
        mapCreateMapBuilder.put("frontendVersion", fusionContext.mo32415f());
        Unit unit = Unit.INSTANCE;
        map.put("widget", MapsKt.build(mapCreateMapBuilder));
        return map;
    }
}

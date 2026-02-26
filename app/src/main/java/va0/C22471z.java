package va0;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* renamed from: va0.z */
/* loaded from: classes3.dex */
public final class C22471z {

    /* renamed from: a */
    public final Map f66784a = new LinkedHashMap();

    /* renamed from: a */
    public final JsonObject m71745a() {
        return new JsonObject(this.f66784a);
    }

    /* renamed from: b */
    public final JsonElement m71746b(String key, JsonElement element) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(element, "element");
        return (JsonElement) this.f66784a.put(key, element);
    }
}

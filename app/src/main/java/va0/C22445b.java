package va0;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;

/* renamed from: va0.b */
/* loaded from: classes3.dex */
public final class C22445b {

    /* renamed from: a */
    public final List f66730a = new ArrayList();

    /* renamed from: a */
    public final boolean m71664a(JsonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        this.f66730a.add(element);
        return true;
    }

    /* renamed from: b */
    public final JsonArray m71665b() {
        return new JsonArray(this.f66730a);
    }
}

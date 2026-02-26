package cy;

import com.fusion.json.identifiers.C8788b;
import com.fusion.json.identifiers.InterfaceC8787a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* renamed from: cy.d */
/* loaded from: classes4.dex */
public abstract class AbstractC13853d {
    /* renamed from: a */
    public static final Map m49144a(JsonObject jsonObject, C8788b schema) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (jsonObject.isEmpty()) {
            return new LinkedHashMap();
        }
        InterfaceC8787a interfaceC8787aM33004a = schema.m33004a();
        return interfaceC8787aM33004a instanceof InterfaceC8787a.e ? AbstractC13852c.m49143d(jsonObject, schema.m33005b(), (InterfaceC8787a.e) interfaceC8787aM33004a) : interfaceC8787aM33004a instanceof InterfaceC8787a.c ? AbstractC13852c.m49141b(jsonObject, schema.m33005b(), (InterfaceC8787a.c) interfaceC8787aM33004a) : new LinkedHashMap();
    }
}

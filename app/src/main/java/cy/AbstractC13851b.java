package cy;

import com.fusion.json.identifiers.C8788b;
import com.fusion.json.identifiers.InterfaceC8787a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;

/* renamed from: cy.b */
/* loaded from: classes4.dex */
public abstract class AbstractC13851b {
    /* renamed from: a */
    public static final List m49139a(JsonArray jsonArray, C8788b schema) {
        Intrinsics.checkNotNullParameter(jsonArray, "<this>");
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (jsonArray.isEmpty()) {
            return new ArrayList();
        }
        InterfaceC8787a interfaceC8787aM33004a = schema.m33004a();
        return interfaceC8787aM33004a instanceof InterfaceC8787a.b ? AbstractC13852c.m49140a(jsonArray, schema.m33005b(), (InterfaceC8787a.b) interfaceC8787aM33004a) : new ArrayList();
    }
}

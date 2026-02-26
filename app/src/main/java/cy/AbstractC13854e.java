package cy;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonPrimitive;
import uy.AbstractC22301e;
import va0.AbstractC22454i;

/* renamed from: cy.e */
/* loaded from: classes4.dex */
public abstract class AbstractC13854e {
    /* renamed from: a */
    public static final Boolean m49145a(JsonPrimitive jsonPrimitive) {
        String strM71703f;
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        if (jsonPrimitive.mo59972d() || (strM71703f = AbstractC22454i.m71703f(jsonPrimitive)) == null) {
            return null;
        }
        return StringsKt.toBooleanStrictOrNull(strM71703f);
    }

    /* renamed from: b */
    public static final AbstractC22301e m49146b(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        if (jsonPrimitive.mo59972d()) {
            return AbstractC22301e.f66330a.m71174a(jsonPrimitive.mo59971b());
        }
        return null;
    }

    /* renamed from: c */
    public static final Double m49147c(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        if (jsonPrimitive.mo59972d()) {
            return null;
        }
        try {
            String strM71703f = AbstractC22454i.m71703f(jsonPrimitive);
            if (strM71703f != null) {
                return Double.valueOf(Double.parseDouble(strM71703f));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static final Long m49148d(JsonPrimitive jsonPrimitive) {
        String strM71703f;
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        if (jsonPrimitive.mo59972d() || (strM71703f = AbstractC22454i.m71703f(jsonPrimitive)) == null) {
            return null;
        }
        return StringsKt.toLongOrNull(strM71703f);
    }

    /* renamed from: e */
    public static final String m49149e(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        if (jsonPrimitive.mo59972d()) {
            return jsonPrimitive.mo59971b();
        }
        return null;
    }
}

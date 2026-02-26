package kotlinx.serialization.json.internal;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.C18668a;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import qa0.InterfaceC20416a;
import ta0.InterfaceC21831e;
import va0.AbstractC22443a;
import va0.C22466u;

/* renamed from: kotlinx.serialization.json.internal.v0 */
/* loaded from: classes3.dex */
public abstract class AbstractC18712v0 {
    /* renamed from: a */
    public static final Object m60242a(AbstractC22443a json, JsonElement element, InterfaceC20416a deserializer) {
        InterfaceC21831e c18674c0;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        if (element instanceof JsonObject) {
            c18674c0 = new C18682g0(json, (JsonObject) element, null, null, 12, null);
        } else if (element instanceof JsonArray) {
            c18674c0 = new C18686i0(json, (JsonArray) element);
        } else {
            if (!(element instanceof C22466u) && !Intrinsics.areEqual(element, C18668a.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            c18674c0 = new C18674c0(json, (JsonPrimitive) element, null, 4, null);
        }
        return c18674c0.mo60089x(deserializer);
    }

    /* renamed from: b */
    public static final Object m60243b(AbstractC22443a abstractC22443a, String discriminator, JsonObject element, InterfaceC20416a deserializer) {
        Intrinsics.checkNotNullParameter(abstractC22443a, "<this>");
        Intrinsics.checkNotNullParameter(discriminator, "discriminator");
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return new C18682g0(abstractC22443a, element, discriminator, deserializer.getDescriptor()).mo60089x(deserializer);
    }
}

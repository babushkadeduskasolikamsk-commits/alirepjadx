package va0;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.json.C18668a;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractC18717y;
import qa0.InterfaceC20417b;
import sa0.AbstractC21491e;
import sa0.AbstractC21499m;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: va0.b0 */
/* loaded from: classes3.dex */
public final class C22446b0 implements InterfaceC20417b {

    /* renamed from: a */
    public static final C22446b0 f66731a = new C22446b0();

    /* renamed from: b */
    public static final InterfaceC21492f f66732b = AbstractC21499m.m69008h("kotlinx.serialization.json.JsonPrimitive", AbstractC21491e.i.f63734a, new InterfaceC21492f[0], null, 8, null);

    @Override // qa0.InterfaceC20416a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public JsonPrimitive deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        JsonElement jsonElementMo60075h = AbstractC22462q.m71731d(decoder).mo60075h();
        if (jsonElementMo60075h instanceof JsonPrimitive) {
            return (JsonPrimitive) jsonElementMo60075h;
        }
        throw AbstractC18717y.m60254f(-1, "Unexpected JSON element, expected JsonPrimitive, had " + Reflection.getOrCreateKotlinClass(jsonElementMo60075h.getClass()), jsonElementMo60075h.toString());
    }

    @Override // qa0.InterfaceC20427l
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC21832f encoder, JsonPrimitive value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        AbstractC22462q.m71735h(encoder);
        if (value instanceof C18668a) {
            encoder.mo60126o(C22469x.f66782a, C18668a.INSTANCE);
        } else {
            encoder.mo60126o(C22467v.f66780a, (C22466u) value);
        }
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return f66732b;
    }
}

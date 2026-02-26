package va0;

import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.internal.AbstractC18717y;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import sa0.AbstractC21491e;
import sa0.AbstractC21499m;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: va0.v */
/* loaded from: classes3.dex */
public final class C22467v implements InterfaceC20417b {

    /* renamed from: a */
    public static final C22467v f66780a = new C22467v();

    /* renamed from: b */
    public static final InterfaceC21492f f66781b = AbstractC21499m.m69003c("kotlinx.serialization.json.JsonLiteral", AbstractC21491e.i.f63734a);

    @Override // qa0.InterfaceC20416a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C22466u deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        JsonElement jsonElementMo60075h = AbstractC22462q.m71731d(decoder).mo60075h();
        if (jsonElementMo60075h instanceof C22466u) {
            return (C22466u) jsonElementMo60075h;
        }
        throw AbstractC18717y.m60254f(-1, "Unexpected JSON element, expected JsonLiteral, had " + Reflection.getOrCreateKotlinClass(jsonElementMo60075h.getClass()), jsonElementMo60075h.toString());
    }

    @Override // qa0.InterfaceC20427l
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC21832f encoder, C22466u value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        AbstractC22462q.m71735h(encoder);
        if (value.mo59972d()) {
            encoder.mo60135F(value.mo59971b());
            return;
        }
        if (value.m71740f() != null) {
            encoder.mo60117g(value.m71740f()).mo60135F(value.mo59971b());
            return;
        }
        Long longOrNull = StringsKt.toLongOrNull(value.mo59971b());
        if (longOrNull != null) {
            encoder.mo60139n(longOrNull.longValue());
            return;
        }
        ULong uLongOrNull = UStringsKt.toULongOrNull(value.mo59971b());
        if (uLongOrNull != null) {
            encoder.mo60117g(AbstractC20722a.m66313x(ULong.INSTANCE).getDescriptor()).mo60139n(uLongOrNull.getData());
            return;
        }
        Double doubleOrNull = StringsKt.toDoubleOrNull(value.mo59971b());
        if (doubleOrNull != null) {
            encoder.mo60222f(doubleOrNull.doubleValue());
            return;
        }
        Boolean booleanStrictOrNull = StringsKt.toBooleanStrictOrNull(value.mo59971b());
        if (booleanStrictOrNull != null) {
            encoder.mo60224v(booleanStrictOrNull.booleanValue());
        } else {
            encoder.mo60135F(value.mo59971b());
        }
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return f66781b;
    }
}

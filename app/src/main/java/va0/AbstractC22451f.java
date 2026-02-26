package va0;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.Typography;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonElement;
import qa0.AbstractC20435t;
import qa0.InterfaceC20416a;
import qa0.InterfaceC20417b;
import sa0.AbstractC21490d;
import sa0.AbstractC21499m;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: va0.f */
/* loaded from: classes6.dex */
public abstract class AbstractC22451f implements InterfaceC20417b {

    /* renamed from: a */
    public final KClass f66771a;

    /* renamed from: b */
    public final InterfaceC21492f f66772b;

    public AbstractC22451f(KClass baseClass) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        this.f66771a = baseClass;
        this.f66772b = AbstractC21499m.m69008h("JsonContentPolymorphicSerializer<" + baseClass.getSimpleName() + Typography.greater, AbstractC21490d.b.f63725a, new InterfaceC21492f[0], null, 8, null);
    }

    /* renamed from: a */
    public abstract InterfaceC20416a mo61074a(JsonElement jsonElement);

    /* renamed from: b */
    public final Void m71694b(KClass kClass, KClass kClass2) {
        String simpleName = kClass.getSimpleName();
        if (simpleName == null) {
            simpleName = String.valueOf(kClass);
        }
        throw new SerializationException("Class '" + simpleName + "' is not registered for polymorphic serialization " + ("in the scope of '" + kClass2.getSimpleName() + '\'') + ".\nMark the base class as 'sealed' or register the serializer explicitly.");
    }

    @Override // qa0.InterfaceC20416a
    public final Object deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC22452g interfaceC22452gM71731d = AbstractC22462q.m71731d(decoder);
        JsonElement jsonElementMo60075h = interfaceC22452gM71731d.mo60075h();
        InterfaceC20416a interfaceC20416aMo61074a = mo61074a(jsonElementMo60075h);
        Intrinsics.checkNotNull(interfaceC20416aMo61074a, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.json.JsonContentPolymorphicSerializer>");
        return interfaceC22452gM71731d.mo60073d().m71657d((InterfaceC20417b) interfaceC20416aMo61074a, jsonElementMo60075h);
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return this.f66772b;
    }

    @Override // qa0.InterfaceC20427l
    public final void serialize(InterfaceC21832f encoder, Object value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC20417b interfaceC20417bMo60268f = encoder.mo60112a().mo60268f(this.f66771a, value);
        if (interfaceC20417bMo60268f == null) {
            InterfaceC20417b interfaceC20417bM65373d = AbstractC20435t.m65373d(Reflection.getOrCreateKotlinClass(value.getClass()));
            if (interfaceC20417bM65373d == null) {
                m71694b(Reflection.getOrCreateKotlinClass(value.getClass()), this.f66771a);
                throw new KotlinNothingValueException();
            }
            interfaceC20417bMo60268f = interfaceC20417bM65373d;
        }
        ((InterfaceC20417b) interfaceC20417bMo60268f).serialize(encoder, value);
    }
}

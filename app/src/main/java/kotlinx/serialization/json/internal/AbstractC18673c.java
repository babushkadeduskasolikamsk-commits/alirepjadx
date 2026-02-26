package kotlinx.serialization.json.internal;

import com.adjust.sdk.Constants;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.C18668a;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.modules.AbstractC18721b;
import qa0.AbstractC20421f;
import qa0.InterfaceC20416a;
import sa0.AbstractC21490d;
import sa0.AbstractC21491e;
import sa0.AbstractC21500n;
import sa0.AbstractC21501o;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21831e;
import ua0.AbstractC22081b;
import ua0.AbstractC22138m1;
import va0.AbstractC22443a;
import va0.AbstractC22454i;
import va0.C22450e;
import va0.C22466u;
import va0.InterfaceC22452g;

/* renamed from: kotlinx.serialization.json.internal.c */
/* loaded from: classes3.dex */
public abstract class AbstractC18673c extends AbstractC22138m1 implements InterfaceC22452g {

    /* renamed from: c */
    public final AbstractC22443a f54194c;

    /* renamed from: d */
    public final JsonElement f54195d;

    /* renamed from: e */
    public final String f54196e;

    /* renamed from: f */
    public final C22450e f54197f;

    public /* synthetic */ AbstractC18673c(AbstractC22443a abstractC22443a, JsonElement jsonElement, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC22443a, jsonElement, str);
    }

    /* renamed from: A0 */
    public final String m60056A0(String currentTag) {
        Intrinsics.checkNotNullParameter(currentTag, "currentTag");
        return m70586i0() + '.' + currentTag;
    }

    /* renamed from: B0 */
    public final Void m60057B0(JsonPrimitive jsonPrimitive, String str, String str2) {
        StringBuilder sb2;
        String str3;
        if (StringsKt.startsWith$default(str, "i", false, 2, (Object) null)) {
            sb2 = new StringBuilder();
            str3 = "an ";
        } else {
            sb2 = new StringBuilder();
            str3 = "a ";
        }
        sb2.append(str3);
        sb2.append(str);
        throw AbstractC18717y.m60254f(-1, "Failed to parse literal '" + jsonPrimitive + "' as " + sb2.toString() + " value at element: " + m60056A0(str2), m60078m0().toString());
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: F */
    public boolean mo60058F() {
        return !(m60078m0() instanceof C18668a);
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: a */
    public AbstractC18721b mo60070a() {
        return mo60073d().mo65355a();
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: b */
    public InterfaceC21829c mo60071b(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        JsonElement jsonElementM60078m0 = m60078m0();
        AbstractC21500n kind = descriptor.getKind();
        if (Intrinsics.areEqual(kind, AbstractC21501o.b.f63758a) || (kind instanceof AbstractC21490d)) {
            AbstractC22443a abstractC22443aMo60073d = mo60073d();
            String strMo68986h = descriptor.mo68986h();
            if (jsonElementM60078m0 instanceof JsonArray) {
                return new C18686i0(abstractC22443aMo60073d, (JsonArray) jsonElementM60078m0);
            }
            throw AbstractC18717y.m60254f(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonArray.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementM60078m0.getClass()).getSimpleName() + " as the serialized body of " + strMo68986h + " at element: " + m70586i0(), jsonElementM60078m0.toString());
        }
        if (!Intrinsics.areEqual(kind, AbstractC21501o.c.f63759a)) {
            AbstractC22443a abstractC22443aMo60073d2 = mo60073d();
            String strMo68986h2 = descriptor.mo68986h();
            if (jsonElementM60078m0 instanceof JsonObject) {
                return new C18682g0(abstractC22443aMo60073d2, (JsonObject) jsonElementM60078m0, this.f54196e, null, 8, null);
            }
            throw AbstractC18717y.m60254f(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonObject.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementM60078m0.getClass()).getSimpleName() + " as the serialized body of " + strMo68986h2 + " at element: " + m70586i0(), jsonElementM60078m0.toString());
        }
        AbstractC22443a abstractC22443aMo60073d3 = mo60073d();
        InterfaceC21492f interfaceC21492fM60262a = AbstractC18718y0.m60262a(descriptor.mo68985g(0), abstractC22443aMo60073d3.mo65355a());
        AbstractC21500n kind2 = interfaceC21492fM60262a.getKind();
        if ((kind2 instanceof AbstractC21491e) || Intrinsics.areEqual(kind2, AbstractC21500n.b.f63756a)) {
            AbstractC22443a abstractC22443aMo60073d4 = mo60073d();
            String strMo68986h3 = descriptor.mo68986h();
            if (jsonElementM60078m0 instanceof JsonObject) {
                return new C18690k0(abstractC22443aMo60073d4, (JsonObject) jsonElementM60078m0);
            }
            throw AbstractC18717y.m60254f(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonObject.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementM60078m0.getClass()).getSimpleName() + " as the serialized body of " + strMo68986h3 + " at element: " + m70586i0(), jsonElementM60078m0.toString());
        }
        if (!abstractC22443aMo60073d3.m71659f().m71679c()) {
            throw AbstractC18717y.m60252d(interfaceC21492fM60262a);
        }
        AbstractC22443a abstractC22443aMo60073d5 = mo60073d();
        String strMo68986h4 = descriptor.mo68986h();
        if (jsonElementM60078m0 instanceof JsonArray) {
            return new C18686i0(abstractC22443aMo60073d5, (JsonArray) jsonElementM60078m0);
        }
        throw AbstractC18717y.m60254f(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonArray.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementM60078m0.getClass()).getSimpleName() + " as the serialized body of " + strMo68986h4 + " at element: " + m70586i0(), jsonElementM60078m0.toString());
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: c */
    public void mo60072c(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // va0.InterfaceC22452g
    /* renamed from: d */
    public AbstractC22443a mo60073d() {
        return this.f54194c;
    }

    @Override // ua0.AbstractC22138m1
    /* renamed from: e0 */
    public String mo60074e0(String parentName, String childName) {
        Intrinsics.checkNotNullParameter(parentName, "parentName");
        Intrinsics.checkNotNullParameter(childName, "childName");
        return childName;
    }

    @Override // va0.InterfaceC22452g
    /* renamed from: h */
    public JsonElement mo60075h() {
        return m60078m0();
    }

    @Override // ua0.AbstractC22192y2, ta0.InterfaceC21831e
    /* renamed from: j */
    public InterfaceC21831e mo60076j(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return m70690Y() != null ? super.mo60076j(descriptor) : new C18674c0(mo60073d(), mo60092z0(), this.f54196e).mo60076j(descriptor);
    }

    /* renamed from: l0 */
    public abstract JsonElement mo60077l0(String str);

    /* renamed from: m0 */
    public final JsonElement m60078m0() {
        JsonElement jsonElementMo60077l0;
        String str = (String) m70690Y();
        return (str == null || (jsonElementMo60077l0 = mo60077l0(str)) == null) ? mo60092z0() : jsonElementMo60077l0;
    }

    @Override // ua0.AbstractC22192y2
    /* renamed from: n0, reason: merged with bridge method [inline-methods] */
    public boolean mo60059N(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementMo60077l0 = mo60077l0(tag);
        if (jsonElementMo60077l0 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementMo60077l0;
            try {
                Boolean boolM71702e = AbstractC22454i.m71702e(jsonPrimitive);
                if (boolM71702e != null) {
                    return boolM71702e.booleanValue();
                }
                m60057B0(jsonPrimitive, "boolean", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                m60057B0(jsonPrimitive, "boolean", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw AbstractC18717y.m60254f(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementMo60077l0.getClass()).getSimpleName() + " as the serialized body of boolean at element: " + m60056A0(tag), jsonElementMo60077l0.toString());
    }

    @Override // ua0.AbstractC22192y2
    /* renamed from: o0, reason: merged with bridge method [inline-methods] */
    public byte mo60060O(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementMo60077l0 = mo60077l0(tag);
        if (jsonElementMo60077l0 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementMo60077l0;
            try {
                int iM71707j = AbstractC22454i.m71707j(jsonPrimitive);
                Byte bValueOf = (-128 > iM71707j || iM71707j > 127) ? null : Byte.valueOf((byte) iM71707j);
                if (bValueOf != null) {
                    return bValueOf.byteValue();
                }
                m60057B0(jsonPrimitive, "byte", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                m60057B0(jsonPrimitive, "byte", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw AbstractC18717y.m60254f(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementMo60077l0.getClass()).getSimpleName() + " as the serialized body of byte at element: " + m60056A0(tag), jsonElementMo60077l0.toString());
    }

    @Override // ua0.AbstractC22192y2
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public char mo60061P(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementMo60077l0 = mo60077l0(tag);
        if (jsonElementMo60077l0 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementMo60077l0;
            try {
                return StringsKt.single(jsonPrimitive.mo59971b());
            } catch (IllegalArgumentException unused) {
                m60057B0(jsonPrimitive, "char", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw AbstractC18717y.m60254f(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementMo60077l0.getClass()).getSimpleName() + " as the serialized body of char at element: " + m60056A0(tag), jsonElementMo60077l0.toString());
    }

    @Override // ua0.AbstractC22192y2
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public double mo60062Q(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementMo60077l0 = mo60077l0(tag);
        if (jsonElementMo60077l0 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementMo60077l0;
            try {
                double dM71704g = AbstractC22454i.m71704g(jsonPrimitive);
                if (mo60073d().m71659f().m71678b()) {
                    return dM71704g;
                }
                if (Double.isInfinite(dM71704g) || Double.isNaN(dM71704g)) {
                    throw AbstractC18717y.m60249a(Double.valueOf(dM71704g), tag, m60078m0().toString());
                }
                return dM71704g;
            } catch (IllegalArgumentException unused) {
                m60057B0(jsonPrimitive, "double", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw AbstractC18717y.m60254f(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementMo60077l0.getClass()).getSimpleName() + " as the serialized body of double at element: " + m60056A0(tag), jsonElementMo60077l0.toString());
    }

    @Override // ua0.AbstractC22192y2
    /* renamed from: r0, reason: merged with bridge method [inline-methods] */
    public int mo60063R(String tag, InterfaceC21492f enumDescriptor) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        AbstractC22443a abstractC22443aMo60073d = mo60073d();
        JsonElement jsonElementMo60077l0 = mo60077l0(tag);
        String strMo68986h = enumDescriptor.mo68986h();
        if (jsonElementMo60077l0 instanceof JsonPrimitive) {
            return AbstractC18670a0.m60041k(enumDescriptor, abstractC22443aMo60073d, ((JsonPrimitive) jsonElementMo60077l0).mo59971b(), null, 4, null);
        }
        throw AbstractC18717y.m60254f(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementMo60077l0.getClass()).getSimpleName() + " as the serialized body of " + strMo68986h + " at element: " + m60056A0(tag), jsonElementMo60077l0.toString());
    }

    @Override // ua0.AbstractC22192y2
    /* renamed from: s0, reason: merged with bridge method [inline-methods] */
    public float mo60064S(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementMo60077l0 = mo60077l0(tag);
        if (jsonElementMo60077l0 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementMo60077l0;
            try {
                float fM71706i = AbstractC22454i.m71706i(jsonPrimitive);
                if (mo60073d().m71659f().m71678b()) {
                    return fM71706i;
                }
                if (Float.isInfinite(fM71706i) || Float.isNaN(fM71706i)) {
                    throw AbstractC18717y.m60249a(Float.valueOf(fM71706i), tag, m60078m0().toString());
                }
                return fM71706i;
            } catch (IllegalArgumentException unused) {
                m60057B0(jsonPrimitive, "float", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw AbstractC18717y.m60254f(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementMo60077l0.getClass()).getSimpleName() + " as the serialized body of float at element: " + m60056A0(tag), jsonElementMo60077l0.toString());
    }

    @Override // ua0.AbstractC22192y2
    /* renamed from: t0, reason: merged with bridge method [inline-methods] */
    public InterfaceC21831e mo60065T(String tag, InterfaceC21492f inlineDescriptor) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        if (!AbstractC18702q0.m60229b(inlineDescriptor)) {
            return super.mo60065T(tag, inlineDescriptor);
        }
        AbstractC22443a abstractC22443aMo60073d = mo60073d();
        JsonElement jsonElementMo60077l0 = mo60077l0(tag);
        String strMo68986h = inlineDescriptor.mo68986h();
        if (jsonElementMo60077l0 instanceof JsonPrimitive) {
            return new C18715x(AbstractC18706s0.m60231a(abstractC22443aMo60073d, ((JsonPrimitive) jsonElementMo60077l0).mo59971b()), mo60073d());
        }
        throw AbstractC18717y.m60254f(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementMo60077l0.getClass()).getSimpleName() + " as the serialized body of " + strMo68986h + " at element: " + m60056A0(tag), jsonElementMo60077l0.toString());
    }

    @Override // ua0.AbstractC22192y2
    /* renamed from: u0, reason: merged with bridge method [inline-methods] */
    public int mo60066U(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementMo60077l0 = mo60077l0(tag);
        if (jsonElementMo60077l0 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementMo60077l0;
            try {
                return AbstractC22454i.m71707j(jsonPrimitive);
            } catch (IllegalArgumentException unused) {
                m60057B0(jsonPrimitive, "int", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw AbstractC18717y.m60254f(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementMo60077l0.getClass()).getSimpleName() + " as the serialized body of int at element: " + m60056A0(tag), jsonElementMo60077l0.toString());
    }

    @Override // ua0.AbstractC22192y2
    /* renamed from: v0, reason: merged with bridge method [inline-methods] */
    public long mo60067V(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementMo60077l0 = mo60077l0(tag);
        if (jsonElementMo60077l0 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementMo60077l0;
            try {
                return AbstractC22454i.m71712o(jsonPrimitive);
            } catch (IllegalArgumentException unused) {
                m60057B0(jsonPrimitive, Constants.LONG, tag);
                throw new KotlinNothingValueException();
            }
        }
        throw AbstractC18717y.m60254f(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementMo60077l0.getClass()).getSimpleName() + " as the serialized body of " + Constants.LONG + " at element: " + m60056A0(tag), jsonElementMo60077l0.toString());
    }

    @Override // ua0.AbstractC22192y2
    /* renamed from: w0, reason: merged with bridge method [inline-methods] */
    public short mo60068W(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementMo60077l0 = mo60077l0(tag);
        if (jsonElementMo60077l0 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementMo60077l0;
            try {
                int iM71707j = AbstractC22454i.m71707j(jsonPrimitive);
                Short shValueOf = (-32768 > iM71707j || iM71707j > 32767) ? null : Short.valueOf((short) iM71707j);
                if (shValueOf != null) {
                    return shValueOf.shortValue();
                }
                m60057B0(jsonPrimitive, "short", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                m60057B0(jsonPrimitive, "short", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw AbstractC18717y.m60254f(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementMo60077l0.getClass()).getSimpleName() + " as the serialized body of short at element: " + m60056A0(tag), jsonElementMo60077l0.toString());
    }

    @Override // ua0.AbstractC22192y2, ta0.InterfaceC21831e
    /* renamed from: x */
    public Object mo60089x(InterfaceC20416a deserializer) {
        JsonPrimitive jsonPrimitiveM71710m;
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        if (!(deserializer instanceof AbstractC22081b) || mo60073d().m71659f().m71692p()) {
            return deserializer.deserialize(this);
        }
        AbstractC22081b abstractC22081b = (AbstractC22081b) deserializer;
        String strM60173c = AbstractC18694m0.m60173c(abstractC22081b.getDescriptor(), mo60073d());
        JsonElement jsonElementMo60075h = mo60075h();
        String strMo68986h = abstractC22081b.getDescriptor().mo68986h();
        if (jsonElementMo60075h instanceof JsonObject) {
            JsonObject jsonObject = (JsonObject) jsonElementMo60075h;
            JsonElement jsonElement = (JsonElement) jsonObject.get(strM60173c);
            try {
                InterfaceC20416a interfaceC20416aM65347a = AbstractC20421f.m65347a((AbstractC22081b) deserializer, this, (jsonElement == null || (jsonPrimitiveM71710m = AbstractC22454i.m71710m(jsonElement)) == null) ? null : AbstractC22454i.m71703f(jsonPrimitiveM71710m));
                Intrinsics.checkNotNull(interfaceC20416aM65347a, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.decodeSerializableValuePolymorphic>");
                return AbstractC18712v0.m60243b(mo60073d(), strM60173c, jsonObject, interfaceC20416aM65347a);
            } catch (SerializationException e11) {
                String message = e11.getMessage();
                Intrinsics.checkNotNull(message);
                throw AbstractC18717y.m60254f(-1, message, jsonObject.toString());
            }
        }
        throw AbstractC18717y.m60254f(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonObject.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementMo60075h.getClass()).getSimpleName() + " as the serialized body of " + strMo68986h + " at element: " + m70586i0(), jsonElementMo60075h.toString());
    }

    @Override // ua0.AbstractC22192y2
    /* renamed from: x0, reason: merged with bridge method [inline-methods] */
    public String mo60069X(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        JsonElement jsonElementMo60077l0 = mo60077l0(tag);
        if (!(jsonElementMo60077l0 instanceof JsonPrimitive)) {
            throw AbstractC18717y.m60254f(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonPrimitive.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementMo60077l0.getClass()).getSimpleName() + " as the serialized body of string at element: " + m60056A0(tag), jsonElementMo60077l0.toString());
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementMo60077l0;
        if (!(jsonPrimitive instanceof C22466u)) {
            throw AbstractC18717y.m60254f(-1, "Expected string value for a non-null key '" + tag + "', got null literal instead at element: " + m60056A0(tag), m60078m0().toString());
        }
        C22466u c22466u = (C22466u) jsonPrimitive;
        if (c22466u.mo59972d() || mo60073d().m71659f().m71693q()) {
            return c22466u.mo59971b();
        }
        throw AbstractC18717y.m60254f(-1, "String literal for key '" + tag + "' should be quoted at element: " + m60056A0(tag) + ".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.", m60078m0().toString());
    }

    /* renamed from: y0 */
    public final String m60091y0() {
        return this.f54196e;
    }

    /* renamed from: z0 */
    public abstract JsonElement mo60092z0();

    public /* synthetic */ AbstractC18673c(AbstractC22443a abstractC22443a, JsonElement jsonElement, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC22443a, jsonElement, (i11 & 4) != 0 ? null : str, null);
    }

    public AbstractC18673c(AbstractC22443a abstractC22443a, JsonElement jsonElement, String str) {
        this.f54194c = abstractC22443a;
        this.f54195d = jsonElement;
        this.f54196e = str;
        this.f54197f = mo60073d().m71659f();
    }
}

package va0;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import qa0.InterfaceC20417b;
import sa0.AbstractC21490d;
import sa0.AbstractC21499m;
import sa0.C21487a;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: va0.p */
/* loaded from: classes3.dex */
public final class C22461p implements InterfaceC20417b {

    /* renamed from: a */
    public static final C22461p f66774a = new C22461p();

    /* renamed from: b */
    public static final InterfaceC21492f f66775b = AbstractC21499m.m69007g("kotlinx.serialization.json.JsonElement", AbstractC21490d.b.f63725a, new InterfaceC21492f[0], new Function1() { // from class: va0.j
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return C22461p.m71720g((C21487a) obj);
        }
    });

    /* renamed from: g */
    public static final Unit m71720g(C21487a buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        C21487a.m68968b(buildSerialDescriptor, "JsonPrimitive", AbstractC22462q.m71733f(new Function0() { // from class: va0.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22461p.m71721h();
            }
        }), null, false, 12, null);
        C21487a.m68968b(buildSerialDescriptor, "JsonNull", AbstractC22462q.m71733f(new Function0() { // from class: va0.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22461p.m71722i();
            }
        }), null, false, 12, null);
        C21487a.m68968b(buildSerialDescriptor, "JsonLiteral", AbstractC22462q.m71733f(new Function0() { // from class: va0.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22461p.m71723j();
            }
        }), null, false, 12, null);
        C21487a.m68968b(buildSerialDescriptor, "JsonObject", AbstractC22462q.m71733f(new Function0() { // from class: va0.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22461p.m71724k();
            }
        }), null, false, 12, null);
        C21487a.m68968b(buildSerialDescriptor, "JsonArray", AbstractC22462q.m71733f(new Function0() { // from class: va0.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22461p.m71725l();
            }
        }), null, false, 12, null);
        return Unit.INSTANCE;
    }

    /* renamed from: h */
    public static final InterfaceC21492f m71721h() {
        return C22446b0.f66731a.getDescriptor();
    }

    /* renamed from: i */
    public static final InterfaceC21492f m71722i() {
        return C22469x.f66782a.getDescriptor();
    }

    /* renamed from: j */
    public static final InterfaceC21492f m71723j() {
        return C22467v.f66780a.getDescriptor();
    }

    /* renamed from: k */
    public static final InterfaceC21492f m71724k() {
        return C22444a0.f66725a.getDescriptor();
    }

    /* renamed from: l */
    public static final InterfaceC21492f m71725l() {
        return C22447c.f66733a.getDescriptor();
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return f66775b;
    }

    @Override // qa0.InterfaceC20416a
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public JsonElement deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return AbstractC22462q.m71731d(decoder).mo60075h();
    }

    @Override // qa0.InterfaceC20427l
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC21832f encoder, JsonElement value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        AbstractC22462q.m71735h(encoder);
        if (value instanceof JsonPrimitive) {
            encoder.mo60126o(C22446b0.f66731a, value);
        } else if (value instanceof JsonObject) {
            encoder.mo60126o(C22444a0.f66725a, value);
        } else {
            if (!(value instanceof JsonArray)) {
                throw new NoWhenBranchMatchedException();
            }
            encoder.mo60126o(C22447c.f66733a, value);
        }
    }
}

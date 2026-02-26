package ua0;

import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import qa0.InterfaceC20417b;
import sa0.AbstractC21499m;
import sa0.C21487a;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: ua0.b3 */
/* loaded from: classes6.dex */
public final class C22085b3 implements InterfaceC20417b {

    /* renamed from: a */
    public final InterfaceC20417b f65663a;

    /* renamed from: b */
    public final InterfaceC20417b f65664b;

    /* renamed from: c */
    public final InterfaceC20417b f65665c;

    /* renamed from: d */
    public final InterfaceC21492f f65666d;

    public C22085b3(InterfaceC20417b aSerializer, InterfaceC20417b bSerializer, InterfaceC20417b cSerializer) {
        Intrinsics.checkNotNullParameter(aSerializer, "aSerializer");
        Intrinsics.checkNotNullParameter(bSerializer, "bSerializer");
        Intrinsics.checkNotNullParameter(cSerializer, "cSerializer");
        this.f65663a = aSerializer;
        this.f65664b = bSerializer;
        this.f65665c = cSerializer;
        this.f65666d = AbstractC21499m.m69004d("kotlin.Triple", new InterfaceC21492f[0], new Function1() { // from class: ua0.a3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C22085b3.m70442d(this.f65660a, (C21487a) obj);
            }
        });
    }

    /* renamed from: d */
    public static final Unit m70442d(C22085b3 c22085b3, C21487a buildClassSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        C21487a.m68968b(buildClassSerialDescriptor, "first", c22085b3.f65663a.getDescriptor(), null, false, 12, null);
        C21487a.m68968b(buildClassSerialDescriptor, "second", c22085b3.f65664b.getDescriptor(), null, false, 12, null);
        C21487a.m68968b(buildClassSerialDescriptor, "third", c22085b3.f65665c.getDescriptor(), null, false, 12, null);
        return Unit.INSTANCE;
    }

    /* renamed from: b */
    public final Triple m70443b(InterfaceC21829c interfaceC21829c) {
        Object objM69764c = InterfaceC21829c.a.m69764c(interfaceC21829c, getDescriptor(), 0, this.f65663a, null, 8, null);
        Object objM69764c2 = InterfaceC21829c.a.m69764c(interfaceC21829c, getDescriptor(), 1, this.f65664b, null, 8, null);
        Object objM69764c3 = InterfaceC21829c.a.m69764c(interfaceC21829c, getDescriptor(), 2, this.f65665c, null, 8, null);
        interfaceC21829c.mo60072c(getDescriptor());
        return new Triple(objM69764c, objM69764c2, objM69764c3);
    }

    /* renamed from: c */
    public final Triple m70444c(InterfaceC21829c interfaceC21829c) {
        InterfaceC21829c interfaceC21829c2;
        Object objM69764c = AbstractC22090c3.f65671a;
        Object objM69764c2 = AbstractC22090c3.f65671a;
        Object objM69764c3 = AbstractC22090c3.f65671a;
        while (true) {
            int iMo60093w = interfaceC21829c.mo60093w(getDescriptor());
            if (iMo60093w == -1) {
                interfaceC21829c.mo60072c(getDescriptor());
                if (objM69764c == AbstractC22090c3.f65671a) {
                    throw new SerializationException("Element 'first' is missing");
                }
                if (objM69764c2 == AbstractC22090c3.f65671a) {
                    throw new SerializationException("Element 'second' is missing");
                }
                if (objM69764c3 != AbstractC22090c3.f65671a) {
                    return new Triple(objM69764c, objM69764c2, objM69764c3);
                }
                throw new SerializationException("Element 'third' is missing");
            }
            if (iMo60093w == 0) {
                interfaceC21829c2 = interfaceC21829c;
                objM69764c = InterfaceC21829c.a.m69764c(interfaceC21829c2, getDescriptor(), 0, this.f65663a, null, 8, null);
            } else if (iMo60093w == 1) {
                interfaceC21829c2 = interfaceC21829c;
                objM69764c2 = InterfaceC21829c.a.m69764c(interfaceC21829c2, getDescriptor(), 1, this.f65664b, null, 8, null);
            } else {
                if (iMo60093w != 2) {
                    throw new SerializationException("Unexpected index " + iMo60093w);
                }
                objM69764c3 = InterfaceC21829c.a.m69764c(interfaceC21829c, getDescriptor(), 2, this.f65665c, null, 8, null);
            }
            interfaceC21829c = interfaceC21829c2;
        }
    }

    @Override // qa0.InterfaceC20416a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Triple deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(getDescriptor());
        return interfaceC21829cMo60071b.mo60364n() ? m70443b(interfaceC21829cMo60071b) : m70444c(interfaceC21829cMo60071b);
    }

    @Override // qa0.InterfaceC20427l
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC21832f encoder, Triple value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(getDescriptor());
        interfaceC21830dMo60114b.mo69755k(getDescriptor(), 0, this.f65663a, value.getFirst());
        interfaceC21830dMo60114b.mo69755k(getDescriptor(), 1, this.f65664b, value.getSecond());
        interfaceC21830dMo60114b.mo69755k(getDescriptor(), 2, this.f65665c, value.getThird());
        interfaceC21830dMo60114b.mo60221c(getDescriptor());
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return this.f65666d;
    }
}

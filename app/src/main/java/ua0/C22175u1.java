package ua0;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import qa0.InterfaceC20417b;
import sa0.AbstractC21499m;
import sa0.AbstractC21501o;
import sa0.C21487a;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: ua0.u1 */
/* loaded from: classes3.dex */
public final class C22175u1 implements InterfaceC20417b {

    /* renamed from: a */
    public final Object f65808a;

    /* renamed from: b */
    public List f65809b;

    /* renamed from: c */
    public final Lazy f65810c;

    public C22175u1(final String serialName, Object objectInstance) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(objectInstance, "objectInstance");
        this.f65808a = objectInstance;
        this.f65809b = CollectionsKt.emptyList();
        this.f65810c = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: ua0.s1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22175u1.m70665c(serialName, this);
            }
        });
    }

    /* renamed from: c */
    public static final InterfaceC21492f m70665c(String str, final C22175u1 c22175u1) {
        return AbstractC21499m.m69007g(str, AbstractC21501o.d.f63760a, new InterfaceC21492f[0], new Function1() { // from class: ua0.t1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C22175u1.m70666d(this.f65805a, (C21487a) obj);
            }
        });
    }

    /* renamed from: d */
    public static final Unit m70666d(C22175u1 c22175u1, C21487a buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        buildSerialDescriptor.m68975h(c22175u1.f65809b);
        return Unit.INSTANCE;
    }

    @Override // qa0.InterfaceC20416a
    public Object deserialize(InterfaceC21831e decoder) {
        int iMo60093w;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC21492f descriptor = getDescriptor();
        InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(descriptor);
        if (interfaceC21829cMo60071b.mo60364n() || (iMo60093w = interfaceC21829cMo60071b.mo60093w(getDescriptor())) == -1) {
            Unit unit = Unit.INSTANCE;
            interfaceC21829cMo60071b.mo60072c(descriptor);
            return this.f65808a;
        }
        throw new SerializationException("Unexpected index " + iMo60093w);
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return (InterfaceC21492f) this.f65810c.getValue();
    }

    @Override // qa0.InterfaceC20427l
    public void serialize(InterfaceC21832f encoder, Object value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.mo60114b(getDescriptor()).mo60221c(getDescriptor());
    }
}

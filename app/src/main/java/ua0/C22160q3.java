package ua0;

import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.Uuid;
import qa0.InterfaceC20417b;
import sa0.AbstractC21491e;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: ua0.q3 */
/* loaded from: classes6.dex */
public final class C22160q3 implements InterfaceC20417b {

    /* renamed from: a */
    public static final C22160q3 f65785a = new C22160q3();

    /* renamed from: b */
    public static final InterfaceC21492f f65786b = new C22139m2("kotlin.uuid.Uuid", AbstractC21491e.i.f63734a);

    @Override // qa0.InterfaceC20416a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Uuid deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Uuid.INSTANCE.parse(decoder.mo60198E());
    }

    @Override // qa0.InterfaceC20427l
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC21832f encoder, Uuid value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.mo60135F(value.toString());
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return f65786b;
    }
}

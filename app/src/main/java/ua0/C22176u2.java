package ua0;

import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import sa0.AbstractC21491e;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: ua0.u2 */
/* loaded from: classes3.dex */
public final class C22176u2 implements InterfaceC20417b {

    /* renamed from: a */
    public static final C22176u2 f65811a = new C22176u2();

    /* renamed from: b */
    public static final InterfaceC21492f f65812b = new C22139m2("kotlin.Short", AbstractC21491e.h.f63733a);

    @Override // qa0.InterfaceC20416a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Short deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Short.valueOf(decoder.mo60212q());
    }

    /* renamed from: b */
    public void m70668b(InterfaceC21832f encoder, short s11) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.mo60140t(s11);
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return f65812b;
    }

    @Override // qa0.InterfaceC20427l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC21832f interfaceC21832f, Object obj) {
        m70668b(interfaceC21832f, ((Number) obj).shortValue());
    }
}

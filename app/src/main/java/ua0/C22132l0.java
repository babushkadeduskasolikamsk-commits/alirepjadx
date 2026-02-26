package ua0;

import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import sa0.AbstractC21491e;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: ua0.l0 */
/* loaded from: classes3.dex */
public final class C22132l0 implements InterfaceC20417b {

    /* renamed from: a */
    public static final C22132l0 f65750a = new C22132l0();

    /* renamed from: b */
    public static final InterfaceC21492f f65751b = new C22139m2("kotlin.Float", AbstractC21491e.e.f63730a);

    @Override // qa0.InterfaceC20416a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Float.valueOf(decoder.mo60213r());
    }

    /* renamed from: b */
    public void m70573b(InterfaceC21832f encoder, float f11) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.mo60225x(f11);
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return f65751b;
    }

    @Override // qa0.InterfaceC20427l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC21832f interfaceC21832f, Object obj) {
        m70573b(interfaceC21832f, ((Number) obj).floatValue());
    }
}

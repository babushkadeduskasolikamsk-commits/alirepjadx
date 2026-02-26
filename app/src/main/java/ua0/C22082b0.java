package ua0;

import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import sa0.AbstractC21491e;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: ua0.b0 */
/* loaded from: classes3.dex */
public final class C22082b0 implements InterfaceC20417b {

    /* renamed from: a */
    public static final C22082b0 f65661a = new C22082b0();

    /* renamed from: b */
    public static final InterfaceC21492f f65662b = new C22139m2("kotlin.Double", AbstractC21491e.d.f63729a);

    @Override // qa0.InterfaceC20416a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Double deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Double.valueOf(decoder.mo60214t());
    }

    /* renamed from: b */
    public void m70439b(InterfaceC21832f encoder, double d11) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.mo60222f(d11);
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return f65662b;
    }

    @Override // qa0.InterfaceC20427l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC21832f interfaceC21832f, Object obj) {
        m70439b(interfaceC21832f, ((Number) obj).doubleValue());
    }
}

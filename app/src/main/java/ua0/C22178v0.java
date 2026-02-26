package ua0;

import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import sa0.AbstractC21491e;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: ua0.v0 */
/* loaded from: classes3.dex */
public final class C22178v0 implements InterfaceC20417b {

    /* renamed from: a */
    public static final C22178v0 f65814a = new C22178v0();

    /* renamed from: b */
    public static final InterfaceC21492f f65815b = new C22139m2("kotlin.Int", AbstractC21491e.f.f63731a);

    @Override // qa0.InterfaceC20416a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Integer.valueOf(decoder.mo60209i());
    }

    /* renamed from: b */
    public void m70671b(InterfaceC21832f encoder, int i11) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.mo60136E(i11);
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return f65815b;
    }

    @Override // qa0.InterfaceC20427l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC21832f interfaceC21832f, Object obj) {
        m70671b(interfaceC21832f, ((Number) obj).intValue());
    }
}

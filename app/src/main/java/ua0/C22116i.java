package ua0;

import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import sa0.AbstractC21491e;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: ua0.i */
/* loaded from: classes3.dex */
public final class C22116i implements InterfaceC20417b {

    /* renamed from: a */
    public static final C22116i f65724a = new C22116i();

    /* renamed from: b */
    public static final InterfaceC21492f f65725b = new C22139m2("kotlin.Boolean", AbstractC21491e.a.f63726a);

    @Override // qa0.InterfaceC20416a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Boolean.valueOf(decoder.mo60216v());
    }

    /* renamed from: b */
    public void m70531b(InterfaceC21832f encoder, boolean z11) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.mo60224v(z11);
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return f65725b;
    }

    @Override // qa0.InterfaceC20427l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC21832f interfaceC21832f, Object obj) {
        m70531b(interfaceC21832f, ((Boolean) obj).booleanValue());
    }
}

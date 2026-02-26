package ua0;

import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import sa0.AbstractC21491e;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: ua0.r */
/* loaded from: classes3.dex */
public final class C22161r implements InterfaceC20417b {

    /* renamed from: a */
    public static final C22161r f65787a = new C22161r();

    /* renamed from: b */
    public static final InterfaceC21492f f65788b = new C22139m2("kotlin.Char", AbstractC21491e.c.f63728a);

    @Override // qa0.InterfaceC20416a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Character deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Character.valueOf(decoder.mo60217y());
    }

    /* renamed from: b */
    public void m70643b(InterfaceC21832f encoder, char c11) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.mo60226z(c11);
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return f65788b;
    }

    @Override // qa0.InterfaceC20427l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC21832f interfaceC21832f, Object obj) {
        m70643b(interfaceC21832f, ((Character) obj).charValue());
    }
}

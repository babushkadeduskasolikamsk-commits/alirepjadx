package ua0;

import kotlin.UInt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: ua0.i3 */
/* loaded from: classes3.dex */
public final class C22120i3 implements InterfaceC20417b {

    /* renamed from: a */
    public static final C22120i3 f65730a = new C22120i3();

    /* renamed from: b */
    public static final InterfaceC21492f f65731b = AbstractC22166s0.m70646a("kotlin.UInt", AbstractC20722a.m66284F(IntCompanionObject.INSTANCE));

    /* renamed from: a */
    public int m70542a(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return UInt.m74412constructorimpl(decoder.mo60076j(getDescriptor()).mo60209i());
    }

    /* renamed from: b */
    public void m70543b(InterfaceC21832f encoder, int i11) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.mo60117g(getDescriptor()).mo60136E(i11);
    }

    @Override // qa0.InterfaceC20416a
    public /* bridge */ /* synthetic */ Object deserialize(InterfaceC21831e interfaceC21831e) {
        return UInt.m74406boximpl(m70542a(interfaceC21831e));
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return f65731b;
    }

    @Override // qa0.InterfaceC20427l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC21832f interfaceC21832f, Object obj) {
        m70543b(interfaceC21832f, ((UInt) obj).getData());
    }
}

package ua0;

import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.ShortCompanionObject;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: ua0.o3 */
/* loaded from: classes3.dex */
public final class C22150o3 implements InterfaceC20417b {

    /* renamed from: a */
    public static final C22150o3 f65769a = new C22150o3();

    /* renamed from: b */
    public static final InterfaceC21492f f65770b = AbstractC22166s0.m70646a("kotlin.UShort", AbstractC20722a.m66286H(ShortCompanionObject.INSTANCE));

    /* renamed from: a */
    public short m70619a(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return UShort.m74598constructorimpl(decoder.mo60076j(getDescriptor()).mo60212q());
    }

    /* renamed from: b */
    public void m70620b(InterfaceC21832f encoder, short s11) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.mo60117g(getDescriptor()).mo60140t(s11);
    }

    @Override // qa0.InterfaceC20416a
    public /* bridge */ /* synthetic */ Object deserialize(InterfaceC21831e interfaceC21831e) {
        return UShort.m74592boximpl(m70619a(interfaceC21831e));
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return f65770b;
    }

    @Override // qa0.InterfaceC20427l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC21832f interfaceC21832f, Object obj) {
        m70620b(interfaceC21832f, ((UShort) obj).getData());
    }
}

package ua0;

import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: ua0.f3 */
/* loaded from: classes3.dex */
public final class C22105f3 implements InterfaceC20417b {

    /* renamed from: a */
    public static final C22105f3 f65695a = new C22105f3();

    /* renamed from: b */
    public static final InterfaceC21492f f65696b = AbstractC22166s0.m70646a("kotlin.UByte", AbstractC20722a.m66280B(ByteCompanionObject.INSTANCE));

    /* renamed from: a */
    public byte m70490a(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return UByte.m74335constructorimpl(decoder.mo60076j(getDescriptor()).mo60199H());
    }

    /* renamed from: b */
    public void m70491b(InterfaceC21832f encoder, byte b11) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.mo60117g(getDescriptor()).mo60138h(b11);
    }

    @Override // qa0.InterfaceC20416a
    public /* bridge */ /* synthetic */ Object deserialize(InterfaceC21831e interfaceC21831e) {
        return UByte.m74329boximpl(m70490a(interfaceC21831e));
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return f65696b;
    }

    @Override // qa0.InterfaceC20427l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC21832f interfaceC21832f, Object obj) {
        m70491b(interfaceC21832f, ((UByte) obj).getData());
    }
}

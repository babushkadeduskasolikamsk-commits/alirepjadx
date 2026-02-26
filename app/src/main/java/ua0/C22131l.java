package ua0;

import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import sa0.AbstractC21491e;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: ua0.l */
/* loaded from: classes3.dex */
public final class C22131l implements InterfaceC20417b {

    /* renamed from: a */
    public static final C22131l f65748a = new C22131l();

    /* renamed from: b */
    public static final InterfaceC21492f f65749b = new C22139m2("kotlin.Byte", AbstractC21491e.b.f63727a);

    @Override // qa0.InterfaceC20416a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Byte deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Byte.valueOf(decoder.mo60199H());
    }

    /* renamed from: b */
    public void m70571b(InterfaceC21832f encoder, byte b11) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.mo60138h(b11);
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return f65749b;
    }

    @Override // qa0.InterfaceC20427l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC21832f interfaceC21832f, Object obj) {
        m70571b(interfaceC21832f, ((Number) obj).byteValue());
    }
}

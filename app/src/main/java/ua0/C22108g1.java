package ua0;

import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import sa0.AbstractC21491e;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: ua0.g1 */
/* loaded from: classes3.dex */
public final class C22108g1 implements InterfaceC20417b {

    /* renamed from: a */
    public static final C22108g1 f65701a = new C22108g1();

    /* renamed from: b */
    public static final InterfaceC21492f f65702b = new C22139m2("kotlin.Long", AbstractC21491e.g.f63732a);

    @Override // qa0.InterfaceC20416a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Long deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Long.valueOf(decoder.mo60211m());
    }

    /* renamed from: b */
    public void m70495b(InterfaceC21832f encoder, long j11) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.mo60139n(j11);
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return f65702b;
    }

    @Override // qa0.InterfaceC20427l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC21832f interfaceC21832f, Object obj) {
        m70495b(interfaceC21832f, ((Number) obj).longValue());
    }
}

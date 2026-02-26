package ua0;

import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import qa0.InterfaceC20417b;
import sa0.AbstractC21491e;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: ua0.c0 */
/* loaded from: classes3.dex */
public final class C22087c0 implements InterfaceC20417b {

    /* renamed from: a */
    public static final C22087c0 f65667a = new C22087c0();

    /* renamed from: b */
    public static final InterfaceC21492f f65668b = new C22139m2("kotlin.time.Duration", AbstractC21491e.i.f63734a);

    /* renamed from: a */
    public long m70449a(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Duration.INSTANCE.m75749parseIsoStringUwyO8pc(decoder.mo60198E());
    }

    /* renamed from: b */
    public void m70450b(InterfaceC21832f encoder, long j11) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.mo60135F(Duration.m75694toIsoStringimpl(j11));
    }

    @Override // qa0.InterfaceC20416a
    public /* bridge */ /* synthetic */ Object deserialize(InterfaceC21831e interfaceC21831e) {
        return Duration.m75654boximpl(m70449a(interfaceC21831e));
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return f65668b;
    }

    @Override // qa0.InterfaceC20427l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC21832f interfaceC21832f, Object obj) {
        m70450b(interfaceC21832f, ((Duration) obj).getRawValue());
    }
}

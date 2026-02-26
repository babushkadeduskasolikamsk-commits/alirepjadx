package ua0;

import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: ua0.l3 */
/* loaded from: classes3.dex */
public final class C22135l3 implements InterfaceC20417b {

    /* renamed from: a */
    public static final C22135l3 f65754a = new C22135l3();

    /* renamed from: b */
    public static final InterfaceC21492f f65755b = AbstractC22166s0.m70646a("kotlin.ULong", AbstractC20722a.m66285G(LongCompanionObject.INSTANCE));

    /* renamed from: a */
    public long m70580a(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return ULong.m74491constructorimpl(decoder.mo60076j(getDescriptor()).mo60211m());
    }

    /* renamed from: b */
    public void m70581b(InterfaceC21832f encoder, long j11) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.mo60117g(getDescriptor()).mo60139n(j11);
    }

    @Override // qa0.InterfaceC20416a
    public /* bridge */ /* synthetic */ Object deserialize(InterfaceC21831e interfaceC21831e) {
        return ULong.m74485boximpl(m70580a(interfaceC21831e));
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return f65755b;
    }

    @Override // qa0.InterfaceC20427l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC21832f interfaceC21832f, Object obj) {
        m70581b(interfaceC21832f, ((ULong) obj).getData());
    }
}

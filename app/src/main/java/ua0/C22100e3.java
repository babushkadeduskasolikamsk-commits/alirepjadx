package ua0;

import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;

/* renamed from: ua0.e3 */
/* loaded from: classes3.dex */
public final class C22100e3 extends AbstractC22134l2 implements InterfaceC20417b {

    /* renamed from: c */
    public static final C22100e3 f65689c = new C22100e3();

    public C22100e3() {
        super(AbstractC20722a.m66311v(UByte.INSTANCE));
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: e */
    public /* bridge */ /* synthetic */ int mo70408e(Object obj) {
        return m70471v(((UByteArray) obj).getStorage());
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: k */
    public /* bridge */ /* synthetic */ Object mo70413k(Object obj) {
        return m70474y(((UByteArray) obj).getStorage());
    }

    @Override // ua0.AbstractC22134l2
    /* renamed from: r */
    public /* bridge */ /* synthetic */ Object mo70415r() {
        return UByteArray.m74386boximpl(m70472w());
    }

    @Override // ua0.AbstractC22134l2
    /* renamed from: u */
    public /* bridge */ /* synthetic */ void mo70416u(InterfaceC21830d interfaceC21830d, Object obj, int i11) {
        m70475z(interfaceC21830d, ((UByteArray) obj).getStorage(), i11);
    }

    /* renamed from: v */
    public int m70471v(byte[] collectionSize) {
        Intrinsics.checkNotNullParameter(collectionSize, "$this$collectionSize");
        return UByteArray.m74394getSizeimpl(collectionSize);
    }

    /* renamed from: w */
    public byte[] m70472w() {
        return UByteArray.m74387constructorimpl(0);
    }

    @Override // ua0.AbstractC22177v, ua0.AbstractC22076a
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo70411h(InterfaceC21829c decoder, int i11, C22095d3 builder, boolean z11) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.m70467e(UByte.m74335constructorimpl(decoder.mo60366p(getDescriptor(), i11).mo60199H()));
    }

    /* renamed from: y */
    public C22095d3 m70474y(byte[] toBuilder) {
        Intrinsics.checkNotNullParameter(toBuilder, "$this$toBuilder");
        return new C22095d3(toBuilder, null);
    }

    /* renamed from: z */
    public void m70475z(InterfaceC21830d encoder, byte[] content, int i11) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.mo69761y(getDescriptor(), i12).mo60138h(UByteArray.m74393getw2LRezQ(content, i12));
        }
    }
}

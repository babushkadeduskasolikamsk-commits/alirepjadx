package ua0;

import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;

/* renamed from: ua0.n3 */
/* loaded from: classes3.dex */
public final class C22145n3 extends AbstractC22134l2 implements InterfaceC20417b {

    /* renamed from: c */
    public static final C22145n3 f65762c = new C22145n3();

    public C22145n3() {
        super(AbstractC20722a.m66314y(UShort.INSTANCE));
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: e */
    public /* bridge */ /* synthetic */ int mo70408e(Object obj) {
        return m70597v(((UShortArray) obj).getStorage());
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: k */
    public /* bridge */ /* synthetic */ Object mo70413k(Object obj) {
        return m70600y(((UShortArray) obj).getStorage());
    }

    @Override // ua0.AbstractC22134l2
    /* renamed from: r */
    public /* bridge */ /* synthetic */ Object mo70415r() {
        return UShortArray.m74649boximpl(m70598w());
    }

    @Override // ua0.AbstractC22134l2
    /* renamed from: u */
    public /* bridge */ /* synthetic */ void mo70416u(InterfaceC21830d interfaceC21830d, Object obj, int i11) {
        m70601z(interfaceC21830d, ((UShortArray) obj).getStorage(), i11);
    }

    /* renamed from: v */
    public int m70597v(short[] collectionSize) {
        Intrinsics.checkNotNullParameter(collectionSize, "$this$collectionSize");
        return UShortArray.m74657getSizeimpl(collectionSize);
    }

    /* renamed from: w */
    public short[] m70598w() {
        return UShortArray.m74650constructorimpl(0);
    }

    @Override // ua0.AbstractC22177v, ua0.AbstractC22076a
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo70411h(InterfaceC21829c decoder, int i11, C22140m3 builder, boolean z11) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.m70589e(UShort.m74598constructorimpl(decoder.mo60366p(getDescriptor(), i11).mo60212q()));
    }

    /* renamed from: y */
    public C22140m3 m70600y(short[] toBuilder) {
        Intrinsics.checkNotNullParameter(toBuilder, "$this$toBuilder");
        return new C22140m3(toBuilder, null);
    }

    /* renamed from: z */
    public void m70601z(InterfaceC21830d encoder, short[] content, int i11) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.mo69761y(getDescriptor(), i12).mo60140t(UShortArray.m74656getMh2AYeg(content, i12));
        }
    }
}

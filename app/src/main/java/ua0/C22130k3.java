package ua0;

import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;

/* renamed from: ua0.k3 */
/* loaded from: classes3.dex */
public final class C22130k3 extends AbstractC22134l2 implements InterfaceC20417b {

    /* renamed from: c */
    public static final C22130k3 f65747c = new C22130k3();

    public C22130k3() {
        super(AbstractC20722a.m66313x(ULong.INSTANCE));
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: e */
    public /* bridge */ /* synthetic */ int mo70408e(Object obj) {
        return m70565v(((ULongArray) obj).getStorage());
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: k */
    public /* bridge */ /* synthetic */ Object mo70413k(Object obj) {
        return m70568y(((ULongArray) obj).getStorage());
    }

    @Override // ua0.AbstractC22134l2
    /* renamed from: r */
    public /* bridge */ /* synthetic */ Object mo70415r() {
        return ULongArray.m74544boximpl(m70566w());
    }

    @Override // ua0.AbstractC22134l2
    /* renamed from: u */
    public /* bridge */ /* synthetic */ void mo70416u(InterfaceC21830d interfaceC21830d, Object obj, int i11) {
        m70569z(interfaceC21830d, ((ULongArray) obj).getStorage(), i11);
    }

    /* renamed from: v */
    public int m70565v(long[] collectionSize) {
        Intrinsics.checkNotNullParameter(collectionSize, "$this$collectionSize");
        return ULongArray.m74552getSizeimpl(collectionSize);
    }

    /* renamed from: w */
    public long[] m70566w() {
        return ULongArray.m74545constructorimpl(0);
    }

    @Override // ua0.AbstractC22177v, ua0.AbstractC22076a
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo70411h(InterfaceC21829c decoder, int i11, C22125j3 builder, boolean z11) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.m70549e(ULong.m74491constructorimpl(decoder.mo60366p(getDescriptor(), i11).mo60211m()));
    }

    /* renamed from: y */
    public C22125j3 m70568y(long[] toBuilder) {
        Intrinsics.checkNotNullParameter(toBuilder, "$this$toBuilder");
        return new C22125j3(toBuilder, null);
    }

    /* renamed from: z */
    public void m70569z(InterfaceC21830d encoder, long[] content, int i11) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.mo69761y(getDescriptor(), i12).mo60139n(ULongArray.m74551getsVKNKU(content, i12));
        }
    }
}

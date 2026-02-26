package ua0;

import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;

/* renamed from: ua0.h3 */
/* loaded from: classes3.dex */
public final class C22115h3 extends AbstractC22134l2 implements InterfaceC20417b {

    /* renamed from: c */
    public static final C22115h3 f65723c = new C22115h3();

    public C22115h3() {
        super(AbstractC20722a.m66312w(UInt.INSTANCE));
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: e */
    public /* bridge */ /* synthetic */ int mo70408e(Object obj) {
        return m70525v(((UIntArray) obj).getStorage());
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: k */
    public /* bridge */ /* synthetic */ Object mo70413k(Object obj) {
        return m70528y(((UIntArray) obj).getStorage());
    }

    @Override // ua0.AbstractC22134l2
    /* renamed from: r */
    public /* bridge */ /* synthetic */ Object mo70415r() {
        return UIntArray.m74465boximpl(m70526w());
    }

    @Override // ua0.AbstractC22134l2
    /* renamed from: u */
    public /* bridge */ /* synthetic */ void mo70416u(InterfaceC21830d interfaceC21830d, Object obj, int i11) {
        m70529z(interfaceC21830d, ((UIntArray) obj).getStorage(), i11);
    }

    /* renamed from: v */
    public int m70525v(int[] collectionSize) {
        Intrinsics.checkNotNullParameter(collectionSize, "$this$collectionSize");
        return UIntArray.m74473getSizeimpl(collectionSize);
    }

    /* renamed from: w */
    public int[] m70526w() {
        return UIntArray.m74466constructorimpl(0);
    }

    @Override // ua0.AbstractC22177v, ua0.AbstractC22076a
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo70411h(InterfaceC21829c decoder, int i11, C22110g3 builder, boolean z11) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.m70512e(UInt.m74412constructorimpl(decoder.mo60366p(getDescriptor(), i11).mo60209i()));
    }

    /* renamed from: y */
    public C22110g3 m70528y(int[] toBuilder) {
        Intrinsics.checkNotNullParameter(toBuilder, "$this$toBuilder");
        return new C22110g3(toBuilder, null);
    }

    /* renamed from: z */
    public void m70529z(InterfaceC21830d encoder, int[] content, int i11) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.mo69761y(getDescriptor(), i12).mo60136E(UIntArray.m74472getpVg5ArA(content, i12));
        }
    }
}

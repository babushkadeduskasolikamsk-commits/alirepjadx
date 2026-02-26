package ua0;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;

/* renamed from: ua0.f1 */
/* loaded from: classes3.dex */
public final class C22103f1 extends AbstractC22134l2 implements InterfaceC20417b {

    /* renamed from: c */
    public static final C22103f1 f65693c = new C22103f1();

    public C22103f1() {
        super(AbstractC20722a.m66285G(LongCompanionObject.INSTANCE));
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public int mo70408e(long[] jArr) {
        Intrinsics.checkNotNullParameter(jArr, "<this>");
        return jArr.length;
    }

    @Override // ua0.AbstractC22134l2
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public long[] mo70415r() {
        return new long[0];
    }

    @Override // ua0.AbstractC22177v, ua0.AbstractC22076a
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo70411h(InterfaceC21829c decoder, int i11, C22098e1 builder, boolean z11) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.m70469e(decoder.mo60365o(getDescriptor(), i11));
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public C22098e1 mo70413k(long[] jArr) {
        Intrinsics.checkNotNullParameter(jArr, "<this>");
        return new C22098e1(jArr);
    }

    @Override // ua0.AbstractC22134l2
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo70416u(InterfaceC21830d encoder, long[] content, int i11) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.mo69753i(getDescriptor(), i12, content[i12]);
        }
    }
}

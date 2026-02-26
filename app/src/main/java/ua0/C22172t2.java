package ua0;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.ShortCompanionObject;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;

/* renamed from: ua0.t2 */
/* loaded from: classes3.dex */
public final class C22172t2 extends AbstractC22134l2 implements InterfaceC20417b {

    /* renamed from: c */
    public static final C22172t2 f65806c = new C22172t2();

    public C22172t2() {
        super(AbstractC20722a.m66286H(ShortCompanionObject.INSTANCE));
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public int mo70408e(short[] sArr) {
        Intrinsics.checkNotNullParameter(sArr, "<this>");
        return sArr.length;
    }

    @Override // ua0.AbstractC22134l2
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public short[] mo70415r() {
        return new short[0];
    }

    @Override // ua0.AbstractC22177v, ua0.AbstractC22076a
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo70411h(InterfaceC21829c decoder, int i11, C22168s2 builder, boolean z11) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.m70647e(decoder.mo60368z(getDescriptor(), i11));
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public C22168s2 mo70413k(short[] sArr) {
        Intrinsics.checkNotNullParameter(sArr, "<this>");
        return new C22168s2(sArr);
    }

    @Override // ua0.AbstractC22134l2
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo70416u(InterfaceC21830d encoder, short[] content, int i11) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.mo69748B(getDescriptor(), i12, content[i12]);
        }
    }
}

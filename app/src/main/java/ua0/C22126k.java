package ua0;

import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;

/* renamed from: ua0.k */
/* loaded from: classes3.dex */
public final class C22126k extends AbstractC22134l2 implements InterfaceC20417b {

    /* renamed from: c */
    public static final C22126k f65742c = new C22126k();

    public C22126k() {
        super(AbstractC20722a.m66280B(ByteCompanionObject.INSTANCE));
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public int mo70408e(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return bArr.length;
    }

    @Override // ua0.AbstractC22134l2
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public byte[] mo70415r() {
        return new byte[0];
    }

    @Override // ua0.AbstractC22177v, ua0.AbstractC22076a
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo70411h(InterfaceC21829c decoder, int i11, C22121j builder, boolean z11) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.m70544e(decoder.mo60360e(getDescriptor(), i11));
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public C22121j mo70413k(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return new C22121j(bArr);
    }

    @Override // ua0.AbstractC22134l2
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo70416u(InterfaceC21830d encoder, byte[] content, int i11) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.mo69758p(getDescriptor(), i12, content[i12]);
        }
    }
}

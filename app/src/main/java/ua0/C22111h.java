package ua0;

import kotlin.jvm.internal.BooleanCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;

/* renamed from: ua0.h */
/* loaded from: classes3.dex */
public final class C22111h extends AbstractC22134l2 implements InterfaceC20417b {

    /* renamed from: c */
    public static final C22111h f65717c = new C22111h();

    public C22111h() {
        super(AbstractC20722a.m66279A(BooleanCompanionObject.INSTANCE));
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public int mo70408e(boolean[] zArr) {
        Intrinsics.checkNotNullParameter(zArr, "<this>");
        return zArr.length;
    }

    @Override // ua0.AbstractC22134l2
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public boolean[] mo70415r() {
        return new boolean[0];
    }

    @Override // ua0.AbstractC22177v, ua0.AbstractC22076a
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo70411h(InterfaceC21829c decoder, int i11, C22106g builder, boolean z11) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.m70492e(decoder.mo60361f(getDescriptor(), i11));
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public C22106g mo70413k(boolean[] zArr) {
        Intrinsics.checkNotNullParameter(zArr, "<this>");
        return new C22106g(zArr);
    }

    @Override // ua0.AbstractC22134l2
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo70416u(InterfaceC21830d encoder, boolean[] content, int i11) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.mo69749C(getDescriptor(), i12, content[i12]);
        }
    }
}

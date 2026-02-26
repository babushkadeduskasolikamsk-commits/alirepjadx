package ua0;

import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;

/* renamed from: ua0.q */
/* loaded from: classes3.dex */
public final class C22156q extends AbstractC22134l2 implements InterfaceC20417b {

    /* renamed from: c */
    public static final C22156q f65781c = new C22156q();

    public C22156q() {
        super(AbstractC20722a.m66281C(CharCompanionObject.INSTANCE));
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public int mo70408e(char[] cArr) {
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        return cArr.length;
    }

    @Override // ua0.AbstractC22134l2
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public char[] mo70415r() {
        return new char[0];
    }

    @Override // ua0.AbstractC22177v, ua0.AbstractC22076a
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo70411h(InterfaceC21829c decoder, int i11, C22151p builder, boolean z11) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.m70621e(decoder.mo60362g(getDescriptor(), i11));
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public C22151p mo70413k(char[] cArr) {
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        return new C22151p(cArr);
    }

    @Override // ua0.AbstractC22134l2
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo70416u(InterfaceC21830d encoder, char[] content, int i11) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.mo69760w(getDescriptor(), i12, content[i12]);
        }
    }
}

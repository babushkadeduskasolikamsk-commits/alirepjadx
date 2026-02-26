package p315j$.util.stream;

import java.util.function.LongBinaryOperator;

/* renamed from: j$.util.stream.u1 */
/* loaded from: classes2.dex */
public final class C17332u1 extends AbstractC17327t1 {

    /* renamed from: h */
    public final /* synthetic */ LongBinaryOperator f50269h;

    /* renamed from: i */
    public final /* synthetic */ long f50270i;

    @Override // p315j$.util.stream.AbstractC17327t1
    /* renamed from: D0 */
    public final InterfaceC17172O1 mo56345D0() {
        return new C17162M1(this.f50270i, this.f50269h);
    }

    public C17332u1(EnumC17212W2 enumC17212W2, LongBinaryOperator longBinaryOperator, long j11) {
        this.f50269h = longBinaryOperator;
        this.f50270i = j11;
    }
}

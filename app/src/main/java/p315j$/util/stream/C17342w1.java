package p315j$.util.stream;

import java.util.function.BinaryOperator;
import java.util.function.DoubleBinaryOperator;
import java.util.function.IntBinaryOperator;
import java.util.function.LongBinaryOperator;

/* renamed from: j$.util.stream.w1 */
/* loaded from: classes2.dex */
public final class C17342w1 extends AbstractC17327t1 {

    /* renamed from: h */
    public final /* synthetic */ int f50283h;

    /* renamed from: i */
    public final /* synthetic */ Object f50284i;

    public /* synthetic */ C17342w1(EnumC17212W2 enumC17212W2, Object obj, int i11) {
        this.f50283h = i11;
        this.f50284i = obj;
    }

    @Override // p315j$.util.stream.AbstractC17327t1
    /* renamed from: D0 */
    public final InterfaceC17172O1 mo56345D0() {
        switch (this.f50283h) {
            case 0:
                return new C17167N1((LongBinaryOperator) this.f50284i);
            case 1:
                return new C17357z1((DoubleBinaryOperator) this.f50284i);
            case 2:
                return new C17122E1((BinaryOperator) this.f50284i);
            default:
                return new C17152K1((IntBinaryOperator) this.f50284i);
        }
    }
}

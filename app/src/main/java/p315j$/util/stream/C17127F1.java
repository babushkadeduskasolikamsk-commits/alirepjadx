package p315j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Supplier;

/* renamed from: j$.util.stream.F1 */
/* loaded from: classes2.dex */
public final class C17127F1 extends AbstractC17327t1 {

    /* renamed from: h */
    public final /* synthetic */ BinaryOperator f49935h;

    /* renamed from: i */
    public final /* synthetic */ BiConsumer f49936i;

    /* renamed from: j */
    public final /* synthetic */ Supplier f49937j;

    /* renamed from: k */
    public final /* synthetic */ Collector f49938k;

    @Override // p315j$.util.stream.AbstractC17327t1
    /* renamed from: D0 */
    public final InterfaceC17172O1 mo56345D0() {
        return new C17132G1(this.f49937j, this.f49936i, this.f49935h);
    }

    @Override // p315j$.util.stream.AbstractC17327t1, p315j$.util.stream.InterfaceC17134G3
    /* renamed from: u */
    public final int mo56321u() {
        if (this.f49938k.characteristics().contains(EnumC17260g.UNORDERED)) {
            return EnumC17207V2.f50077r;
        }
        return 0;
    }

    public C17127F1(EnumC17212W2 enumC17212W2, BinaryOperator binaryOperator, BiConsumer biConsumer, Supplier supplier, Collector collector) {
        this.f49935h = binaryOperator;
        this.f49936i = biConsumer;
        this.f49937j = supplier;
        this.f49938k = collector;
    }
}

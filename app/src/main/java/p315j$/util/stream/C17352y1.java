package p315j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.ObjDoubleConsumer;
import java.util.function.ObjIntConsumer;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;

/* renamed from: j$.util.stream.y1 */
/* loaded from: classes2.dex */
public final class C17352y1 extends AbstractC17327t1 {

    /* renamed from: h */
    public final /* synthetic */ int f50294h;

    /* renamed from: i */
    public final /* synthetic */ Object f50295i;

    /* renamed from: j */
    public final /* synthetic */ Object f50296j;

    /* renamed from: k */
    public final /* synthetic */ Object f50297k;

    public /* synthetic */ C17352y1(EnumC17212W2 enumC17212W2, Object obj, Object obj2, Object obj3, int i11) {
        this.f50294h = i11;
        this.f50296j = obj;
        this.f50297k = obj2;
        this.f50295i = obj3;
    }

    @Override // p315j$.util.stream.AbstractC17327t1
    /* renamed from: D0 */
    public final InterfaceC17172O1 mo56345D0() {
        switch (this.f50294h) {
            case 0:
                return new C17337v1((Supplier) this.f50295i, (ObjLongConsumer) this.f50297k, (C17300o) this.f50296j);
            case 1:
                return new C17107B1((Supplier) this.f50295i, (ObjDoubleConsumer) this.f50297k, (C17300o) this.f50296j);
            case 2:
                return new C17117D1(this.f50295i, (BiFunction) this.f50297k, (BinaryOperator) this.f50296j);
            case 3:
                return new C17137H1((Supplier) this.f50295i, (BiConsumer) this.f50297k, (BiConsumer) this.f50296j);
            default:
                return new C17157L1((Supplier) this.f50295i, (ObjIntConsumer) this.f50297k, (C17300o) this.f50296j);
        }
    }
}

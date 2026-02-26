package p315j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.stream.o */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17300o implements BinaryOperator {

    /* renamed from: a */
    public final /* synthetic */ int f50213a;

    /* renamed from: b */
    public final /* synthetic */ BiConsumer f50214b;

    public /* synthetic */ C17300o(BiConsumer biConsumer, int i11) {
        this.f50213a = i11;
        this.f50214b = biConsumer;
    }

    public final /* synthetic */ BiFunction andThen(Function function) {
        switch (this.f50213a) {
        }
        return AbstractC16906a.m55947d(this, function);
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f50213a) {
            case 0:
                this.f50214b.accept(obj, obj2);
                break;
            case 1:
                this.f50214b.accept(obj, obj2);
                break;
            default:
                this.f50214b.accept(obj, obj2);
                break;
        }
        return obj;
    }
}

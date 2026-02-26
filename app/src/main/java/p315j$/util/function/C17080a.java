package p315j$.util.function;

import java.util.Comparator;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.function.a */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17080a implements BinaryOperator {

    /* renamed from: a */
    public final /* synthetic */ int f49854a;

    /* renamed from: b */
    public final /* synthetic */ Comparator f49855b;

    public /* synthetic */ C17080a(Comparator comparator, int i11) {
        this.f49854a = i11;
        this.f49855b = comparator;
    }

    public final /* synthetic */ BiFunction andThen(Function function) {
        switch (this.f49854a) {
        }
        return AbstractC16906a.m55947d(this, function);
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f49854a) {
            case 0:
                if (this.f49855b.compare(obj, obj2) < 0) {
                    break;
                }
                break;
            default:
                if (this.f49855b.compare(obj, obj2) > 0) {
                    break;
                }
                break;
        }
        return obj2;
    }
}

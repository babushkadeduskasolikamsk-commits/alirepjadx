package p315j$.util.function;

import java.util.function.Function;

/* renamed from: j$.util.function.c */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17082c implements Function {

    /* renamed from: a */
    public final /* synthetic */ int f49858a;

    /* renamed from: b */
    public final /* synthetic */ Function f49859b;

    /* renamed from: c */
    public final /* synthetic */ Function f49860c;

    public /* synthetic */ C17082c(Function function, Function function2, int i11) {
        this.f49858a = i11;
        this.f49859b = function;
        this.f49860c = function2;
    }

    public final /* synthetic */ Function andThen(Function function) {
        switch (this.f49858a) {
        }
        return Function$CC.$default$andThen(this, function);
    }

    public final /* synthetic */ Function compose(Function function) {
        switch (this.f49858a) {
        }
        return Function$CC.$default$compose(this, function);
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f49858a) {
            case 0:
                return this.f49860c.apply(this.f49859b.apply(obj));
            default:
                return this.f49859b.apply(this.f49860c.apply(obj));
        }
    }
}

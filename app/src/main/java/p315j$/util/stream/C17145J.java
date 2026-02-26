package p315j$.util.stream;

import java.util.function.IntFunction;
import java.util.function.LongFunction;
import p315j$.util.C17079f;
import p315j$.util.stream.IntStream;

/* renamed from: j$.util.stream.J */
/* loaded from: classes2.dex */
public final class C17145J implements IntFunction, LongFunction {

    /* renamed from: a */
    public IntFunction f49972a;

    @Override // java.util.function.IntFunction
    public Object apply(int i11) {
        Object objApply = this.f49972a.apply(i11);
        if (objApply == null) {
            return null;
        }
        if (objApply instanceof IntStream) {
            return IntStream.Wrapper.convert((IntStream) objApply);
        }
        if (objApply instanceof java.util.stream.IntStream) {
            return IntStream.VivifiedWrapper.convert((java.util.stream.IntStream) objApply);
        }
        C17079f.m56325a(objApply.getClass(), "java.util.stream.IntStream");
        throw null;
    }

    @Override // java.util.function.LongFunction
    public Object apply(long j11) {
        return AbstractC17327t1.m56514Y(j11, this.f49972a);
    }
}

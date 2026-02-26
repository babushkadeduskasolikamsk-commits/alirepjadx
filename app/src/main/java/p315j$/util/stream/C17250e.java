package p315j$.util.stream;

import java.util.Iterator;
import java.util.stream.BaseStream;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import p315j$.util.C17034L;
import p315j$.util.Spliterator;
import p315j$.util.stream.IntStream;
import p315j$.util.stream.Stream;

/* renamed from: j$.util.stream.e */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17250e implements BaseStream {

    /* renamed from: a */
    public final /* synthetic */ BaseStream f50157a;

    public /* synthetic */ C17250e(BaseStream baseStream) {
        this.f50157a = baseStream;
    }

    /* renamed from: f */
    public static /* synthetic */ BaseStream m56463f(BaseStream baseStream) {
        if (baseStream == null) {
            return null;
        }
        return baseStream instanceof C17255f ? ((C17255f) baseStream).f50161a : baseStream instanceof DoubleStream ? C17100A.m56334f((DoubleStream) baseStream) : baseStream instanceof IntStream ? IntStream.VivifiedWrapper.convert((java.util.stream.IntStream) baseStream) : baseStream instanceof LongStream ? C17276j0.m56470f((LongStream) baseStream) : baseStream instanceof Stream ? Stream.VivifiedWrapper.convert((java.util.stream.Stream) baseStream) : new C17250e(baseStream);
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        this.f50157a.close();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        BaseStream baseStream = this.f50157a;
        if (obj instanceof C17250e) {
            obj = ((C17250e) obj).f50157a;
        }
        return baseStream.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f50157a.hashCode();
    }

    @Override // p315j$.util.stream.BaseStream
    public final /* synthetic */ boolean isParallel() {
        return this.f50157a.isParallel();
    }

    @Override // p315j$.util.stream.BaseStream
    public final /* synthetic */ Iterator iterator() {
        return this.f50157a.iterator();
    }

    @Override // p315j$.util.stream.BaseStream
    public final /* synthetic */ BaseStream onClose(Runnable runnable) {
        return m56463f(this.f50157a.onClose(runnable));
    }

    @Override // p315j$.util.stream.BaseStream
    public final /* synthetic */ BaseStream parallel() {
        return m56463f(this.f50157a.parallel());
    }

    @Override // p315j$.util.stream.BaseStream
    public final /* synthetic */ BaseStream sequential() {
        return m56463f(this.f50157a.sequential());
    }

    @Override // p315j$.util.stream.BaseStream
    public final /* synthetic */ Spliterator spliterator() {
        return C17034L.m56280a(this.f50157a.spliterator());
    }

    @Override // p315j$.util.stream.BaseStream
    public final /* synthetic */ BaseStream unordered() {
        return m56463f(this.f50157a.unordered());
    }
}

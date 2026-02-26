package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntFunction;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.E0 */
/* loaded from: classes2.dex */
public interface InterfaceC17121E0 {
    /* renamed from: a */
    InterfaceC17121E0 mo56360a(int i11);

    long count();

    void forEach(Consumer consumer);

    /* renamed from: i */
    InterfaceC17121E0 mo56368i(long j11, long j12, IntFunction intFunction);

    /* renamed from: k */
    void mo56369k(Object[] objArr, int i11);

    /* renamed from: m */
    Object[] mo56370m(IntFunction intFunction);

    /* renamed from: o */
    int mo56371o();

    Spliterator spliterator();
}

package p315j$.util;

import java.util.function.IntConsumer;

/* renamed from: j$.util.E */
/* loaded from: classes2.dex */
public interface InterfaceC17027E extends InterfaceC17033K {
    void forEachRemaining(IntConsumer intConsumer);

    boolean tryAdvance(IntConsumer intConsumer);

    @Override // p315j$.util.InterfaceC17033K, p315j$.util.Spliterator
    InterfaceC17027E trySplit();
}

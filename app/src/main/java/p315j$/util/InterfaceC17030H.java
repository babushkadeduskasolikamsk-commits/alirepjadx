package p315j$.util;

import java.util.function.LongConsumer;

/* renamed from: j$.util.H */
/* loaded from: classes2.dex */
public interface InterfaceC17030H extends InterfaceC17033K {
    void forEachRemaining(LongConsumer longConsumer);

    boolean tryAdvance(LongConsumer longConsumer);

    @Override // p315j$.util.InterfaceC17033K, p315j$.util.Spliterator
    InterfaceC17030H trySplit();
}

package p315j$.util;

import java.util.function.DoubleConsumer;

/* renamed from: j$.util.B */
/* loaded from: classes2.dex */
public interface InterfaceC17024B extends InterfaceC17033K {
    void forEachRemaining(DoubleConsumer doubleConsumer);

    boolean tryAdvance(DoubleConsumer doubleConsumer);

    @Override // p315j$.util.InterfaceC17033K, p315j$.util.Spliterator
    InterfaceC17024B trySplit();
}

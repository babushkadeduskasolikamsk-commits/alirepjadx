package p315j$.util;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public interface PrimitiveIterator$OfDouble extends InterfaceC17364x {
    @Override // java.util.Iterator, p315j$.util.InterfaceC17090j
    void forEachRemaining(Consumer consumer);

    void forEachRemaining(DoubleConsumer doubleConsumer);

    @Override // java.util.Iterator
    Double next();

    double nextDouble();
}

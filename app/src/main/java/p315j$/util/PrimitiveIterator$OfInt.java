package p315j$.util;

import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public interface PrimitiveIterator$OfInt extends InterfaceC17364x {
    @Override // java.util.Iterator, p315j$.util.InterfaceC17090j
    void forEachRemaining(Consumer consumer);

    void forEachRemaining(IntConsumer intConsumer);

    @Override // java.util.Iterator
    Integer next();

    int nextInt();
}
